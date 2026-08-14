package com.alibaba.analytics.core.device;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceInfo {
    public String imei = "";
    public String imsi = "";
    public String carrier = "";
    public String deviceId = "";
    public String deviceModel = "";
    public String country = "";
    public String language = "";
    public String timezone = "";
    public String resolution = "";
    public String access = "";
    public String accessSubType = "";
    public String brand = "";
    public String appVersion = "";
    public String versionCode = "";
    public String osName = "";
    public String osVersion = "";
    public int screenWidth = 0;
    public int screenHeight = 0;
    public String utdid = "";

    public void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    public void setScreenHeight(int i) {
        this.screenHeight = i;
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

    public void setCarrier(String str) {
        this.carrier = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setTimezone(String str) {
        this.timezone = str;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setAccess(String str) {
        this.access = str;
    }

    public void setAccessSubType(String str) {
        this.accessSubType = str;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setVersionCode(String str) {
        this.versionCode = str;
    }

    public void setOsName(String str) {
        this.osName = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setUtdid(String str) {
        this.utdid = str;
    }
}
