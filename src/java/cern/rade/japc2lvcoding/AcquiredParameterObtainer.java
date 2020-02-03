package cern.rade.japc2lvcoding;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import cern.accsoft.commons.value.DiscreteFunction;
import cern.accsoft.commons.value.DiscreteFunctions;
import cern.japc.core.AcquiredParameterValue;
import cern.japc.value.DiscreteFunctionList;
import cern.japc.value.EnumItem;
import cern.japc.value.EnumType;
import cern.japc.value.MapParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.value.ParameterValue;
import cern.japc.value.SimpleDescriptor;
import cern.japc.core.Selector;
import cern.japc.value.SimpleParameterValue;
import cern.japc.value.Type;
import cern.japc.value.ValueDescriptor;
import cern.japc.value.ValueType;
import cern.japc.core.ValueHeader;
import cern.japc.core.factory.MapParameterValueFactory;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;
import cern.japc.core.factory.SimpleParameterValueFactory;
import cern.japc.core.spi.AcquiredParameterValueImpl;
import cern.japc.core.spi.ValueHeaderImpl;
import cern.japc.core.spi.value.EnumValueDescriptor;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.DataType;
import cern.rade.datacoding.encoderdecoder.DataDecoder;

/**
 * Class to extract ParameterValue from the data codified from LabVIEW and also to
 * create AcquiredParameterValue to set. 
 * It is used to decode data to JAPC data.
 *
 * @author adediosf
 */
@Component
@Scope("prototype")
public class AcquiredParameterObtainer
{

    public static final String DISCRETE_FUNCTION_ADAPTER = "{dF}";

