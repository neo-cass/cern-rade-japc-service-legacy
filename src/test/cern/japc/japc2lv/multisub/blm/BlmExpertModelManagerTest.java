package cern.japc.japc2lv.multisub.blm;

import static org.junit.Assert.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.junit.Test;

import cern.accsoft.commons.cache.CacheConstants;
import cern.accsoft.commons.cache.ehcache.EhcacheController;
import cern.lhc.concentration.blm.transform.MessageReader;
import cern.lhc.concentration.blm.transform.ServiceLocator;

public class BlmExpertModelManagerTest
{

    private BlmExpertModelManager blmManager = new BlmExpertModelManager();

    @Test
    public void testSetGetStandardExpertModelRealPath()
    {
        String someFile = "Some file";
        blmManager.setStandardExpertModelRealPath(someFile);
        String standardExpertModel = blmManager.getStandardExpertModelRealPath();
        assertEquals(someFile, standardExpertModel);
    }

    @Test
    public void testSetGetExpertModelGeneratedRealPath()
    {
        String someFile = "Some file";
        blmManager.setExpertModelGeneratedRealPath(someFile);
        String expertModelGenerated = blmManager.getExpertModelGeneratedRealPath();
        assertEquals(someFile, expertModelGenerated);
    }

    @Test
    public void testSetIsNeedGenerateBML()
    {
        boolean needToGenerate = false;
        blmManager.setNeedGenerateBML(needToGenerate);
        boolean needGenerateBML = blmManager.isNeedGenerateBML();
        assertEquals(needToGenerate, needGenerateBML);
    }

    @Test
    public void testSetGetExpertModelGenerated() 
    {
        String expertModel = "Some model";
        blmManager.setExpertModelGenerated(expertModel);
        String expertModelGenerated = blmManager.getExpertModelGenerated();
        assertEquals(expertModel, expertModelGenerated);
    }

    @Test
    public void testSetGetStandardExpertModel() 
    {
        String standartExpertModel = "Some standart model";
        blmManager.setStandardExpertModel(standartExpertModel);
        String expertModelGenerated = blmManager.getStandardExpertModel();
        assertEquals(standartExpertModel, expertModelGenerated);
    }

    @Test
    public void testSetGetExpertNamesRecivierTimeout()
    {
        int timeout = 8913890;
        blmManager.setExpertNamesRecivierTimeout(timeout);
        int expertNamesRecivierTimeout = blmManager.getExpertNamesRecivierTimeout();
        assertEquals(timeout, expertNamesRecivierTimeout);
    }

    @Test
    public void testSetGetExpertMask1() 
    {
        String mask = "Some expert mask 1";
        blmManager.setExpertMask1(mask);
        String expertMask1 = blmManager.getExpertMask1();
        assertEquals(mask, expertMask1);
    }

    @Test
    public void testSetGetExpertMask2() 
    {
        String mask = "Some expert mask 2";
        blmManager.setExpertMask2(mask);
        String expertMask2 = blmManager.getExpertMask2();
        assertEquals(mask, expertMask2);
    }

    @Test
    public void testMessageReader() throws URISyntaxException, IOException
    {
        
         List<String> list = null; 
//         try { list = blmManager.extractCurrentBlmExpertNames(); 
//         
//         assertTrue(list.size() !=0);
//          } catch (InterruptedException e)
//         { // TODO Auto-generated catch block e.printStackTrace(); 
//              
//         
//          
//          assertNotNull(list);
//         }
//          MessageReader messageReader = ServiceLocator.getReader(); assertNull(messageReader); messageReader.stop();
//         

        // ehcache-static.xml
        String configFilePath = System.getProperty(CacheConstants.SYSPROP_CACHE_CONFIGURATION,
                CacheConstants.DEFAULT_CACHE_CONFIGURATION);

        InputStream configStream = EhcacheController.class.getClassLoader().getResourceAsStream(configFilePath);

        if(configStream == null)
        {
            URL url, url2;
            url = (new File(configFilePath)).toURI().toURL();

            url2 = (new File(configFilePath)).toURI().toURL();
        }
        else
        {
//            System.out.println(getStringFromInputStream(configStream));
        }
        assertNotNull(configFilePath);

    }
    
 // convert InputStream to String
    private static String getStringFromInputStream(InputStream is)
    {
 
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
 
        String line;
        try 
        {
 
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null)
            {
                sb.append(line);
            }
 
        }
        catch (IOException e)
        {
            e.printStackTrace();
        } 
        finally 
        {
            if (br != null) 
            {
                try 
                {
                    br.close();
                }
                catch (IOException e)
                {
                    e.printStackTrace();
                }
            }
        }
 
        return sb.toString();
 
    }

    @Test
    public void testSetGetExpertNames() {
        ArrayList<String> strList = new ArrayList<String>();
        strList.add("First");
        strList.add("Second");
        strList.add("Third");
        strList.add("Fourth");
        blmManager.setExpertNames(strList);
        List<String> expertNames = blmManager.getExpertNames();
        assertEquals(strList.size(), expertNames.size());

        for (int i = 0; i < strList.size(); i++) {
            assertEquals(strList.get(i), expertNames.get(i));
        }
    }
}
