package org.restcomm.slee.resource.cap;

public interface CAPResourceAdaptorStatisticsUsageParameters {

    public void incrementCalls(long value);
    public void incrementMessages(long value);

}
