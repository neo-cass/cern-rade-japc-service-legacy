package cern.japc.japc2lv.multisub;

import cern.japc.japc2lv.multisub.blm.BlmListener;
import cern.japc.japc2lv.multisub.blm.BlmSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaListenerAbstract;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureListenerAbstract;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSubscription;


public interface SubscriberPropertiesComparable
{
	boolean	checkBelongingToJapcSubscriberListener(RdaListener listener, RdaSubscription subscriber);
	boolean	checkBelongingToJapcSecureSubscriberListener(RdaSecureListener listener, RdaSecureSubscription subscriber);
    boolean checkBelongingToJapcSecureByLocationSubscriberListener(RdaSecureListener listener, RdaSecureSubscription subscriber);
	//boolean	checkBelongingToFesaSubscriberListener(FesaListenerAbstract listener, FesaSubscription subscriber);
	//boolean	checkBelongingToFesaSecureSubscriberListener(FesaSecureListenerAbstract listener, FesaSecureSubscription subscriber);
    //boolean checkBelongingToFesaSecureByLocationSubscriberListener(FesaSecureListenerAbstract listener, FesaSecureSubscription subscriber);
	boolean	checkBelongingToBlmSubscriberListener(BlmListener listener, BlmSubscription subscriber);
	boolean	checkBelongingToDipSubscriberListener(DataListenerAbstract listener, Subscription subscriber);
}
