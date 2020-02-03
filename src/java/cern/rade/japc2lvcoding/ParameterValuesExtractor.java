package cern.rade.japc2lvcoding;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import cern.accsoft.commons.value.DiscreteFunction;
import cern.japc.value.EnumItem;
import cern.japc.value.EnumItemSet;
import cern.japc.core.ParameterException;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.DataType;
import cern.rade.japcnaming.Japc2LvMethod;


/**
 * This class is used for creating the DataContainer from JAPCAcqParameterField to send back to LabVIEW
 * 
 * @author adediosf
 */
@Component
@Scope("prototype")
public class ParameterValuesExtractor
{
	private static String VALUE_NAME = "value";
	/**
	 * Writes data from JAPCAcqParameterField to container(if it is not a single value)
	 * @param acqParamFields data from acq parameter
	 * @param dataType specifies data to extract
	 * @return container
	 * @throws ParameterException
	 * @throws IOException
	 */
	public DataContainer getParameterValues(ArrayList<JAPCAcqParameterField> acqParamFields, DataContainer dataType)
	        throws ParameterException, IOException 
	{

		DataContainer result = new DataContainer(ContainerType.CLUSTER);
		List<DataCluster> dataClusters = dataType.getDataClusters();
		

		for (int i = 0; i < dataClusters.size(); i++)
		{
			DataCluster dataCluster = dataClusters.get(i);
			JAPCAcqParameterField data = getDataByNameAndType(acqParamFields, dataCluster.getFieldName(), dataCluster.getType());
			if (data != null) 
			{
				writeDataToContainer(data, result, null, dataCluster.getType());
			}
		}
		return result;
	}

