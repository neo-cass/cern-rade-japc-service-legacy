package cern.japc.japc2lv.multisub.blm;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.lhc.concentration.blm.transform.MessageListener;
import cern.lhc.concentration.blm.transform.MessageReader;
import cern.lhc.concentration.blm.transform.MessageValue;
import cern.lhc.concentration.blm.transform.MonitorData;
import cern.lhc.concentration.blm.transform.ServiceLocator;

public class BlmExpertModelManager implements MessageListener 
{
	private static final Logger LOGGER = LoggerFactory.getLogger(BlmExpertModelManager.class);

	private int expertNamesRecivierTimeout;
	private String expertMask1;
	private String expertMask2;
	private String expertMask3;
	private String expertMask4;
	private List<String> expertNames;
	private String expertModelGenerated;
	private String standardExpertModel;
	private boolean needGenerateBML;

	private String standardExpertModelRealPath;
	private String expertModelGeneratedRealPath;

	public String getStandardExpertModelRealPath()
	{
		return standardExpertModelRealPath;
	}

	public void setStandardExpertModelRealPath(String standardExpertModelRealPath)
	{
		this.standardExpertModelRealPath = standardExpertModelRealPath;
	}

	public String getExpertModelGeneratedRealPath()
	{
		return expertModelGeneratedRealPath;
	}

	public void setExpertModelGeneratedRealPath(String expertModelGeneratedRealPath) 
	{
		this.expertModelGeneratedRealPath = expertModelGeneratedRealPath;
	}

	public boolean isNeedGenerateBML()
	{
		return needGenerateBML;
	}

	public void setNeedGenerateBML(boolean needGenerateBML) 
	{
		this.needGenerateBML = needGenerateBML;
	}

	public String getExpertModelGenerated()
	{
		return expertModelGenerated;
	}

	public void setExpertModelGenerated(String expertModelGenerated)
	{
		this.expertModelGenerated = expertModelGenerated;
	}

	public String getStandardExpertModel() 
	{
		return standardExpertModel;
	}

	public void setStandardExpertModel(String standardExpertModel)
	{
		this.standardExpertModel = standardExpertModel;
	}

	public int getExpertNamesRecivierTimeout() 
	{
		return expertNamesRecivierTimeout;
	}

	public void setExpertNamesRecivierTimeout(int expertNamesRecivierTimeout) 
	{
		this.expertNamesRecivierTimeout = expertNamesRecivierTimeout;
	}

	public String getExpertMask1()
	{
		return expertMask1;
	}

	public void setExpertMask1(String expertMask1)
	{
		this.expertMask1 = expertMask1;
	}

	public String getExpertMask2()
	{
		return expertMask2;
	}

	public void setExpertMask2(String expertMask2)
	{
		this.expertMask2 = expertMask2;
	}

	public List<String> getExpertNames()
	{
		return expertNames;
	}

	public void setExpertNames(List<String> expertNames)
	{
		this.expertNames = expertNames;
	}	

	public String getExpertMask3() 
	{
        return expertMask3;
    }

    public void setExpertMask3(String expertMask3)
    {
        this.expertMask3 = expertMask3;
    }

    public String getExpertMask4()
    {
        return expertMask4;
    }

    public void setExpertMask4(String expertMask4)
    {
        this.expertMask4 = expertMask4;
    }

    /**
	 * Create the file expertModelGenerated File
	 * @param blmExpertModelList
	 */
	private void createModelFile(List<String> blmExpertModelList) 
	{
		if (!isNeedGenerateBML())
		{
		    LOGGER.error("Don't need generate BLM model");
			return;
		}

		File file = new File(expertModelGeneratedRealPath);
		try 
		{
			if (file.exists())
			{
				file.delete();
				file.createNewFile();
			}
			else 
			{
				file.createNewFile();
			}
			FileWriter fileWriter = new FileWriter(file);
			for (String modelExpertName : blmExpertModelList)
			{
				fileWriter.write(modelExpertName + "\n");
			}
			fileWriter.close();
			LOGGER.info("BLM expert model file has been generated");
		}
		catch (IOException e) 
		{
		    LOGGER.error("BLM expert model file hasn't' been generated\n"
					+ e.getMessage());
		}
	}

	/**
	 * Read from the standardExpertModelFile
	 * @return
	 * @throws IOException
	 */
	public List<String> readStandartBlmExpertNames()
			throws IOException 
	{
		File standartModelFile = new File(standardExpertModelRealPath);
		FileReader standartModelFileReader = new FileReader(standartModelFile);
		BufferedReader standartBR = new BufferedReader(standartModelFileReader);

		ArrayList<String> standartBlmExpertNames = new ArrayList<String>();
		String data = null;

		while ((data = standartBR.readLine()) != null)
		{
			standartBlmExpertNames.add(data);
		}
		standartBR.close();
		return standartBlmExpertNames;
	}

