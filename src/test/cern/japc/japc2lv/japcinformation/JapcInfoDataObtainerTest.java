package cern.japc.japc2lv.japcinformation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;

import cern.accsoft.ccs.ccda.client.model.device.DeviceClassProperty;
import cern.accsoft.ccs.ccda.client.model.device.PropertyField;

/**
 * LabVIEW clients get the data fields and the contextual fields of a property, as with the old CCDA getPropertyFields().
 */
class JapcInfoDataObtainerTest
{
    private static PropertyField field(String name)
    {
        PropertyField f = mock(PropertyField.class);
        when(f.getName()).thenReturn(name);
        return f;
    }

    @Test
    void allFieldsIncludesContextualFields()
    {
        List<PropertyField> data = List.of(field("myInt32"), field("myBoolean"));
        List<PropertyField> contextual = List.of(field("updateFlags"), field("cycleName"));
        DeviceClassProperty property = mock(DeviceClassProperty.class);
        when(property.getDataFields()).thenReturn(data);
        when(property.getContextualFields()).thenReturn(contextual);

        List<String> names = JapcInfoDataObtainer.allFields(property).stream().map(PropertyField::getName).toList();

        assertEquals(List.of("myInt32", "myBoolean", "updateFlags", "cycleName"), names);
    }
}