	/**
	 *
	 * @param dataField
	 * @param container
	 * @param fieldName
	 * @param dataType - is used only for extract Enum!!!
	 * @throws IOException
	 * @throws ParameterException
	 */
	private void writeDataToContainer(JAPCAcqParameterField dataField, DataContainer container, String fieldName, DataType dataType) 
	        throws IOException, ParameterException 
	{

	    System.out.println("EEEEEEEEEEEEEEEEEeee");
		Object data = dataField.getValue();

		DataType type = dataField.getFieldType();

		if (fieldName==null)
		{
			fieldName = dataField.getFieldName();
		}
		

		switch(type)
		{
    		case BOOLEAN:
    			Boolean bool = (Boolean)data;
    			container.writeBoolean(fieldName, bool.booleanValue());
    			break;
    		case BOOLEAN_ARR:
    			boolean[] boolArr = (boolean[])data;
    			container.writeBooleanArr(fieldName, boolArr);
    			break;
    		case BOOLEAN_2D_ARR:
    			boolean[][] bool2DArray = (boolean[][]) data;
    			container.writeBoolean2DArr(fieldName, bool2DArray);
    			break;
    		case BYTE:
    			Byte byteValue = (Byte)data;
    			container.writeByte(fieldName, byteValue.byteValue());
    			break;
    		case BYTE_ARR:
    			byte[] byteArr = (byte[])data;
    			container.writeByteArr(fieldName, byteArr);
    			break;
    		case BYTE_2D_ARR:
    			byte[][] byte2DArr = (byte[][])data;
    			container.writeByte2DArr(fieldName, byte2DArr);
    			break;
    		case SHORT:
    			Short shortValue = (Short)data;
    			container.writeShort(fieldName, shortValue.shortValue());
    			break;
    		case SHORT_ARR:
    			short[] shortArr = (short[])data;
    			container.writeShortArr(fieldName, shortArr);
    			break;
    		case SHORT_2D_ARR:
    			short[][] short2DArr = (short[][])data;
    			container.writeShort2DArr(fieldName, short2DArr);
    			break;
    		case INT:
    			Integer intValue = (Integer)data;
    			container.writeInt(fieldName, intValue.intValue());
    			break;
    		case INT_ARR:
    			int[] intArr = (int[])data;
    			container.writeIntArr(fieldName, intArr);
    			break;
    		case INT_2D_ARR:
    			int[][] int2DArr = (int[][])data;
    			container.writeInt2DArr(fieldName, int2DArr);
    			break;
    		case LONG:
    			Long longValue = (Long)data;
    			container.writeLong(fieldName, longValue.longValue());
    			break;
    		case LONG_ARR:
    			long[] longArr = (long[])data;
    			container.writeLongArr(fieldName, longArr);
    			break;
    		case LONG_2D_ARR:
    			long[][] long2DArr = (long[][])data;
    			container.writeLong2DArr(fieldName, long2DArr);
    			break;
    		case FLOAT:
    			Float floatValue = (Float)data;
    			container.writeFloat(fieldName, floatValue.floatValue());
    			break;
    		case FLOAT_ARR:
    			float[] floatArr = (float[]) data;
    			container.writeFloatArr(fieldName, floatArr);
    			break;
    		case FLOAT_2D_ARR:
    			float[][] float2DArr = (float[][])data;
    			container.writeFloat2DArr(fieldName, float2DArr);
    			break;
    		case DOUBLE:
    			Double doubleValue = (Double)data;
    			container.writeDouble(fieldName, doubleValue.doubleValue());
    			break;
    		case DOUBLE_ARR:
    			double[] doubleArr = (double[])data;
    			container.writeDoubleArr(fieldName, doubleArr);
    			break;
    		case DOUBLE_2D_ARR:
    			double[][] double2DArr = (double[][])data;
    			 
    			container.writeDouble2DArr(fieldName, double2DArr);
    			break;
    		case STRING:
    			String stringValue = (String)data;
    			container.writeString(fieldName, stringValue);
    			break;
    		case STRING_ARR:
    			String[] stringArr = (String[])data;
    			container.writeStringArr(fieldName, stringArr);
    			break;
    		case STRING_2D_ARR:
    			String[][] string2DArr = (String[][])data;
    			container.writeString2DArr(fieldName, string2DArr);
    			break;
    		case ENUM:
    			EnumItem enumItem = (EnumItem)data;
    			
    			ArrayList<String> valueStrings = (ArrayList<String>) enumItem.getEnumType().valueStrings();
    			
    			System.out.println(valueStrings.toString() + " Dataty " + dataType );
    			long code = enumItem.getCode();
    			//String strValue = enumItem.getString();
    
    			if (dataType == DataType.ENUM8)
    			{
    				container.writeEnum8((byte) code, valueStrings, fieldName);
    			}
    			else if (dataType == DataType.ENUM16)
    			{
    			    System.out.println("JE SUIS ICI");
    				container.writeEnum16((short) code, valueStrings, fieldName);
    			}
    			else if (dataType == DataType.ENUM32)
    			{
    				container.writeEnum32((int) code, valueStrings, fieldName);
    			}
    			else if (dataType == DataType.U8)
    			{
    			    container.writeByte(fieldName, (byte)code);
    			}
    			else if (dataType == DataType.U16)
    			{
    				container.writeShort(fieldName, (short)code);
    			}
    			else if (dataType == DataType.U32)
    			{
    				container.writeInt(fieldName, (int)code);
    			}
    			else if (dataType == DataType.STRING_ARR)
    			{
    				container.writeStringArr(fieldName, valueStrings.toArray(new String[valueStrings.size()]));
    			}
    			else if (dataType == DataType.ENUM)
    			{
    			    System.out.println(fieldName);
    				container.writeEnum16((short) code, valueStrings, fieldName);
    				//container.writeString(fieldName, strValue);
    			} 
    			else
    			{
    				throw new ParameterException("Can't extract enum, type = " + dataType.getStringName());
    			}
    			break;
    			
    		case ENUM_SET:
    		    EnumItemSet enumItemSet = (EnumItemSet)data;
    		    //   ArrayList<String> valuesStrings = (ArrayList<String>) enumItemSet.getEnumType().valueStrings();
    		    long valueCode = enumItemSet.asLong();
    		    container.writeInt(fieldName,(int)valueCode );
                //container.writeShort(fieldName, (short)valueCode);
             
    		    break;
//    		    
    		case DISCRETE_FUNCTION:
    		    // In JAPCACQParameterField is set as doubleArray
    		 //   System.out.println("ParameterValuesExtractor" + dataField.getValue());
    		    double2DArr = (double[][])data;
    		    container.writeDouble2DArr(fieldName, double2DArr);
    		    break;
              
                
    		case DISCRETE_FUNCTION_LIST:
    			doubleArr = (double[])data;
    			container.writeDoubleArr(fieldName, doubleArr);
    			break;
    		default:
    		    throw new ParameterException("Unknown DataType");
		}
	}

