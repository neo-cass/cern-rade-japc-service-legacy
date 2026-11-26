package cern.japc.japc2lv.multisub;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import cern.japc.core.ParameterException;

public class DataListenerAbstractTest {
	public DataListenerAbstract getDataListener(){
		
		SubscriberPropertiesComparable comparator =  new SubscriberPropertiesComparator();
		DataListenerAbstract dataListener = new DataListenerAbstract(comparator) {
			
			@Override
			public void diactivate() throws DipException {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void activate() throws ParameterException, DipException {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public boolean checkBelongingToDataListener(Subscription subscriber) {
				// TODO Auto-generated method stub
				return false;
			}
		};
		
		return dataListener;
	}
	
	@Test
	public void getSetPropertiesComparatorTest(){
		DataListenerAbstract dataListener = getDataListener();
		
		SubscriberPropertiesComparator comparator = new SubscriberPropertiesComparator();
		
		dataListener.setPropertiesComparator(comparator);
		SubscriberPropertiesComparable actualComparator = dataListener.getPropertiesComparator();
		
		Assertions.assertEquals(comparator, actualComparator);
	}
}