    /**
     * Creates Parameter Value from dataCluster
     *
     * @param dataCluster
     * @param fieldNameList
     * @param spvList
     * @param useDecodedName to indicate to use the name written by user for the TypeDescriptor
     * @param url - is used only to decode Enum
     * @throws IOException
     * @throws ParameterException
     */
    public void extractParameterValue(DataCluster dataCluster, MapParameterValue mpv, SimpleParameterValue spv, boolean useDecodedName, String url) 
                    throws IOException, ParameterException
    {
        DataType dataType = dataCluster.getType();

        // field name from type descriptor
        String fieldName = null;

        //In case the useDecodedName is true or not, use the fieldname of the type descriptor or the one of the datacluster
        if (useDecodedName)
            fieldName = dataCluster.getTypeDescriptor().getFieldNameDecoded();

        if (fieldName == null)
            fieldName = dataCluster.getFieldName();
        //TODO remove this stupid thing
        if (fieldName.contains(DISCRETE_FUNCTION_ADAPTER)) { 
            dataType = DataType.DISCRETE_FUNCTION;
            fieldName = fieldName.substring(4);
        }
        
      //  System.out.println(fieldName);
      
      //  fieldNameList.add(fieldName);

        byte[] data = dataCluster.getData();
        
        //System.out.println("SPV TYPE : "  + );

        Parameter pt = ParameterFactory.newInstance().newParameter(url);
        SimpleDescriptor valueDescr =  (SimpleDescriptor)pt.getValueDescriptor();
        String dType = valueDescr.getValueType().toString();
        DataType lv_datatype = DataType.INT;
        System.out.println("CO TO ZA TYP: " + dType);

        if(dType.compareTo("Enum") == 0)
        {
            System.out.println("Jestem tu: " + dType);
            System.out.println("Jestem tu lv_datatype: " + lv_datatype);
            switch (dataType) {
            case BYTE:
                lv_datatype = DataType.BYTE;
                break;
            case SHORT:
                lv_datatype = DataType.SHORT;
                break;
            case INT:
                lv_datatype = DataType.INT;
                break;
            case LONG:
                lv_datatype = DataType.LONG;
                break;
            case STRING:
                lv_datatype = DataType.STRING;
                break;
            default:
                System.out.println("DataType stays?");
                
            // check type from labview and put it to proper enum case
            }
            dataType = DataType.ENUM;

            
        }
//        if((url.compareTo("RPHHB.163.STATION.3/REF.FUNC.TYPE") == 0) || (url.compareTo("RPHHB.163.STATION.4/REF.FUNC.TYPE") == 0) || (url.compareTo("RPHHB.163.STATION.4/MODE.PC") == 0) || (url.compareTo("RPHHB.163.STATION.3/MODE.PC") == 0) || (url.compareTo("RPHHB.163.STATION.4/MODE.RT") == 0) || (url.compareTo("RPHHB.163.STATION.3/MODE.RT") == 0) || (url.compareTo("RPHHB.163.STATION.4/MODE.OP") == 0) || (url.compareTo("RPHHB.163.STATION.3/MODE.OP") == 0)){
//            
//            //Parameter p = ParameterFactory.newInstance().newParameter(url);
//            //ValueDescriptor enumValueDescr =  p.getValueDescriptor();
//            //System.out.println("set type:" + enumValueDescr.getType());
//            
//            dataType = DataType.ENUM16;
//        }
//
//        if((url.compareTo("PSBEJ.867_EK_MODULE_0_1/AcquisitionDataDevice#mode_received") == 0)) {
//            Parameter par = ParameterFactory.newInstance().newParameter(url);
//            SimpleDescriptor enumValueDescr =  (SimpleDescriptor)par.getValueDescriptor();
//            System.out.println("set type:" + enumValueDescr.getValueType());
//            
//            dataType = DataType.ENUM16;
//        }
//        //System.out.println("Datatype: " + dataType.toString());

        switch (dataType) 
        {
            case BOOLEAN:
            {
                boolean value = DataDecoder.decodeBoolean(data);
                mpv.setBoolean(fieldName, value);
                spv.setBoolean(fieldName, value);
                break;
            }
            case BOOLEAN_ARR:
            {
                boolean[] value = DataDecoder.decodeBooleanArr(data);
                mpv.setBooleans(fieldName, value);
                spv.setBooleans(fieldName, value);
                break;
            }
            case BOOLEAN_2D_ARR: 
            {
                boolean[][] value = DataDecoder.decodeBoolean2DArr(data);
                int[] dims = { 0, 0 };
                dims[0] = value.length;
                if (value.length > 0)
                {
                    dims[1] = value[0].length;
                }
    
                int rows = dims[0];
                int cols = dims[1];
                boolean[] valueFlat = new boolean[rows * cols];
    
                for (int i = 0; i < rows; i++)
                {
                    for (int j = 0; j < cols; j++)
                    {
                        valueFlat[cols * i + j] = value[i][j];
                    }
                }
             //   spv = ParameterValueFactory.newParameterValue(valueFlat, dims);
                mpv.setBooleans2D(fieldName, valueFlat, dims);
                spv.setBooleans2D(fieldName, valueFlat, dims);
                break;
            }
            case INT:
            {
                int value = DataDecoder.decodeInt(data);
            //    spv = ParameterValueFactory.newParameterValue(value);
                mpv.setInt(fieldName, value);
                spv.setInt(fieldName, value);
                break;
            }
            case INT_ARR: 
            {
                int[] value = DataDecoder.decodeIntArr(data);
               // spv = ParameterValueFactory.newParameterValue(value);
                mpv.setInts(fieldName, value);
                spv.setInts(fieldName, value);
                break;
            }
            case INT_2D_ARR: 
            {
                int[][] value = DataDecoder.decodeInt2DArr(data);
                int[] dims = { 0, 0 };
                dims[0] = value.length;
                if (value.length > 0)
                {
                    dims[1] = value[0].length;
                }
    
                int rows = dims[0];
                int cols = dims[1];
                int[] valueFlat = new int[rows * cols];
    
                for (int i = 0; i < rows; i++)
                {
                    for (int j = 0; j < cols; j++) 
                    {
                        valueFlat[cols * i + j] = value[i][j];
                    }
                }
            //    spv = ParameterValueFactory.newParameterValue(valueFlat, dims);
                mpv.setInts2D(fieldName, valueFlat, dims);
                spv.setInts2D(fieldName, valueFlat, dims);
                break;
            }
            case BYTE: 
            {
                byte value = DataDecoder.decodeByte(data);
              //  spv = ParameterValueFactory.newParameterValue(value);
                mpv.setByte(fieldName, value);
                spv.setByte(fieldName, value);
                break;
            }
            case BYTE_ARR: 
            {
                byte[] value = DataDecoder.decodeByteArr(data);
                mpv.setBytes(fieldName, value);
                spv.setBytes(fieldName, value);
         //       spv = ParameterValueFactory.newParameterValue(value);
                break;
            }
            case BYTE_2D_ARR: 
            {
                byte[][] value = DataDecoder.decodeByte2DArr(data);
                int[] dims = { 0, 0 };
                dims[0] = value.length;
                if (value.length > 0)
                {
                    dims[1] = value[0].length;
                }
    
                int rows = dims[0];
                int cols = dims[1];
                byte[] valueFlat = new byte[rows * cols];
    
                for (int i = 0; i < rows; i++)
                {
                    for (int j = 0; j < cols; j++)
                    {
                        valueFlat[cols * i + j] = value[i][j];
                    }
                }
    
           //     spv = ParameterValueFactory.newParameterValue(valueFlat, dims);
                mpv.setBytes2D(fieldName, valueFlat, dims);
                spv.setBytes2D(fieldName, valueFlat, dims);
                break;
            }
            case SHORT: 
            {
                short value = DataDecoder.decodeShort(data);
        //        spv = ParameterValueFactory.newParameterValue(value);
                mpv.setShort(fieldName, value);
                spv.setShort(fieldName, value);
                break;
            }
            case SHORT_ARR: 
            {
                short[] value = DataDecoder.decodeShortArr(data);
             //   spv = ParameterValueFactory.newParameterValue(value);
                mpv.setShorts(fieldName, value);
                spv.setShorts(fieldName, value);
                break;
            }
            case SHORT_2D_ARR:
            {
                short[][] value = DataDecoder.decodeShort2DArr(data);
                int[] dims = { 0, 0 };
                dims[0] = value.length;
                if (value.length > 0)
                {
                    dims[1] = value[0].length;
                }
    
                int rows = dims[0];
                int cols = dims[1];
                short[] valueFlat = new short[rows * cols];
    
                for (int i = 0; i < rows; i++)
                {
                    for (int j = 0; j < cols; j++) 
                    {
                        valueFlat[cols * i + j] = value[i][j];
                    }
                }    
               // spv = ParameterValueFactory.newParameterValue(valueFlat, dims);
                mpv.setShorts2D(fieldName,valueFlat, dims);
                spv.setShorts2D(fieldName, valueFlat, dims);
                break;
            }
    
            case LONG:
            {
                long value = DataDecoder.decodeLong(data);
              //  spv = ParameterValueFactory.newParameterValue(value);
                mpv.setLong(fieldName, value);
                spv.setLong(fieldName, value);
                break;
            }
            case LONG_ARR: 
            {
                long[] value = DataDecoder.decodeLongArr(data);
               // spv = ParameterValueFactory.newParameterValue(value);
                mpv.setLongs(fieldName, value);
                spv.setLongs(fieldName, value);
                break;
            }
            case LONG_2D_ARR:
            {
                long[][] value = DataDecoder.decodeLong2DArr(data);
                int[] dims = { 0, 0 };
                dims[0] = value.length;
                if (value.length > 0)
                {
                    dims[1] = value[0].length;
                }
    
                int rows = dims[0];
                int cols = dims[1];
                long[] valueFlat = new long[rows * cols];
    
                for (int i = 0; i < rows; i++)
                {
                    for (int j = 0; j < cols; j++) 
                    {
                        valueFlat[cols * i + j] = value[i][j];
                    }
                }
               // spv = ParameterValueFactory.newParameterValue(valueFlat, dims);
                mpv.setLongs2D(fieldName, valueFlat, dims);
                spv.setLongs2D(fieldName,valueFlat, dims);
                break;
            }
            case FLOAT:
            {
                float value = DataDecoder.decodeFloat(data);
        //        spv = ParameterValueFactory.newParameterValue(value);
                mpv.setFloat(fieldName, value);
                spv.setFloat(fieldName, value);
                break;
            }
            case FLOAT_ARR: 
            {
                float[] value = DataDecoder.decodeFloatArr(data);
           //     spv = ParameterValueFactory.newParameterValue(value);
                mpv.setFloats(fieldName, value);
                spv.setFloats(fieldName, value);
                break;
            }
            case FLOAT_2D_ARR: 
            {
                float[][] value = DataDecoder.decodeFloat2DArr(data);
                int[] dims = { 0, 0 };
                dims[0] = value.length;
                if (value.length > 0)
                {
                    dims[1] = value[0].length;
                }
    
                int rows = dims[0];
                int cols = dims[1];
                float[] valueFlat = new float[rows * cols];
    
                for (int i = 0; i < rows; i++)
                {
                    for (int j = 0; j < cols; j++) 
                    {
                        valueFlat[cols * i + j] = value[i][j];
                    }
                }
    
             //   spv = ParameterValueFactory.newParameterValue(valueFlat, dims);
                mpv.setFloats2D(fieldName, valueFlat, dims);
                spv.setFloats2D(fieldName,valueFlat, dims);
                break;
            }
            case DOUBLE: 
            {
                double value = DataDecoder.decodeDouble(data);
          //      spv = ParameterValueFactory.newParameterValue(value);
                mpv.setDouble(fieldName, value);
                spv.setDouble(fieldName,value);
                break;
            }
            case DOUBLE_ARR: 
            {
                double[] value = DataDecoder.decodeDoubleArr(data);
                //spv = ParameterValueFactory.newParameterValue(value);
                mpv.setDoubles(fieldName, value);
                spv.setDoubles(fieldName,value);
                break;
            }
            case DOUBLE_2D_ARR: 
            {
                double[][] value = DataDecoder.decodeDouble2DArr(data);
                int[] dims = { 0, 0 };
                dims[0] = value.length;
                if (value.length > 0)
                {
                    dims[1] = value[0].length;
                }
    
                int rows = dims[0];
                int cols = dims[1];
                double[] valueFlat = new double[rows * cols];
    
                for (int i = 0; i < rows; i++)
                    for (int j = 0; j < cols; j++) 
                    {
                        valueFlat[cols * i + j] = value[i][j];
                    }
    
          //      spv = ParameterValueFactory.newParameterValue(valueFlat, dims);
                mpv.setDoubles2D(fieldName, valueFlat, dims);
                spv.setDoubles2D(fieldName,valueFlat, dims);
                break;
            }
            case STRING:
            {
                String value = DataDecoder.decodeString(data);
           //     spv = ParameterValueFactory.newParameterValue(value);
                mpv.setString(fieldName, value);
                spv.setString(fieldName,value);
                break;
            }
            case STRING_ARR: 
            {
                String[] value = DataDecoder.decodeStringArr(data);
           //     spv = ParameterValueFactory.newParameterValue(value);                
                mpv.setStrings(fieldName, value);
                spv.setStrings(fieldName,value);
                break;
            }
            case STRING_2D_ARR:
            {
                String[][] value = DataDecoder.decodeString2DArr(data);
                int[] dims = { 0, 0 };
                dims[0] = value.length;
                if (value.length > 0)
                {
                    dims[1] = value[0].length;
                }
    
                int rows = dims[0];
                int cols = dims[1];
                String[] valueFlat = new String[rows * cols];
    
                for (int i = 0; i < rows; i++)
                {
                    for (int j = 0; j < cols; j++) 
                    {
                        valueFlat[cols * i + j] = value[i][j];
                    }
                }
    
                mpv.setStrings2D(fieldName, valueFlat, dims);
                spv.setStrings2D(fieldName,valueFlat, dims);
             //   spv = ParameterValueFactory.newParameterValue(valueFlat, dims);
                
                
    
                break;
            }
            
            case DISCRETE_FUNCTION:
            {
                
   
             
                
                double[][] value = DataDecoder.decodeDouble2DArr(data);
                
                
                double[] xArray = new double[value[0].length];
                double[] yArray = new double[value[0].length];
                
                int count = 0;
                
                
                try {
                
                for (int i = 0; i < value[0].length; i++) {
                    
                    xArray[count] = value[0][i] ;
                    yArray[count] = value[1][i] ;
                    count++;
                }   
                
                if (xArray.length != yArray.length) throw new IllegalArgumentException("Data in array of double is not valid");
                    
                }catch(NullPointerException e1) {
                    throw new IllegalArgumentException("Data in array of double is not valid");
                }
           
                
         
                 DiscreteFunctionList discreteFunctionList = DiscreteFunctions.buildDiscreteFunctionList(xArray, yArray);
                 mpv.setDiscreteFunction(fieldName, discreteFunctionList.getFunction(0));
               
                 spv.setDiscreteFunction(fieldName,discreteFunctionList.getFunction(0));
                 
                break;
            }
    
            case ENUM8: 
            {
                byte enumValue = DataDecoder.decodeByte(data);
    
                Parameter p = ParameterFactory.newInstance().newParameter(url);
                EnumValueDescriptor enumValueDescriptor = (EnumValueDescriptor) p.getValueDescriptor();
                EnumType enumType = enumValueDescriptor.getEnumType();
                EnumItem enumItem = enumType.valueOf(enumValue);
             //   spv = ParameterValueFactory.newParameterValue(enumItem);
                
                mpv.setEnumItem(fieldName, enumItem);
                spv.setEnumItem(fieldName,enumItem);
                break;
            }
    
            case ENUM16:
            {

                //String enumValue = DataDecoder.decodeString(data);
                
                int code = DataDecoder.decodeInt(data);
                Parameter p = ParameterFactory.newInstance().newParameter(url);
                
                SimpleDescriptor enumValueDescriptor = (SimpleDescriptor) p.getValueDescriptor();
                EnumType enumType = enumValueDescriptor.getEnumType();

                //EnumItem enumItem = enumType.valueOf(enumValue);
                EnumItem enumItem2 = enumType.valueOf(code);
                //System.out.println("String enum : " + enumItem2.toString());

                System.out.println("Code enum : " + enumItem2.toString());
                
            //    spv = ParameterValueFactory.newParameterValue(enumItem);
                
                 //spv.setEnumItem(fieldName, enumItem);
                 //mpv.setEnumItem(fieldName, enumItem);
                throw new ParameterException("help") ;
               
                //break;
            }
    
            case ENUM32: 
            {
                int enumValue = DataDecoder.decodeInt(data);
    
                Parameter p = ParameterFactory.newInstance().newParameter(url);
                EnumValueDescriptor enumValueDescriptor = (EnumValueDescriptor) p.getValueDescriptor();
                EnumType enumType = enumValueDescriptor.getEnumType();
                EnumItem enumItem = enumType.valueOf(enumValue);
            //    spv = ParameterValueFactory.newParameterValue(enumItem);
                mpv.setEnumItem(fieldName, enumItem);
                spv.setEnumItem(fieldName,enumItem);
                break;
            }
    
            case U8:
            {
                byte enumValue = DataDecoder.decodeByte(data);
    
                Parameter p = ParameterFactory.newInstance().newParameter(url);
                EnumValueDescriptor enumValueDescriptor = (EnumValueDescriptor) p.getValueDescriptor();
                EnumType enumType = enumValueDescriptor.getEnumType();
                EnumItem enumItem = enumType.valueOf(enumValue);
            //    spv = ParameterValueFactory.newParameterValue(enumItem);
                mpv.setEnumItem(fieldName, enumItem);
                spv.setEnumItem(fieldName,enumItem);
                break;
            }
    
            case U16: 
            {
                short enumValue = DataDecoder.decodeShort(data);
    
                Parameter p = ParameterFactory.newInstance().newParameter(url);
                EnumValueDescriptor enumValueDescriptor = (EnumValueDescriptor) p.getValueDescriptor();
                EnumType enumType = enumValueDescriptor.getEnumType();
                EnumItem enumItem = enumType.valueOf(enumValue);
            //    spv = ParameterValueFactory.newParameterValue(enumItem);
                mpv.setEnumItem(fieldName, enumItem);
                spv.setEnumItem(fieldName,enumItem);
                break;
            }
    
            case U32:
            {
                int enumValue = DataDecoder.decodeInt(data);
    
                Parameter p = ParameterFactory.newInstance().newParameter(url);
                EnumValueDescriptor enumValueDescriptor = (EnumValueDescriptor) p.getValueDescriptor();
                EnumType enumType = enumValueDescriptor.getEnumType();
                EnumItem enumItem = enumType.valueOf(enumValue);
            //    spv = ParameterValueFactory.newParameterValue(enumItem);
                mpv.setEnumItem(fieldName, enumItem);
                spv.setEnumItem(fieldName,enumItem);
                break;
            }
            case ENUM:
            {
                //String enumValue = DataDecoder.decodeString(data);
                
                Parameter p = ParameterFactory.newInstance().newParameter(url);
                
                SimpleDescriptor enumValueDescriptor = (SimpleDescriptor) p.getValueDescriptor();
                EnumType enumType = enumValueDescriptor.getEnumType();



                EnumItem enumItem;
            //    spv = ParameterValueFactory.newParameterValue(enumItem);
                
                 //spv.setEnumItem(fieldName, enumItem);
                 //mpv.setEnumItem(fieldName, enumItem);
               
                switch (lv_datatype) {
                case BYTE:
                    byte code = DataDecoder.decodeByte(data);
                    enumItem = enumType.valueOf(code);

                    break;
                case SHORT:
                    short short_code = DataDecoder.decodeShort(data);
                    enumItem = enumType.valueOf(short_code);

                    break;
                case INT:
                    int int_code = DataDecoder.decodeInt(data);
                    enumItem = enumType.valueOf(int_code);

                    break;
                case LONG:
                    long long_code = DataDecoder.decodeLong(data);
                    enumItem = enumType.valueOf(long_code);

                    break;
                case STRING:
                    String str_code = DataDecoder.decodeString(data);
                    System.out.println("Jestem tu str_code: " + str_code);

                    enumItem = enumType.valueOf(str_code);

                    break;
                default:
                    throw new ParameterException("Unknown primitive datatype of enum") ;
                }
                System.out.println("Enum item worked " + enumItem.toString() );
                throw new ParameterException("mhm") ;

                //spv.setEnumItem(fieldName, enumItem);
                //mpv.setEnumItem(fieldName, enumItem);
            }
            default:
            {
                throw new IllegalArgumentException("Can't decode data with type=UNKNOWN");
            }
        }
       
        
    }

