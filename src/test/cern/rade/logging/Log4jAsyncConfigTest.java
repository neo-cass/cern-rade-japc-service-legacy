package cern.rade.logging;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.appender.AsyncAppender;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.Configurator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The service and operations logs must never block request threads: every logger writes through a non-blocking Async appender.
 */
class Log4jAsyncConfigTest
{
    @Test
    void appendersAreNonBlockingAsync(@TempDir Path base) throws Exception
    {
        System.setProperty("catalina.base", base.toString());
        Files.createDirectories(base.resolve("logs"));
        LoggerContext ctx = Configurator.initialize("async-test", null, new File("war/WEB-INF/log4j2.properties").toURI());
        try
        {
            Configuration config = ctx.getConfiguration();
            for (String name : new String[] {"ASYNC_FILE", "ASYNC_STDOUT", "ASYNC_LOGFILE"})
            {
                AsyncAppender async = assertInstanceOf(AsyncAppender.class, config.getAppender(name), name);
                assertFalse(async.isBlocking(), name + " must not block");
            }
            assertTrue(config.getRootLogger().getAppenderRefs().stream().allMatch(r -> r.getRef().startsWith("ASYNC_")));
            assertTrue(config.getLoggerConfig(LVSLoggerAnnotated.class.getName()).getAppenderRefs().stream()
                    .allMatch(r -> r.getRef().equals("ASYNC_LOGFILE")));

            ctx.getLogger("test").info("service line");
            ctx.getLogger(LVSLoggerAnnotated.class.getName()).info("operations line");
        }
        finally
        {
            Configurator.shutdown(ctx);
        }
        assertTrue(Files.readString(base.resolve("logs/JAPC_RDA_BLM.log")).contains("service line"));
        assertTrue(Files.readString(base.resolve("logs/JAPC_RDA_BLM_operations.log")).contains("operations line"));
    }
}
