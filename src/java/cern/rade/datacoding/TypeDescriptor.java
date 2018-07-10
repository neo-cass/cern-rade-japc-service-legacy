package cern.rade.datacoding;

import java.util.List;
/**
 * This class is used to describe the type of data.
 * The fieldNameDecoded is used to store the name of the field of the device
 * (the data itself).
 * @author adediosf
 */
public class TypeDescriptor 
{

    private final DataType type;
    //this is the real name of the data itself    
    private String fieldNameDecoded = null;

    public void setFieldNameDecoded(String fieldNameDecoded)
    {
        this.fieldNameDecoded = fieldNameDecoded;
    }
    
    //To indicate the type of array : CLUSTER_ARR, STRING_ARR,...	
    private TypeDescriptor arrayElementTypeDescriptor = null;
    //Type of the elements in case the data is a cluster
    private List<TypeDescriptor> clusterElementsTypeDescriptors = null;
    private List<String> enumItems = null;

    public List<String> getEnumItems()
    {
        return enumItems;
    }

    public List<TypeDescriptor> getClusterElementsTypeDescriptors()
    {
        return clusterElementsTypeDescriptors;
    }

    public TypeDescriptor getArrayElementTypeDescriptor()
    {
        return arrayElementTypeDescriptor;
    }

    public void setArrayElementTypeDescriptor(TypeDescriptor arrayElementTypeDescriptor)
    {
        this.arrayElementTypeDescriptor = arrayElementTypeDescriptor;
    }

    public TypeDescriptor(DataType type) {
        this.type = type;
    }

    public TypeDescriptor(DataType type, String fieldNameDecoded)
    {
        this.type = type;
        this.fieldNameDecoded = fieldNameDecoded;
    }

    public TypeDescriptor(DataType type, TypeDescriptor arrayElementTypeDescriptor, String name)
    {
        this.type = type;
        this.arrayElementTypeDescriptor = arrayElementTypeDescriptor;
        this.fieldNameDecoded = name;
    }

    public TypeDescriptor(List<TypeDescriptor> clustertypeDescriptors, String name)
    {
        this.type = DataType.CLUSTER;
        this.clusterElementsTypeDescriptors = clustertypeDescriptors;
        this.fieldNameDecoded = name;
    }

    public TypeDescriptor(DataType type, List<String> enumItems, String name)
    {
        this.type = type;
        this.enumItems = enumItems;
        this.fieldNameDecoded = name;
    }

    public DataType getType() 
    {
        return type;
    }

    public String getFieldNameDecoded()
    {
        return fieldNameDecoded;
    }

    /**
     * Check if it is a cluster or not
     * @return true in case it's not a cluster or its variants and false in case it is a single type
     */
    public boolean isSingleType() 
    {
        return (type != DataType.CLUSTER) && (type != DataType.CLUSTER_ARR) && (type != DataType.UNKNOWN);
    }

    @Override
    public String toString() 
    {
        String dataAsString = "";
        dataAsString += getType().getStringName();
        return dataAsString;
    }

    public boolean isUnknown()
    {
        return (type == DataType.UNKNOWN);
    }
}