	/** 
	 * To find inside the list of JAPCAcqParameterFields the one according to the fieldName and type (took from LabVIEW)
	 * @param acqParamFields
	 * @param fieldName
	 * @param type
	 * @return
	 * @throws ParameterException
	 */
	private JAPCAcqParameterField getDataByNameAndType(ArrayList<JAPCAcqParameterField> acqParamFields, String fieldName,
			DataType type) 
		throws ParameterException 
	{
		for (int i = 0; i < acqParamFields.size(); i++) 
		{
			JAPCAcqParameterField field = acqParamFields.get(i);
			//System.out.println("############# ");
		//	System.out.println("fieldName[" +field.getFieldName().toString()+"]");
			//System.out.println("fieldType["+field.getFieldType().toString()+"]");
		//	System.out.println("############# ");
	//		System.out.println("getDataByNameAndType1" +field.getFieldName().equals(fieldName));
	      //   System.out.println("getDataByNameAndType1.1" +field.getFieldName());
	//         System.out.println("getDataByNameAndType1.2" +fieldName);
		//	System.out.println("getDataByNameAndType2" +field.getFieldName().equals(VALUE_NAME));
//			System.out.println("getDataByNameAndType3" + (field.getFieldType() == DataType.DISCRETE_FUNCTION));
			
//			

			if ((field.getFieldName().equals(fieldName) || field.getFieldName().equals(VALUE_NAME))
					&& (field.getFieldType() == type))
			{
				return field;
			}
			
			//patch discrete function
			if ((field.getFieldName().equals(fieldName) || field.getFieldName().equals("value")) && field.getFieldType() == DataType.DISCRETE_FUNCTION){
			    return field;
			}    
			
			//for enums
			if (field.getFieldName().equals(fieldName) &&
					(field.getFieldType()==DataType.ENUM) &&
					(		(type==DataType.ENUM8)||
							(type==DataType.ENUM16)||
							(type==DataType.ENUM32)||
							(type==DataType.U8)||
							(type==DataType.U16)||
							(type==DataType.U32)||
							(type==DataType.STRING_ARR)
					)
				)
			{
				return field;
			}
			
			//for enum_set
			if((field.getFieldName().equals(fieldName) || field.getFieldName().equals(VALUE_NAME)) && 
			        (field.getFieldType()==DataType.ENUM_SET) && (type == DataType.INT))
			{
			    
			    return field;
			}
			//for discrete function list
			if (field.getFieldName().equals(fieldName) &&
			        (field.getFieldType() == DataType.DISCRETE_FUNCTION_LIST) && 
			        (type == DataType.DOUBLE_2D_ARR))
			{
			    return field;
			}
			
			
			 //for discrete function list
            if (field.getFieldName().equals(fieldName) &&
                    (field.getFieldType() == DataType.DISCRETE_FUNCTION) && 
                    (type == DataType.DISCRETE_FUNCTION))
            {
                return field;
            }
		}

		//Generate an error
		String byName = "";
		String byType = "";

		for (JAPCAcqParameterField field :acqParamFields)
		{
			if ((fieldName != null ) && fieldName.equals(field.getFieldName()))
			{
				byName += "[\"" + field.getFieldName() + "\", " + field.getFieldType() + "] \n";
			}

			if (field.getFieldType() == type) 
			{
				byType += "[\"" + field.getFieldName() + "\", " + field.getFieldType() + "] \n";
			}
		}

		String errorString = "Field [\"" + fieldName + "\", "+ type.getStringName() + "] wasn't found.";

		if (!byName.equals("") || !byType.equals(""))
		{
		    errorString += " Possible values: \n" + byName + byType;
		}

		throw new ParameterException(errorString);


	}


