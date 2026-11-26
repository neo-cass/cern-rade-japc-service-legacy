package cern.rade.japc2lvcoding;

import java.util.ArrayList;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.value.EnumItem;
import cern.japc.value.EnumItemSet;
import cern.japc.value.EnumType;
import cern.japc.value.EnumRepresentation;
import cern.japc.value.MapParameterValue;
import cern.japc.core.ParameterException;
import cern.japc.value.ParameterValue;
import cern.japc.core.Selector;
import cern.japc.value.SimpleParameterValue;
import cern.japc.value.Type;
import cern.japc.value.ValueDescriptor;
import cern.japc.core.ValueHeader;
import cern.japc.value.ValueType;
import cern.rade.datacoding.DataType;

/**
 * AcquiredParameterValue parser.
 * Extracts JAPCAcqParameterField from AcquiredParameterValue.
 * @author ${user}
 * @version $Revision$, $Date$, $Author$
 */
@Component
@Scope("prototype")
public class AcquiredParameterParcer
{

    /**
     * Gets name from names array
     * @param names
     * @param index
     * @return
     */
	private String getName(String[] names, int index)
	{
		if ((names!=null)&&(index < names.length))
		{
			return names[index];
		}
		else
		{
			return "null";
		}
	}

	/**
	 * Extracts array of JAPCAcqParameterField from AcquiredParameterValue
	 * @param apv
	 * @return
	 * @throws ParameterException
	 */
	public ArrayList<JAPCAcqParameterField> getFieldsData(AcquiredParameterValue apv) 
	        throws ParameterException 
	{
		ParameterValue parameterValue = apv.getValue();
		
		Type type = parameterValue.getType();
		

				
		ArrayList<JAPCAcqParameterField> fieldsList = new ArrayList<JAPCAcqParameterField>();
		if (parameterValue instanceof SimpleParameterValue)
		{
			SimpleParameterValue simpleParameterValue = (SimpleParameterValue)parameterValue;
			String name = getName(simpleParameterValue.getNames(), 0);

			JAPCAcqParameterField field = getFieldData(simpleParameterValue, name);
			fieldsList.add(field);
			return fieldsList;
		}
		else if (parameterValue instanceof MapParameterValue)
		{
			MapParameterValue mpv = (MapParameterValue) parameterValue;
			for (String name : mpv.getNames())
			{
			    //System.out.println("Name: [" + name +"] ");
				SimpleParameterValue simpleParameterValue = mpv.get(name);
				if (simpleParameterValue != null)
				{
					JAPCAcqParameterField field = getFieldData(simpleParameterValue, name);
					//field.setFieldName(name);
					fieldsList.add(field);
				}
			}
			return fieldsList;
		}
		else
		{
			throw new ParameterException(apv.getParameterName(), "Unknown type of parameter. Type = " + type.toString());
		}
	}