	/**
	 * Creates a Listener of a virtual property LHC_BLM/Acquisition to get the expertNames.
	 * 
	 * @return
	 * @throws InterruptedException
	 */
	protected List<String> extractCurrentBlmExpertNames()
			throws InterruptedException 
	{
	    
	    /* Utility class to read concentrated BLM messages published as a virtual 
	       property LHC_BLM/Acquisition     
	      */
		MessageReader messageReader = ServiceLocator.getReader();
		try 
		{
			if (messageReader == null) 
			{
				Throwable error = ServiceLocator.getProblem();
					System.err.println("Error in BLM Concentration creation: " + error);
				}
			else
			{
				messageReader.addListener(this);
				synchronized (expertNames) 
				{
					expertNames.wait(expertNamesRecivierTimeout);
					// expertNames.add("Ble22");
					messageReader.removeListener(this);
				}
			}
		}
		finally
		{
		    System.out.println('1');
			if (messageReader != null) 
			{
				messageReader.stop();
			}
		}
		System.out.println(expertNames.size());
		
		return expertNames;
	}

	private List<String> buildBlmExpertModel() 
	{
		ArrayList<String> blmExpertModel = new ArrayList<String>();
		try 
		{
		    //Read from the Listener
			List<String> currentExpertNames = extractCurrentBlmExpertNames();
			//Read from the file
			List<String> standardExpertInfo = readStandartBlmExpertNames();
			blmExpertModel = new ArrayList<String>();

			// boolean common;
			for (String expertName : currentExpertNames)
			{
				// common = false;
				for (String standartInfo : standardExpertInfo)
				{

					if (standartInfo.startsWith(expertMask1) || standartInfo.startsWith(expertMask2)
					        || standartInfo.startsWith(expertMask3) || standartInfo.startsWith(expertMask4))
					{
						String standartName = standartInfo.split("\t")[0];
						if (expertName.equals(standartName))
						{
							blmExpertModel.add(standartInfo);
							// common = true;
							break;
						}
					}
				}
			}
		} 
		catch (InterruptedException e) 
		{
			LOGGER.error("BLM Standart Model hasn't been created");
		} 
		catch (IOException e)
		{
			LOGGER.error("BLM Standart Model hasn't been created");
		}
		if (blmExpertModel == null || blmExpertModel.isEmpty())
		{
		    LOGGER.error("BLM Standart Model is NULL");
		}
		else 
		{
		    LOGGER.info("BLM Standart Model has been created");
		}
		return blmExpertModel;
	}

	public void createBLMExpertModelFile()
	{
		if (!isNeedGenerateBML())
		{
		    LOGGER.error("Don't need generate BLM model");
			return;
		}

		List<String> blmExpertModel = buildBlmExpertModel();
		createModelFile(blmExpertModel);
	}

	/**
	 * Reads the standarBLMExpertNames model and filters by the mask
	 * @param expertNames
	 * @param blmExpertModelMagnetTypes
	 */
	public void loadBLMExpertData(List<String> expertNames, List<String> blmExpertModelMagnetTypes)
	{
		if (!isNeedGenerateBML())
		{
		    LOGGER.error("Don't need generate BLM model");
			return;
		}
		//loading standard BLM expert names and magnet types
		try 
		{
			List<String> standartBlmExpertNames = readStandartBlmExpertNames();
			Collections.sort(standartBlmExpertNames);

			Iterator<String> it = standartBlmExpertNames.iterator();
			String expertModelData;
			String[] expertModelDataSplited;
			String expertModelName;
			String magnetType;

			while (it.hasNext()) 
			{
				expertModelData = it.next();
				expertModelDataSplited = expertModelData.split("\t");
				expertModelName = expertModelDataSplited[0];
				magnetType = expertModelDataSplited[2];

				if (expertModelName.startsWith(expertMask1) ||	expertModelName.startsWith(expertMask2)
				        || expertModelName.startsWith(expertMask3) ||   expertModelName.startsWith(expertMask4)) 
				{
					expertNames.add(expertModelName);
					blmExpertModelMagnetTypes.add(magnetType);
				}
			}

		} catch (IOException e1) 
		{
		    LOGGER.error("BLM model names reading failed: " + e1.getMessage());
		}
	}


	@Override
	public void valueReceived(MessageValue value)
	{
		MonitorData[] monitorData = value.getActualMonitorsDcumOrdered();
		LOGGER.info("BLMExpertModelManager datamonitor length :" + monitorData.length);
		for (int i = 0; i < monitorData.length; i++)
		{
			String expertName = monitorData[i].getExpertName();
			expertNames.add(expertName);
		}
		synchronized (expertNames)
		{
			expertNames.notify();
		}
	}
}
