package cern.rade.logging;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * The logging aspects bind advice arguments by name, which needs the -parameters compiler flag with Spring 6.1+.
 */
class LoggingAspectsTest
{
    @Configuration
    @EnableAspectJAutoProxy
    static class Config
    {
        @Bean
        LVSLoggerAnnotated lvsLogger()
        {
            return new LVSLoggerAnnotated();
        }

        @Bean
        ArrayList<String> anyBean()
        {
            return new ArrayList<>();
        }
    }

    @Test
    void aspectsBindTheirArguments()
    {
        assertDoesNotThrow(() -> new AnnotationConfigApplicationContext(Config.class).close());
    }
}