	/**
	 * Extracts value from simpleParameterValue, returns JAPCAcqParameterField which contains value as Object, fieldName, fieldType
	 * @param simpleParameterValue
	 * @param fieldName
	 * @return
	 */
	public JAPCAcqParameterField getFieldData(SimpleParameterValue simpleParameterValue, String fieldName) 
	{
		JAPCAcqParameterField fieldData = new JAPCAcqParameterField();
		fieldData.setFieldName(fieldName);
		ValueType vt = simpleParameterValue.getValueType();
		if (vt.equals(ValueType.UNDEFINED)) 
		{
			fieldData.setValue(simpleParameterValue.getString());
			fieldData.setFieldType(DataType.UNKNOWN);
		}
		else if (vt.equals(ValueType.STRING)) 
		{
			fieldData.setValue(simpleParameterValue.getString());
			fieldData.setFieldType(DataType.STRING);
		}
		else if (vt.equals(ValueType.ENUM))
		{
			//TODO add support
		    
//		    System.out.println("Type: " + vt);
//		    System.out.println("Enumitem: " + simpleParameterValue.getEnumItem());
//		    System.out.println("EnumitemString2: " + simpleParameterValue.getEnumItem().toString());
//		    simpleParameterValue.getEnumItem().getString();
		    //  add name {jenum} in labview
			
		    //fieldData.setValue(simpleParameterValue.getEnumItem());
			
		    //fieldData.setValue(simpleParameterValue.getEnumItem().toString());

		    //fieldData.setValue((int)simpleParameterValue.getEnumItem().getCode());
		    
		    
		    EnumRepresentation enumBitSize = simpleParameterValue.getEnumItem().getEnumType().getRepresentation();
		    EnumItem eis = simpleParameterValue.getEnumItem();

		    //fieldData.setFieldType(DataType.INT);
		    
		    switch (enumBitSize) {
            case BYTE:
                fieldData.setValue((byte) eis.getCode());
                fieldData.setFieldType(DataType.BYTE);
                break;
            case SHORT:
                fieldData.setValue((short) eis.getCode());
                fieldData.setFieldType(DataType.SHORT);
                break;
            case INT:
                fieldData.setValue((int) eis.getCode());
                fieldData.setFieldType(DataType.INT);
                break;
            case LONG:
                fieldData.setValue(eis.getCode());
                fieldData.setFieldType(DataType.LONG);
                break;
            case STRING:
                fieldData.setValue(eis.getSymbol());
                fieldData.setFieldType(DataType.STRING);
                break;
            default:
                System.out.println("default");
            }
			
		}
		else if(vt.equals(ValueType.ENUM_SET_ARRAY)){
			EnumItemSet[] enumItems = simpleParameterValue.getEnumItemSets();
			switch(enumItems[0].getEnumType().getRepresentation()){
					case BYTE:
						setByteArray(fieldData, enumItems);
						break;
					case SHORT:
						setShortArray(fieldData, enumItems);
						break;
					case INT:
						setIntArray(fieldData, enumItems);
						break;
					case LONG:
						setLongArray(fieldData, enumItems);
						break;
					case STRING:
						setStringArray(fieldData, enumItems);
						break;
			}
//			fieldData.setFieldName("{eSA}" + fieldData.getFieldName());
			fieldData.setFieldName(fieldData.getFieldName());

		}
	    else if(vt.equals(ValueType.ENUM_SET))
	    {
			EnumItemSet eis = simpleParameterValue.getEnumItemSet();
			EnumRepresentation enumBitSize = eis.getEnumType().getRepresentation();


			switch (enumBitSize) {
				case BYTE:
					fieldData.setValue((byte) eis.asLong());
					fieldData.setFieldType(DataType.BYTE);
					break;
				case SHORT:
					fieldData.setValue((short) eis.asLong());
					fieldData.setFieldType(DataType.SHORT);
					break;
				case INT:
					fieldData.setValue((int) eis.asLong());
					fieldData.setFieldType(DataType.INT);
					break;
				case LONG:
					fieldData.setValue(eis.asLong());
					fieldData.setFieldType(DataType.LONG);
					break;
				case STRING:
					fieldData.setValue(Long.toString(eis.asLong()));
					fieldData.setFieldType(DataType.STRING);
					break;
				default:
					fieldData.setValue(simpleParameterValue.getEnumItemSet());
					fieldData.setFieldType(DataType.ENUM_SET);
					break;
			}
//			fieldData.setFieldName("{eS}" + fieldData.getFieldName());
			fieldData.setFieldName(fieldData.getFieldName());



	    }
		else if (vt.equals(ValueType.BOOLEAN))
		{
			fieldData.setValue(new Boolean(simpleParameterValue.getBoolean()));
			fieldData.setFieldType(DataType.BOOLEAN);
		}
		else if (vt.equals(ValueType.INT) || vt.equals(ValueType.ENUM))
		{
			fieldData.setValue(new Integer(simpleParameterValue.getInt()));
			fieldData.setFieldType(DataType.INT);
		}
		else if (vt.equals(ValueType.SHORT))
		{
			fieldData.setValue(new Short(simpleParameterValue.getShort()));
			fieldData.setFieldType(DataType.SHORT);
		}
		else if (vt.equals(ValueType.LONG))
		{
			fieldData.setValue(new Long(simpleParameterValue.getLong()));
			fieldData.setFieldType(DataType.LONG);
		} 
		else if (vt.equals(ValueType.BYTE))
		{
			fieldData.setValue(new Byte(simpleParameterValue.getByte()));
			fieldData.setFieldType(DataType.BYTE);
		} 
		else if (vt.equals(ValueType.DOUBLE))
		{
			fieldData.setValue(new Double(simpleParameterValue.getDouble()));
			fieldData.setFieldType(DataType.DOUBLE);
		} 
		else if (vt.equals(ValueType.FLOAT))
		{
			fieldData.setValue(new Float(simpleParameterValue.getFloat()));
			fieldData.setFieldType(DataType.FLOAT);
		} 
		else if (vt.equals(ValueType.BOOLEAN_ARRAY))
		{
			fieldData.setValue(simpleParameterValue.getBooleans());
			fieldData.setFieldType(DataType.BOOLEAN_ARR);
		} 
		else if (vt.equals(ValueType.BOOLEAN_ARRAY_2D))
		{
			int cols = simpleParameterValue.getColumnCount();
			int rows = simpleParameterValue.getRowCount();
			boolean[] arr = simpleParameterValue.getBooleans();
			boolean[][] arr2D = new boolean[rows][cols];
			for (int i = 0; i < rows; i++)
			{
				for (int j = 0; j<cols; j++)
				{
					arr2D[i][j]=arr[cols*i +j];
				}
			}
			fieldData.setValue(arr2D);
			fieldData.setFieldType(DataType.BOOLEAN_2D_ARR);

		} 
		else if (vt.equals(ValueType.BYTE_ARRAY))
		{
			fieldData.setValue(simpleParameterValue.getBytes());
			fieldData.setFieldType(DataType.BYTE_ARR);
		}
		else if (vt.equals(ValueType.BYTE_ARRAY_2D))
		{
			int cols = simpleParameterValue.getColumnCount();
			int rows = simpleParameterValue.getRowCount();
			byte[] arr = simpleParameterValue.getBytes();
			byte[][] arr2D = new byte[rows][cols];
			for (int i = 0; i < rows; i++)
			{
				for (int j = 0; j<cols; j++)
				{
					arr2D[i][j]=arr[cols*i +j];
				}
			}
			fieldData.setValue(arr2D);
			fieldData.setFieldType(DataType.BYTE_2D_ARR);

		} 
		else if (vt.equals(ValueType.INT_ARRAY) || vt.equals(ValueType.ENUM_ARRAY))
		{
			fieldData.setValue(simpleParameterValue.getInts());
			fieldData.setFieldType(DataType.INT_ARR);
		}
		else if (vt.equals(ValueType.INT_ARRAY_2D) || vt.equals(ValueType.ENUM_ARRAY_2D))
		{
			int cols = simpleParameterValue.getColumnCount();
			int rows = simpleParameterValue.getRowCount();
			int[] arr = simpleParameterValue.getInts();
			int[][] arr2D = new int[rows][cols];
			for (int i = 0; i < rows; i++)
			{
				for (int j = 0; j<cols; j++)
				{
					arr2D[i][j]=arr[cols*i +j];
				}
			}
			fieldData.setValue(arr2D);
			fieldData.setFieldType(DataType.INT_2D_ARR);

		}
		else if (vt.equals(ValueType.SHORT_ARRAY))
		{
			fieldData.setValue(simpleParameterValue.getShorts());
			fieldData.setFieldType(DataType.SHORT_ARR);
		} 
		else if (vt.equals(ValueType.SHORT_ARRAY_2D))
		{
			int cols = simpleParameterValue.getColumnCount();
			int rows = simpleParameterValue.getRowCount();
			short[] arr = simpleParameterValue.getShorts();
			short[][] arr2D = new short[rows][cols];
			for (int i = 0; i < rows; i++)
			{
				for (int j = 0; j<cols; j++)
				{
					arr2D[i][j]=arr[cols*i +j];
				}
			}
			fieldData.setValue(arr2D);
			fieldData.setFieldType(DataType.SHORT_2D_ARR);

		} 
		else if (vt.equals(ValueType.LONG_ARRAY))
		{
			fieldData.setValue(simpleParameterValue.getLongs());
			fieldData.setFieldType(DataType.LONG_ARR);
		}
		else if (vt.equals(ValueType.LONG_ARRAY_2D))
		{
			int cols = simpleParameterValue.getColumnCount();
			int rows = simpleParameterValue.getRowCount();
			long[] arr = simpleParameterValue.getLongs();
			long[][] arr2D = new long[rows][cols];
			for (int i = 0; i < rows; i++)
			{
				for (int j = 0; j<cols; j++)
				{
					arr2D[i][j]=arr[cols*i +j];
				}
			}
			fieldData.setValue(arr2D);
			fieldData.setFieldType(DataType.LONG_2D_ARR);

		} 
		else if (vt.equals(ValueType.FLOAT_ARRAY))
		{
			fieldData.setValue(simpleParameterValue.getFloats());
			fieldData.setFieldType(DataType.FLOAT_ARR);
		}
		else if (vt.equals(ValueType.FLOAT_ARRAY_2D)) 
		{
			int cols = simpleParameterValue.getColumnCount();
			int rows = simpleParameterValue.getRowCount();
			float[] arr = simpleParameterValue.getFloats();
			float[][] arr2D = new float[rows][cols];
			for (int i = 0; i < rows; i++)
			{
				for (int j = 0; j<cols; j++)
				{
					arr2D[i][j]=arr[cols*i +j];
				}
			}
			fieldData.setValue(arr2D);
			fieldData.setFieldType(DataType.FLOAT_2D_ARR);

		} 
		else if (vt.equals(ValueType.DOUBLE_ARRAY))
		{
			fieldData.setValue(simpleParameterValue.getDoubles());
			fieldData.setFieldType(DataType.DOUBLE_ARR);
		}
		else if (vt.equals(ValueType.DOUBLE_ARRAY_2D))
		{
			int cols = simpleParameterValue.getColumnCount();
			int rows = simpleParameterValue.getRowCount();
			double[] arr = simpleParameterValue.getDoubles();
			double[][] arr2D = new double[rows][cols];
			for (int i = 0; i < rows; i++)
			{
				for (int j = 0; j<cols; j++)
				{
					arr2D[i][j]=arr[cols*i +j];
				}
			}
			fieldData.setValue(arr2D);			
			fieldData.setFieldType(DataType.DOUBLE_2D_ARR);

		} 
		else if (vt.equals(ValueType.DISCRETE_FUNCTION_LIST))
		{
			//TODO add support
			fieldData.setValue(simpleParameterValue.getDoubles());
			fieldData.setFieldType(DataType.DISCRETE_FUNCTION_LIST);
		}
		else if (vt.equals(ValueType.DISCRETE_FUNCTION))
		{
		     cern.japc.value.DiscreteFunction df = simpleParameterValue.getDiscreteFunction();	    
		   		     
		     int values = df.toXArray().length;
		     double[][] arr2D = null;
		     if(values>0) {
		         arr2D = new double[2][df.toXArray().length];
		         
		         double[] arrX = df.toXArray();
	             double[] arrY = df.toYArray();
	             
	             int index = 0;
	             
	             for (double x : arrX)
	             {
	                 arr2D[0][index]=x;
	                 index++;

	             }     
	             index = 0;
	             
	             
	             for (double y : arrY)
	             {
	                 arr2D[1][index]=y;
	                 index++;

	             }  
		         
		     }
		     
		     else {
		            arr2D = new double[2][1];		            
		            arr2D[0][0]=Double.NaN;
		            arr2D[1][0]=Double.NaN;
		     }
            
  
    	    fieldData.setFieldName("{dF}" + fieldData.getFieldName());
    	 //   System.out.println("FieldData get" + fieldData.getFieldName());
            fieldData.setValue(arr2D);
            fieldData.setFieldType(DataType.DISCRETE_FUNCTION);
		}
		else if (vt.equals(ValueType.STRING_ARRAY))
		{
			fieldData.setValue(simpleParameterValue.getStrings());
			fieldData.setFieldType(DataType.STRING_ARR);
		}
		else if(vt.equals(ValueType.STRING_ARRAY_2D))
		{
			int cols = simpleParameterValue.getColumnCount();
			int rows = simpleParameterValue.getRowCount();
			String[] arr = simpleParameterValue.getStrings();
			String[][] arr2D = new String[rows][cols];
			for (int i = 0; i < rows; i++)
			{
				for (int j = 0; j<cols; j++)
				{
					arr2D[i][j]=arr[cols*i +j];
				}
			}
			fieldData.setValue(arr2D);
			fieldData.setFieldType(DataType.STRING_2D_ARR);

		}
		return fieldData;
	}

