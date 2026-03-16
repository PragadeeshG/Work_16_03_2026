package com.test1;

public class CoworkParallelSessionHandler {
	private long parallelSessionId;
	private long userId;
	private long primarySessionId;
	private long secondarySessionId;
	private String sessionStartTime;
	private String lastActivityTime;
	private String ipAddress;
	private String deviceFingerprint;
	private long allowedParallelSessions;
	private long currentParallelSessions;
	private String policyViolationFlag;

	public CoworkParallelSessionHandler() {

	}

	public CoworkParallelSessionHandler(long parallelSessionId, long userId, long primarySessionId,
			long secondarySessionId, String sessionStartTime, String lastActivityTime, String ipAddress,
			String deviceFingerprint, long allowedParallelSessions, long currentParallelSessions,
			String policyViolationFlag) {
		super();
		this.parallelSessionId = parallelSessionId;
		this.userId = userId;
		this.primarySessionId = primarySessionId;
		this.secondarySessionId = secondarySessionId;
		this.sessionStartTime = sessionStartTime;
		this.lastActivityTime = lastActivityTime;
		this.ipAddress = ipAddress;
		this.deviceFingerprint = deviceFingerprint;
		this.allowedParallelSessions = allowedParallelSessions;
		this.currentParallelSessions = currentParallelSessions;
		this.policyViolationFlag = policyViolationFlag;
	}

	public long getParallelSessionId() {
		return parallelSessionId;
	}

	public void setParallelSessionId(long parallelSessionId) {
		this.parallelSessionId = parallelSessionId;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public long getPrimarySessionId() {
		return primarySessionId;
	}

	public void setPrimarySessionId(long primarySessionId) {
		this.primarySessionId = primarySessionId;
	}

	public long getSecondarySessionId() {
		return secondarySessionId;
	}

	public void setSecondarySessionId(long secondarySessionId) {
		this.secondarySessionId = secondarySessionId;
	}

	public String getSessionStartTime() {
		return sessionStartTime;
	}

	public void setSessionStartTime(String sessionStartTime) {
		this.sessionStartTime = sessionStartTime;
	}

	public String getLastActivityTime() {
		return lastActivityTime;
	}

	public void setLastActivityTime(String lastActivityTime) {
		this.lastActivityTime = lastActivityTime;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getDeviceFingerprint() {
		return deviceFingerprint;
	}

	public void setDeviceFingerprint(String deviceFingerprint) {
		this.deviceFingerprint = deviceFingerprint;
	}

	public long getAllowedParallelSessions() {
		return allowedParallelSessions;
	}

	public void setAllowedParallelSessions(long allowedParallelSessions) {
		this.allowedParallelSessions = allowedParallelSessions;
	}

	public long getCurrentParallelSessions() {
		return currentParallelSessions;
	}

	public void setCurrentParallelSessions(long currentParallelSessions) {
		this.currentParallelSessions = currentParallelSessions;
	}

	public String getPolicyViolationFlag() {
		return policyViolationFlag;
	}

	public void setPolicyViolationFlag(String policyViolationFlag) {
		this.policyViolationFlag = policyViolationFlag;
	}

}
