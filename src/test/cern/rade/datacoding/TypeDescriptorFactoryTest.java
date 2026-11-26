/**
 * Copyright (c) 2014 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.rade.datacoding;

import static org.junit.jupiter.api.Assertions.*;
import cern.rade.datacoding.TypeDescriptor;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class TypeDescriptorFactoryTest {

    @Test
    public void testCreateSimpleTypeDescriptor() {
        TypeDescriptor typeDescriptor = new TypeDescriptor(DataType.INT, "intdescriptor");
        TypeDescriptor typeDescriptor2 = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.INT, "intdescriptor");
        
        assertNotSame(typeDescriptor2, typeDescriptor);
    }

    @Test
    public void testCreateArrayTypeDescriptor() {
        TypeDescriptor typeDescriptor = new TypeDescriptor(DataType.STRING, "StringTypeDescriptor");        
        TypeDescriptor typeDescriptorOuter = new TypeDescriptor(DataType.STRING_ARR, typeDescriptor, "ArrayofStringTypeDescriptor");
        TypeDescriptor typeDescriptor2 = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.STRING_ARR, typeDescriptor, "ArrayofStringTypeDescriptor");
        
        assertNotSame(typeDescriptor2, typeDescriptorOuter);
    }
    
    @Test
    public void testCreateClustertypeDescriptor(){
        ArrayList<TypeDescriptor> elementDescriptors = new ArrayList<TypeDescriptor>();
        elementDescriptors.add(new TypeDescriptor(DataType.STRING));
        elementDescriptors.add(new TypeDescriptor(DataType.SHORT));
        
        TypeDescriptor typeDescriptor = TypeDescriptorFactory.createClustertypeDescriptor(elementDescriptors, "ClusterTypeDescriptor");
        
        TypeDescriptor typeDescriptor2 = new TypeDescriptor(elementDescriptors, "ClusterTypeDescriptor");
        
        assertNotSame(typeDescriptor, typeDescriptor2);        
    }
}
