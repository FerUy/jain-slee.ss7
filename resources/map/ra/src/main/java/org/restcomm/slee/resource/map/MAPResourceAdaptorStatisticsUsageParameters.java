package org.restcomm.slee.resource.map;


import java.util.Collection;

public interface MAPResourceAdaptorStatisticsUsageParameters {

    public void incrementMessages(long value);

    Collection<String> getAllParameters();

}