	/**
	 * Write as "Data" single value. The fieldname for the cluster will be "data" but for the
	 * TypeDescriptor is then needed to change to the real name of the field because it will be then
	 * used to encoded the data to labview.
	 *  
	 * @param acqParamFields data form acq parameter
	 * @param fieldName
	 * @param fieldType
	 * @param outputData
	 * @throws ParameterException
	 * @throws IOException
	 */
	public void writeParameterValue(ArrayList<JAPCAcqParameterField> acqParamFields, String fieldName,
			DataType fieldType, DataContainer outputData) 
			        throws ParameterException, IOException {
	    //Get JapcAcqParameterfield, acqParamFields is value and correct value, fieldname correct and type inside fieldType
		JAPCAcqParameterField data = getDataByNameAndType(acqParamFields,fieldName, fieldType);
		if (data != null)
		{
			writeDataToContainer(data, outputData, Japc2LvMethod.DATA.getMethodName(), fieldType);
            //it is needed to change the typedescriptor for the real name of the field
			if(outputData.getDataClusters().get(0).getTypeDescriptor().isSingleType())
			{
			    outputData.getDataClusters().get(0).getTypeDescriptor().setFieldNameDecoded(fieldName);
			}
		}
		
	}

	/**
	 * Write data main (JAPCMainInfo) info to outputData
	 * @param requiredDataInfo
	 * @param mainInfo
	 * @param outputData
	 * @throws IOException
	 */
	public void writeDataInfo(String requiredDataInfo, JAPCMainInfo mainInfo, DataContainer outputData) 
	        throws IOException
	{
		
	    if (requiredDataInfo.equals(Japc2LvMethod.DATA_INFO_ACQ_STAMP.getMethodName()))
	    {
			outputData.writeLong(Japc2LvMethod.DATA_INFO_ACQ_STAMP.getMethodName(), mainInfo.getAcqStampMillis());
		}
	    else if (requiredDataInfo.equals(Japc2LvMethod.DATA_INFO_ALL.getMethodName()))
		{
			DataContainer mainInfoContainer = new DataContainer(ContainerType.CLUSTER);
			mainInfoContainer.writeString(Japc2LvMethod.SELECTOR.getMethodName(), mainInfo.getSelector());
			mainInfoContainer.writeLong(Japc2LvMethod.CYCLE_STAMP.getMethodName(), mainInfo.getCycleStamp());
			mainInfoContainer.writeString(Japc2LvMethod.STATUS.getMethodName(), mainInfo.getStatus());
			outputData.writeCluster(Japc2LvMethod.DATA_INFO.getMethodName(), mainInfoContainer);
			outputData.writeLong(Japc2LvMethod.DATA_INFO_ACQ_STAMP.getMethodName(), mainInfo.getAcqStampMillis());
		}
	}

	/**
	 * Old version
	 * @TODO delete this!
	 * @param acqParamFields
	 * @return
	 * @throws IOException
	 * @throws ParameterException
	 */
	public DataContainer getAllParameterValuesOldVersion(ArrayList<JAPCAcqParameterField> acqParamFields) 
	        throws IOException, ParameterException 
	{
	    
	    
		DataContainer result = new DataContainer(ContainerType.OLD_VERSION);
		for (int i=0; i<acqParamFields.size();i++)
		{
			JAPCAcqParameterField data = acqParamFields.get(i);
			// DataType.Enum16 - to extract enum!!!
			writeDataToContainer(data, result, null, DataType.ENUM);
		}
		return result;
	}

	/**
	 * When the parameter is an ENUM(or at least non a Cluster nor a SingleField)
	 * @param acqParamFields
	 * @return
	 * @throws IOException
	 * @throws ParameterException
	 */
    public DataContainer getAllParameterValues(ArrayList<JAPCAcqParameterField> acqParamFields) 
            throws IOException, ParameterException 
    {
        DataContainer result = new DataContainer(ContainerType.CLUSTER);
        for(JAPCAcqParameterField data : acqParamFields) 
        {
            writeDataToContainer(data, result, null, DataType.ENUM);
        }
        return result;
    }
}
