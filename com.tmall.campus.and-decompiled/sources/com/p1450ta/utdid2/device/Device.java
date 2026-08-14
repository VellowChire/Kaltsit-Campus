package com.p1450ta.utdid2.device;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class Device {
    private String imei = "";
    private String imsi = "";
    private String deviceId = "";
    private String utdid = "";
    private long mCreateTimestamp = 0;
    private long mCheckSum = 0;

    public long getCheckSum() {
        return this.mCheckSum;
    }

    public void setCheckSum(long j) {
        this.mCheckSum = j;
    }

    public long getCreateTimestamp() {
        return this.mCreateTimestamp;
    }

    public void setCreateTimestamp(long j) {
        this.mCreateTimestamp = j;
    }

    public String getImei() {
        return this.imei;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public String getImsi() {
        return this.imsi;
    }

    public void setImsi(String str) {
        this.imsi = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public String getUtdid() {
        return this.utdid;
    }

    public void setUtdid(String str) {
        this.utdid = str;
    }
}
