package com.test1;

public class CoworkSessionAuditHandler {
	private long auditHandlerId;
	private long sessionId;
	private long userId;
	private String auditEventType;
	private String auditDescription;
	private String eventTimestamp;
	private String ipAddress;
	private String deviceType;
	private String browserInfo;
	private String geoLocation;
	private String riskLevel;
	private String handledBy;
	private String handledTimestamp;

	public CoworkSessionAuditHandler() {

	}

	public CoworkSessionAuditHandler(long auditHandlerId, long sessionId, long userId, String auditEventType,
			String auditDescription, String eventTimestamp, String ipAddress, String deviceType, String browserInfo,
			String geoLocation, String riskLevel, String handledBy, String handledTimestamp) {
		super();
		this.auditHandlerId = auditHandlerId;
		this.sessionId = sessionId;
		this.userId = userId;
		this.auditEventType = auditEventType;
		this.auditDescription = auditDescription;
		this.eventTimestamp = eventTimestamp;
		this.ipAddress = ipAddress;
		this.deviceType = deviceType;
		this.browserInfo = browserInfo;
		this.geoLocation = geoLocation;
		this.riskLevel = riskLevel;
		this.handledBy = handledBy;
		this.handledTimestamp = handledTimestamp;
	}

	public long getAuditHandlerId() {
		return auditHandlerId;
	}

	public void setAuditHandlerId(long auditHandlerId) {
		this.auditHandlerId = auditHandlerId;
	}

	public long getSessionId() {
		return sessionId;
	}

	public void setSessionId(long sessionId) {
		this.sessionId = sessionId;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getAuditEventType() {
		return auditEventType;
	}

	public void setAuditEventType(String auditEventType) {
		this.auditEventType = auditEventType;
	}

	public String getAuditDescription() {
		return auditDescription;
	}

	public void setAuditDescription(String auditDescription) {
		this.auditDescription = auditDescription;
	}

	public String getEventTimestamp() {
		return eventTimestamp;
	}

	public void setEventTimestamp(String eventTimestamp) {
		this.eventTimestamp = eventTimestamp;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getDeviceType() {
		return deviceType;
	}

	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
	}

	public String getBrowserInfo() {
		return browserInfo;
	}

	public void setBrowserInfo(String browserInfo) {
		this.browserInfo = browserInfo;
	}

	public String getGeoLocation() {
		return geoLocation;
	}

	public void setGeoLocation(String geoLocation) {
		this.geoLocation = geoLocation;
	}

	public String getRiskLevel() {
		return riskLevel;
	}

	public void setRiskLevel(String riskLevel) {
		this.riskLevel = riskLevel;
	}

	public String getHandledBy() {
		return handledBy;
	}

	public void setHandledBy(String handledBy) {
		this.handledBy = handledBy;
	}

	public String getHandledTimestamp() {
		return handledTimestamp;
	}

	public void setHandledTimestamp(String handledTimestamp) {
		this.handledTimestamp = handledTimestamp;
	}

}
