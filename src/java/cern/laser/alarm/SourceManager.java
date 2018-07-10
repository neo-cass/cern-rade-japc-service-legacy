/**
 * Copyright (c) 2018 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.laser.alarm;
import java.util.ArrayList;
import java.util.List;

import cern.laserlw.base.message.AlarmCacheStatus;
import cern.laserlw.source.AlarmSource;

public class SourceManager {
    private String sourceName;
    private boolean isAlive;
    private List<AlarmSource> sourceList = new ArrayList <AlarmSource>();
    
    private static AlarmWrapper alarmWrapper;
    
    public void initSource(String sourceName)
    {
        
        boolean found = false;
        for(AlarmSource sourceEl : sourceList)
        {
            System.out.println("Sourcename2: " + sourceEl.getId());
            if(sourceEl.getId().equals(sourceName))
            {
                found = true;
                break;
            }
        }
        if(!found)
        {
            setSourceName(sourceName);
            //Jesli source nie istnieje - utworz nowy - nowa metoda, zacznij source handler
           
            
            AlarmSource source = AlarmSource.createSource(sourceName);
          
            
            // inits and checks that your system properties overriding alarm
            // source defaults are acceptable
            source.initAndValidate();
            // start the alarm sender thread in the background
            source.start();
            sourceList.add(source);
            alarmWrapper = new AlarmWrapper();
            setAlarmWrapper(alarmWrapper);
            
            
            System.out.println("Sourcename1: " + source.getId());
        }
    }
    public void stopSource(AlarmSource source)
    {
        source.stop();
    }
    
    public void stopAllSources()
    {
        for(AlarmSource source : sourceList)
        {
            source.stop();
        }
    }
    
    public List<AlarmSource> getSourceList() {
        return sourceList;
    }
    public void setSourceList(List<AlarmSource> sourceList) {
        this.sourceList = sourceList;
    }
    public AlarmSource getSourceByName(String sourceName)
    {
        boolean found = false;
        for(AlarmSource sourceEl : sourceList)
        {
            if(sourceEl.getId().equals(sourceName))
            {
                found = true;
                return sourceEl;
            }
        }
        if(!found)
        {
            System.out.println("Source not found!, created new");

        }
        return null;
    }
    public String getSourceName() {
        return sourceName;
    }
    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }
    public boolean isAlive() {
        return isAlive;
    }
    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }
    public static AlarmWrapper getAlarmWrapper() {
        return alarmWrapper;
    }
    public static void setAlarmWrapper(AlarmWrapper alarmWrapper) {
        SourceManager.alarmWrapper = alarmWrapper;
    }
    
}
