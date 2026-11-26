package cern.tgm;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.encoderdecoder.DataContainerEncoder;

public class TgmObjTest
{

	@BeforeEach
	public void setUp() throws Exception
	{
	}

	@Test
	public void testEncodeTgmObj() throws IOException
	{
		TgmObj tgmObj = new TgmObj(TgmUtil.getTgmMachineName("DEX.ONAOS-TS"));
		
		DataContainer dataOutput = new DataContainer(ContainerType.ARRAY);
		
		tgmObj.encodeTgmObj(dataOutput);
		
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(os);
		DataContainerEncoder.encodeAsArray(dataOutput, dos);
		
		//assertEquals(data.getType(), ContainerType.ARRAY);
	}

}
