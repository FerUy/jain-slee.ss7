package org.restcomm.slee.resource.map.service.lsm.wrappers;

import org.restcomm.protocols.ss7.map.api.MAPException;
import org.restcomm.protocols.ss7.map.api.primitives.CellGlobalIdOrServiceAreaIdOrLAI;
import org.restcomm.protocols.ss7.map.api.primitives.GSNAddress;
import org.restcomm.protocols.ss7.map.api.primitives.IMEI;
import org.restcomm.protocols.ss7.map.api.primitives.IMSI;
import org.restcomm.protocols.ss7.map.api.primitives.ISDNAddressString;
import org.restcomm.protocols.ss7.map.api.primitives.LMSI;
import org.restcomm.protocols.ss7.map.api.primitives.MAPExtensionContainer;
import org.restcomm.protocols.ss7.map.api.primitives.SubscriberIdentity;
import org.restcomm.protocols.ss7.map.api.service.lsm.AccuracyFulfilmentIndicator;
import org.restcomm.protocols.ss7.map.api.service.lsm.AddGeographicalInformation;
import org.restcomm.protocols.ss7.map.api.service.lsm.AreaEventInfo;
import org.restcomm.protocols.ss7.map.api.service.lsm.DeferredmtlrData;
import org.restcomm.protocols.ss7.map.api.service.lsm.ExtGeographicalInformation;
import org.restcomm.protocols.ss7.map.api.service.lsm.GeranGANSSpositioningData;
import org.restcomm.protocols.ss7.map.api.service.lsm.LCSClientID;
import org.restcomm.protocols.ss7.map.api.service.lsm.LCSCodeword;
import org.restcomm.protocols.ss7.map.api.service.lsm.LCSEvent;
import org.restcomm.protocols.ss7.map.api.service.lsm.LCSLocationInfo;
import org.restcomm.protocols.ss7.map.api.service.lsm.LCSPriority;
import org.restcomm.protocols.ss7.map.api.service.lsm.LCSPrivacyCheck;
import org.restcomm.protocols.ss7.map.api.service.lsm.LCSQoS;
import org.restcomm.protocols.ss7.map.api.service.lsm.LocationType;
import org.restcomm.protocols.ss7.map.api.service.lsm.MAPDialogLsm;
import org.restcomm.protocols.ss7.map.api.service.lsm.PeriodicLDRInfo;
import org.restcomm.protocols.ss7.map.api.service.lsm.PositioningDataInformation;
import org.restcomm.protocols.ss7.map.api.service.lsm.ReportingPLMNList;
import org.restcomm.protocols.ss7.map.api.service.lsm.SLRArgExtensionContainer;
import org.restcomm.protocols.ss7.map.api.service.lsm.ServingNodeAddress;
import org.restcomm.protocols.ss7.map.api.service.lsm.SupportedGADShapes;
import org.restcomm.protocols.ss7.map.api.service.lsm.UtranGANSSpositioningData;
import org.restcomm.protocols.ss7.map.api.service.lsm.UtranPositioningDataInfo;
import org.restcomm.protocols.ss7.map.api.service.lsm.VelocityEstimate;
import org.restcomm.slee.resource.map.MAPDialogActivityHandle;
import org.restcomm.slee.resource.map.MAPResourceAdaptor;
import org.restcomm.slee.resource.map.wrappers.MAPDialogWrapper;

/**
 * @author amit bhayani
 * @author <a href="mailto:fernando.mendioroz@gmail.com"> Fernando Mendioroz </a>
 */
public class MAPDialogLsmWrapper extends MAPDialogWrapper<MAPDialogLsm> implements MAPDialogLsm {

    public MAPDialogLsmWrapper(MAPDialogLsm wrappedDialog, MAPDialogActivityHandle activityHandle, MAPResourceAdaptor ra) {
        super(wrappedDialog, activityHandle, ra);
    }

    @Override
    public MAPDialogLsm getWrappedDialog() {
        return this.wrappedDialog;
    }

