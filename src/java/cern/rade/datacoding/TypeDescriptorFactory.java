package cern.rade.datacoding;

import java.util.ArrayList;
import java.util.List;

import cern.japc.core.ParameterException;

public class TypeDescriptorFactory 
{

	static public TypeDescriptor createSimpleTypeDescroptor(DataType type, String name)
	{
	   // System.out.println("type: " + type.getStringName());
	    return new TypeDescriptor(type, name);
	}
	static public TypeDescriptor createArrayTypeDescriptor(DataType type, TypeDescriptor elementTypeDescriptor, String name)
	{
		return new TypeDescriptor(type, elementTypeDescriptor, name);
	}

	static public TypeDescriptor createClustertypeDescriptor(List<TypeDescriptor> elementTypeDescriptors, String name)
	{
		return new TypeDescriptor(elementTypeDescriptors, name);
	}

	static public TypeDescriptor createEnumTypeDescriptor(DataType type, List<String> enumItems, String name) 
	        throws ParameterException
	{
		if ((type==DataType.ENUM8)||(type==DataType.ENUM16)||(type==DataType.ENUM32))
		{
		    System.out.println("Enum type: " + type.getStringName());
		    
	          System.out.println("Enum items: " + enumItems.toString());

			return new TypeDescriptor(type, enumItems, name);
		} 
		else 
		{
			throw new ParameterException("Can not create enum type descriptor. Type=" + type.getStringName() + " isn't enum" );
		}
	}

	static public TypeDescriptor createStandartClusterTypeDescriptor()
	{
		ArrayList<TypeDescriptor> elementDescriptors = new ArrayList<TypeDescriptor>();
		elementDescriptors.add(new TypeDescriptor(DataType.STRING));
		elementDescriptors.add(new TypeDescriptor(DataType.SHORT_ARR));
		elementDescriptors.add(new TypeDescriptor(DataType.STRING));

		return createClustertypeDescriptor(elementDescriptors, "Standart");
	}

	static public TypeDescriptor createArrayOfStandartClusterTypeDescriptor()
	{
		return createArrayTypeDescriptor(DataType.CLUSTER_ARR, createStandartClusterTypeDescriptor(), "standart");
	}

	public static TypeDescriptor createOldVersionClusterTypeDescriptor() 
	{
		ArrayList<TypeDescriptor> elementDescriptors = new ArrayList<TypeDescriptor>();
		elementDescriptors.add(new TypeDescriptor(DataType.STRING));
		elementDescriptors.add(new TypeDescriptor(DataType.STRING));
		elementDescriptors.add(new TypeDescriptor(DataType.STRING));

		return createClustertypeDescriptor(elementDescriptors, "Old version");
	}

	public static TypeDescriptor createArrayOldVersionClusterTypeDescriptor() 
	{
		return createArrayTypeDescriptor(DataType.CLUSTER_ARR_OLD_VERSION, createOldVersionClusterTypeDescriptor(), "oldversion");
	}
}