    public void extractParameterValues(DataContainer data, 
           MapParameterValue mpV, SimpleParameterValue spv, boolean useDecodedName, String url) 
                    throws IOException, ParameterException 
    {
        List<DataCluster> dataClusters = data.getDataClusters();

        for (int i = 0; i < dataClusters.size(); i++)
        {
            //SimpleParameterValue spv = SimpleParameterValueFactory.newSimpleParameterValue();
            extractParameterValue(dataClusters.get(i), mpV, spv , useDecodedName, url);
        }
    }

    /**
     * Creates AcquiredParameterValue
     *
     * @param url
     * @param strSelector
     * @param fieldNameList - list of field names
     * @param spvList - list of SimpleParameterValue
     * @return
     * @throws ParameterException
     */
    public AcquiredParameterValue createApv(String url, String strSelector, 
            MapParameterValue mpV) 
                    throws ParameterException
    {
      //  ParameterValue pv = null;

        // Getting parameter type(Map or Simple)
   //     ParameterFactory fac = ParameterFactory.newInstance();
    //    Parameter p = fac.newParameter(url);
     //   ValueDescriptor valueDescriptor = p.getValueDescriptor();
        
        
//
//
//        Type type = Type.MAP;
//
//        if (valueDescriptor != null)
//        {
//            type = valueDescriptor.getType();
//        }
//
//        if (type.equals(Type.SIMPLE) && (spvList.size() > 1))
//        {
//            throw new IllegalArgumentException("For this URL Data Type cannot contain more than 1 field.");
//        }
//
//        if (type.equals(Type.SIMPLE) || (spvList.size() == 1)) 
//        {
//            if (spvList instanceof SimpleParameterValue) pv = (SimpleParameterValue)spvList.get(0);
//            else pv = (MapParameterValue) spvList.get(0);
//
//        }
//        else if (type.equals(Type.MAP)) 
//        {
//            
//                   
//            String[] fieldNameArr = new String[fieldNameList.size()];
//            
//           
//         
//            
//            
//            
//            
//            ///old implementation///////////////
//            SimpleParameterValue[] spvs = new SimpleParameterValue[spvList.size()];
//            for (int i = 0; i < fieldNameArr.length; i++) 
//            {
//                fieldNameArr[i] = fieldNameList.get(i);
//            }
//            for (int i = 0; i < spvs.length; i++) 
//            {
//                spvs[i] = (SimpleParameterValue)spvList.get(i);
//            }
//            pv = ParameterValueFactory.newParameterValue(fieldNameArr, spvs);
//            
//        }


       // System.out.println("PV: " + pv.toString());
        
        AcquiredParameterValueImpl apv = new AcquiredParameterValueImpl(url, mpV);
        long acqStamp = 0;// ????????????????wrapper.getJapcObjectFields().getAcqStampMillis();
        long cycleStamp = 0;// ////????????????????wrapper.getJapcObjectFields().getCycleStamp();
        Selector selector = SelectorFactory.newSelector(strSelector);
        ValueHeader vh = new ValueHeaderImpl(acqStamp, cycleStamp, selector);
        apv.setHeader(vh);
        

        

        return apv;
    }