    public Long addProvideSubscriberLocationRequest(LocationType locationType, ISDNAddressString mlcNumber, LCSClientID lcsClientID, boolean privacyOverride,
                                                    IMSI imsi, ISDNAddressString msisdn, LMSI lmsi, IMEI imei, LCSPriority lcsPriority, LCSQoS lcsQoS,
                                                    MAPExtensionContainer mapExtensionContainer, SupportedGADShapes supportedGADShapes,
                                                    Integer lcsReferenceNumber, Integer lcsServiceTypeID, LCSCodeword lcsCodeword,
                                                    LCSPrivacyCheck lcsPrivacyCheck, AreaEventInfo areaEventInfo, GSNAddress hgmlcAddress,
                                                    boolean moLrShortCircuitIndicator, PeriodicLDRInfo periodicLDRInfo,
                                                    ReportingPLMNList reportingPLMNList) throws MAPException {
        return this.wrappedDialog.addProvideSubscriberLocationRequest(locationType, mlcNumber, lcsClientID, privacyOverride, imsi, msisdn, lmsi, imei,
            lcsPriority, lcsQoS, mapExtensionContainer, supportedGADShapes, lcsReferenceNumber, lcsServiceTypeID, lcsCodeword, lcsPrivacyCheck, areaEventInfo,
            hgmlcAddress, moLrShortCircuitIndicator, periodicLDRInfo, reportingPLMNList);
    }

    public Long addProvideSubscriberLocationRequest(int arg0, LocationType locationType, ISDNAddressString mlcNumber, LCSClientID lcsClientID, boolean privacyOverride,
                                                    IMSI imsi, ISDNAddressString msisdn, LMSI lmsi, IMEI imei, LCSPriority lcsPriority, LCSQoS lcsQoS,
                                                    MAPExtensionContainer mapExtensionContainer, SupportedGADShapes supportedGADShapes,
                                                    Integer lcsReferenceNumber, Integer lcsServiceTypeID, LCSCodeword lcsCodeword,
                                                    LCSPrivacyCheck lcsPrivacyCheck, AreaEventInfo areaEventInfo, GSNAddress hgmlcAddress,
                                                    boolean moLrShortCircuitIndicator, PeriodicLDRInfo periodicLDRInfo,
                                                    ReportingPLMNList reportingPLMNList) throws MAPException {
        return this.wrappedDialog.addProvideSubscriberLocationRequest(arg0, locationType, mlcNumber, lcsClientID, privacyOverride, imsi, msisdn, lmsi, imei,
            lcsPriority, lcsQoS, mapExtensionContainer, supportedGADShapes, lcsReferenceNumber, lcsServiceTypeID, lcsCodeword, lcsPrivacyCheck, areaEventInfo,
            hgmlcAddress, moLrShortCircuitIndicator, periodicLDRInfo, reportingPLMNList);
    }

    public void addProvideSubscriberLocationResponse(long arg0, ExtGeographicalInformation locationEstimate, PositioningDataInformation geranPositioningData,
                                                     UtranPositioningDataInfo utranPositioningData, Integer ageOfLocationEstimate,
                                                     AddGeographicalInformation additionalLocationEstimate, MAPExtensionContainer mapExtensionContainer,
                                                     boolean deferredMTLRResponseIndicator, CellGlobalIdOrServiceAreaIdOrLAI cellIdOrSaiOrLai,
                                                     boolean saiPresent, AccuracyFulfilmentIndicator accuracyFulfilmentIndicator,
                                                     VelocityEstimate velocityEstimate, boolean moLrShortCircuitIndicator,
                                                     GeranGANSSpositioningData geranGANSSpositioningData, UtranGANSSpositioningData utranGANSSpositioningData,
                                                     ServingNodeAddress targetServingNodeForHandover) throws MAPException {
        this.wrappedDialog.addProvideSubscriberLocationResponse(arg0, locationEstimate, geranPositioningData, utranPositioningData, ageOfLocationEstimate,
            additionalLocationEstimate, mapExtensionContainer, deferredMTLRResponseIndicator, cellIdOrSaiOrLai, saiPresent, accuracyFulfilmentIndicator,
            velocityEstimate, moLrShortCircuitIndicator, geranGANSSpositioningData, utranGANSSpositioningData, targetServingNodeForHandover);
    }

