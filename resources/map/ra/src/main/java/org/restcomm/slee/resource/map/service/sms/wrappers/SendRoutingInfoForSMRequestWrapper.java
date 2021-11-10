package org.restcomm.slee.resource.map.service.sms.wrappers;

import org.restcomm.protocols.ss7.map.api.primitives.AddressString;
import org.restcomm.protocols.ss7.map.api.primitives.IMSI;
import org.restcomm.protocols.ss7.map.api.primitives.ISDNAddressString;
import org.restcomm.protocols.ss7.map.api.primitives.MAPExtensionContainer;
import org.restcomm.protocols.ss7.map.api.service.mobility.subscriberManagement.TeleserviceCode;
import org.restcomm.protocols.ss7.map.api.service.sms.CorrelationID;
import org.restcomm.protocols.ss7.map.api.service.sms.SMDeliveryNotIntended;
import org.restcomm.protocols.ss7.map.api.service.sms.SM_RP_MTI;
import org.restcomm.protocols.ss7.map.api.service.sms.SM_RP_SMEA;
import org.restcomm.protocols.ss7.map.api.service.sms.SendRoutingInfoForSMRequest;


/**
 * 
 * @author amit bhayani
 *
 */
public class SendRoutingInfoForSMRequestWrapper extends SmsMessageWrapper<SendRoutingInfoForSMRequest> implements
		SendRoutingInfoForSMRequest {

	private static final String EVENT_TYPE_NAME = "ss7.map.service.sms.SEND_ROUTING_INFO_FOR_SM_REQUEST";

	public SendRoutingInfoForSMRequestWrapper(MAPDialogSmsWrapper mAPDialog, SendRoutingInfoForSMRequest req) {
		super(mAPDialog, EVENT_TYPE_NAME, req);
	}

	public MAPExtensionContainer getExtensionContainer() {
		return this.wrappedEvent.getExtensionContainer();
	}

	public boolean getGprsSupportIndicator() {
		return this.wrappedEvent.getGprsSupportIndicator();
	}

	public ISDNAddressString getMsisdn() {
		return this.wrappedEvent.getMsisdn();
	}

	public SM_RP_MTI getSM_RP_MTI() {
		return this.wrappedEvent.getSM_RP_MTI();
	}

	public SM_RP_SMEA getSM_RP_SMEA() {
		return this.wrappedEvent.getSM_RP_SMEA();
	}

	@Override
	public SMDeliveryNotIntended getSmDeliveryNotIntended() {
		return this.wrappedEvent.getSmDeliveryNotIntended();
	}

	@Override
	public boolean getIpSmGwGuidanceIndicator() {
		return this.wrappedEvent.getIpSmGwGuidanceIndicator();
	}

	@Override
	public IMSI getImsi() {
		return this.wrappedEvent.getImsi();
	}

	@Override
	public boolean getT4TriggerIndicator() {
		return false;
	}

	@Override
	public boolean getSingleAttemptDelivery() {
		return this.wrappedEvent.getT4TriggerIndicator();
	}

	@Override
	public CorrelationID getCorrelationID() {
		return this.wrappedEvent.getCorrelationID();
	}

	public AddressString getServiceCentreAddress() {
		return this.wrappedEvent.getServiceCentreAddress();
	}

	public boolean getSm_RP_PRI() {
		return this.wrappedEvent.getSm_RP_PRI();
	}

	public TeleserviceCode getTeleservice() {
		return this.wrappedEvent.getTeleservice();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "SendRoutingInfoForSMRequestWrapper [wrapped=" + this.wrappedEvent + "]";
	}

}