	/**
	 * Extracts information about data received and to create the JAPCMainInfo to use internally to convert the data.
	 * @param apv
	 * @return
	 */
	public JAPCMainInfo getMainInfo(AcquiredParameterValue apv, boolean oldVersion) 
	{
		JAPCMainInfo dataInfo = new JAPCMainInfo();

		String parameterName = apv.getParameterName();
		dataInfo.setParameterName(parameterName);

		ValueHeader valueHeader = apv.getHeader();
		if (valueHeader != null)
		{
			//for new version of JAPC in nanoseconds
			long acqStampMillis = valueHeader.getAcqStamp();

			if (oldVersion)
			{
				acqStampMillis = valueHeader.getAcqStampMillis();
			}

			dataInfo.setAcqStampMillis(acqStampMillis);
			long cycleStamp = valueHeader.getCycleStamp();

			dataInfo.setCycleStamp(cycleStamp);

			Selector selector = valueHeader.getSelector();
			if (selector != null)
			{
				dataInfo.setSelector(selector.toString());
			}
		}

		// the JAPC LS3 baseline AcquiredParameterValue has no status any more (errors are thrown): "none" is what a
		// value without problems has always reported
		dataInfo.setStatus("none");

		ParameterValue parameterValue = apv.getValue();
		if (parameterValue != null) 
		{
			dataInfo.setType(parameterValue.getType().toString());
		}

		ValueDescriptor descriptor = apv.getDescriptor();
		if (descriptor != null) 
		{
			dataInfo.setDescriptor(descriptor.toString());
		}

		return dataInfo;
	}