    public Long addSendRoutingInfoForLCSRequest(ISDNAddressString mlcNumber, SubscriberIdentity subscriberIdentity,
                                                MAPExtensionContainer mapExtensionContainer) throws MAPException {
        return this.wrappedDialog.addSendRoutingInfoForLCSRequest(mlcNumber, subscriberIdentity, mapExtensionContainer);
    }

    public Long addSendRoutingInfoForLCSRequest(int arg0, ISDNAddressString mlcNumber, SubscriberIdentity subscriberIdentity,
                                                MAPExtensionContainer mapExtensionContainer) throws MAPException {
        return this.wrappedDialog.addSendRoutingInfoForLCSRequest(arg0, mlcNumber, subscriberIdentity, mapExtensionContainer);
    }

    public void addSendRoutingInfoForLCSResponse(long arg0, SubscriberIdentity subscriberIdentity, LCSLocationInfo lcsLocationInfo,
                                                 MAPExtensionContainer mapExtensionContainer, GSNAddress vgmlcAddress,
                                                 GSNAddress hGmlcAddress, GSNAddress pprAddress, GSNAddress additionalVGmlcAddress) throws MAPException {
        this.wrappedDialog.addSendRoutingInfoForLCSResponse(arg0, subscriberIdentity, lcsLocationInfo, mapExtensionContainer, vgmlcAddress,
            hGmlcAddress, pprAddress, additionalVGmlcAddress);
    }

    public Long addSubscriberLocationReportRequest(LCSEvent lcsEvent, LCSClientID lcsClientID, LCSLocationInfo lcsLocationInfo, ISDNAddressString msisdn,
                                                   IMSI imsi, IMEI imei, ISDNAddressString naEsrd, ISDNAddressString naEsrk,
                                                   ExtGeographicalInformation locationEstimate, Integer ageOfLocationEstimate,
                                                   SLRArgExtensionContainer slrArgExtensionContainer, AddGeographicalInformation addLocationEstimate,
                                                   DeferredmtlrData deferredMTlrData, Integer lcsReferenceNumber,
                                                   PositioningDataInformation geranPositioningData, UtranPositioningDataInfo utranPositioningData,
                                                   CellGlobalIdOrServiceAreaIdOrLAI cellIdOrSaiOrLai, GSNAddress hgmlcAddress, Integer lcsServiceTypeID,
                                                   boolean saiPresent, boolean pseudonymIndicator, AccuracyFulfilmentIndicator accuracyFulfilmentIndicator,
                                                   VelocityEstimate velocityEstimate, Integer sequenceNumber, PeriodicLDRInfo periodicLDRInfo,
                                                   boolean moLrShortCircuitIndicator, GeranGANSSpositioningData geranGANSSpositioningData,
                                                   UtranGANSSpositioningData utranGANSSpositioningData, ServingNodeAddress targetServingNodeForHandover) throws MAPException {
        return this.wrappedDialog.addSubscriberLocationReportRequest(lcsEvent, lcsClientID, lcsLocationInfo, msisdn, imsi, imei, naEsrd, naEsrk,
            locationEstimate, ageOfLocationEstimate, slrArgExtensionContainer, addLocationEstimate, deferredMTlrData, lcsReferenceNumber,
            geranPositioningData, utranPositioningData, cellIdOrSaiOrLai, hgmlcAddress, lcsServiceTypeID, saiPresent, pseudonymIndicator,
            accuracyFulfilmentIndicator, velocityEstimate, sequenceNumber, periodicLDRInfo, moLrShortCircuitIndicator, geranGANSSpositioningData,
            utranGANSSpositioningData, targetServingNodeForHandover);
    }