    /**
     * Creates AcquiredParameterValue for publishing data adding also a acquisition time.
     * The AcquisitionTime will be set for the whole list of properties or just one according on how many are sent
     * 
     * @param url device/property
     * @param strSelector
     * @param fieldNameList - list of field names
     * @param spvList - list of SimpleParameterValue
     * @param acqTime - acquisition time for setting the variable or the group of variables. it is in nanoseconds
     * @return
     * @throws ParameterException
     */
    public AcquiredParameterValue createApvWithAcqTime(String url, String strSelector, ArrayList<String> fieldNameList,
            ArrayList<SimpleParameterValue> spvList, long acqTime) 
                    throws ParameterException
    {
        ParameterValue pv = null;

        // Getting parameter type(Map or Simple)
        ParameterFactory fac = ParameterFactory.newInstance();
        Parameter p = fac.newParameter(url);
        ValueDescriptor valueDescriptor = p.getValueDescriptor();

        Type type = Type.MAP;

        if (valueDescriptor != null)
        {
            type = valueDescriptor.getType();
        }

        if (type.equals(Type.SIMPLE) && (spvList.size() > 1))
        {
            throw new IllegalArgumentException("For this URL Data Type cannot contain more than 1 field.");
        }

        if (type.equals(Type.SIMPLE)) 
        {
            pv = spvList.get(0);
        }
        else if (type.equals(Type.MAP)) 
        {
            String[] fieldNameArr = new String[fieldNameList.size()];
            SimpleParameterValue[] spvs = new SimpleParameterValue[spvList.size()];
            for (int i = 0; i < fieldNameArr.length; i++) 
            {
                fieldNameArr[i] = fieldNameList.get(i);
            }
            for (int i = 0; i < spvs.length; i++) 
            {
                spvs[i] = spvList.get(i);
            }
            pv = MapParameterValueFactory.newMapParameterValue(fieldNameArr, spvs);
        }

        AcquiredParameterValueImpl apv = new AcquiredParameterValueImpl(url, pv);
        long acqStamp = acqTime;
        long cycleStamp = 0;//should be taken from the field called cycleStamp
        Selector selector = SelectorFactory.newSelector(strSelector);
        ValueHeaderImpl vh = new ValueHeaderImpl(acqStamp, cycleStamp, selector);
        vh.setFirstUpdate(true);
        apv.setHeader(vh);
        
        return apv;
    }
}