	private void setByteArray(JAPCAcqParameterField fieldData, EnumItemSet[] enumItemSets){
		byte[] arr = new byte[enumItemSets.length];
		for(int i = 0; i< enumItemSets.length; i++){
			arr[i] = (byte) enumItemSets[i].asLong();
		}
		fieldData.setValue(arr);
		fieldData.setFieldType(DataType.BYTE_ARR);
	}

	private void setShortArray(JAPCAcqParameterField fieldData, EnumItemSet[] enumItemSets){
		short[] arr = new short[enumItemSets.length];
		for(int i = 0; i< enumItemSets.length; i++){
			arr[i] = (short) enumItemSets[i].asLong();
		}
		fieldData.setValue(arr);
		fieldData.setFieldType(DataType.SHORT_ARR);
	}

	private void setIntArray(JAPCAcqParameterField fieldData, EnumItemSet[] enumItemSets){
		int[] arr = new int[enumItemSets.length];
		for(int i = 0; i< enumItemSets.length; i++){
			arr[i] = (int) enumItemSets[i].asLong();
		}
		fieldData.setValue(arr);
		fieldData.setFieldType(DataType.INT_ARR);
	}

	private void setLongArray(JAPCAcqParameterField fieldData, EnumItemSet[] enumItemSets){
		long[] arr = new long[enumItemSets.length];
		for(int i = 0; i< enumItemSets.length; i++){
			arr[i] = (long) enumItemSets[i].asLong();
		}
		fieldData.setValue(arr);
		fieldData.setFieldType(DataType.LONG_ARR);
	}

	private void setStringArray(JAPCAcqParameterField fieldData, EnumItemSet[] enumItemSets){
		String[] arr = new String[enumItemSets.length];
		for(int i = 0; i< enumItemSets.length; i++){
			arr[i] = String.valueOf(enumItemSets[i].asLong());
		}
		fieldData.setValue(arr);
		fieldData.setFieldType(DataType.STRING_ARR);
	}
}