    public Long addSubscriberLocationReportRequest(int arg0, LCSEvent lcsEvent, LCSClientID lcsClientID, LCSLocationInfo lcsLocationInfo, ISDNAddressString msisdn,
                                                   IMSI imsi, IMEI imei, ISDNAddressString naEsrd, ISDNAddressString naEsrk,
                                                   ExtGeographicalInformation locationEstimate, Integer ageOfLocationEstimate,
                                                   SLRArgExtensionContainer slrArgExtensionContainer, AddGeographicalInformation addLocationEstimate,
                                                   DeferredmtlrData deferredMTlrData, Integer lcsReferenceNumber,
                                                   PositioningDataInformation geranPositioningData, UtranPositioningDataInfo utranPositioningData,
                                                   CellGlobalIdOrServiceAreaIdOrLAI cellIdOrSaiOrLai, GSNAddress hgmlcAddress, Integer lcsServiceTypeID,
                                                   boolean saiPresent, boolean pseudonymIndicator, AccuracyFulfilmentIndicator accuracyFulfilmentIndicator,
                                                   VelocityEstimate velocityEstimate, Integer sequenceNumber, PeriodicLDRInfo periodicLDRInfo,
                                                   boolean moLrShortCircuitIndicator, GeranGANSSpositioningData geranGANSSpositioningData,
                                                   UtranGANSSpositioningData utranGANSSpositioningData, ServingNodeAddress targetServingNodeForHandover) throws MAPException {
        return this.wrappedDialog.addSubscriberLocationReportRequest(arg0, lcsEvent, lcsClientID, lcsLocationInfo, msisdn, imsi, imei, naEsrd, naEsrk,
            locationEstimate, ageOfLocationEstimate, slrArgExtensionContainer, addLocationEstimate, deferredMTlrData, lcsReferenceNumber,
            geranPositioningData, utranPositioningData, cellIdOrSaiOrLai, hgmlcAddress, lcsServiceTypeID, saiPresent, pseudonymIndicator,
            accuracyFulfilmentIndicator, velocityEstimate, sequenceNumber, periodicLDRInfo, moLrShortCircuitIndicator, geranGANSSpositioningData,
            utranGANSSpositioningData, targetServingNodeForHandover);
    }

    public void addSubscriberLocationReportResponse(long arg0, ISDNAddressString naEsrd, ISDNAddressString naEsrk,
                                                    MAPExtensionContainer mapExtensionContainer) throws MAPException {
        this.wrappedDialog.addSubscriberLocationReportResponse(arg0, naEsrd, naEsrk, mapExtensionContainer);
    }

    @Override
    public String toString() {
        return "MAPDialogLsmWrapper [wrappedDialog=" + wrappedDialog + "]";
    }

    @Override
    public int getShortTimer() {
        return this.wrappedDialog.getShortTimer();
    }

    @Override
    public int getMediumTimer() {
        return this.wrappedDialog.getMediumTimer();
    }

    @Override
    public int getLongTimer() {
        return this.wrappedDialog.getLongTimer();
    }

    @Override
    public Boolean isDoNotSendProtocolVersion() {
        return this.wrappedDialog.isDoNotSendProtocolVersion();
    }

    @Override
    public void setDoNotSendProtocolVersion(Boolean aBoolean) {
        this.wrappedDialog.setDoNotSendProtocolVersion(aBoolean);
    }

    @Override
    public long getIdleTaskTimeout() {
        return this.wrappedDialog.getIdleTaskTimeout();
    }

    @Override
    public void setIdleTaskTimeout(long l) {
        this.wrappedDialog.setIdleTaskTimeout(l);
    }

    @Override
    public long getStartTimeDialog() {
        return this.wrappedDialog.getStartTimeDialog();
    }

    @Override
    public void setExtensionContainer(MAPExtensionContainer mapExtensionContainer) {
        this.wrappedDialog.setExtensionContainer(mapExtensionContainer);
    }
}
