package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.cfg;

import com.amap.api.services.district.DistrictSearchQuery;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.mobile.auth.gatewayauth.Constant;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConfigRequestModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "appId")
    private String appID;

    @InterfaceC6439ng(key = "brand")
    private String brand;

    @InterfaceC6439ng(key = "carrier")
    private String carrier;

    @InterfaceC6439ng(key = "coaid")
    private String coaid;

    @InterfaceC6439ng(key = "connectType")
    private int connectType;

    @InterfaceC6439ng(key = DistrictSearchQuery.KEYWORDS_COUNTRY)
    private String country;

    @InterfaceC6439ng(key = "country_CN")
    private int country_CN;

    @InterfaceC6439ng(key = "density")
    private float density;

    @InterfaceC6439ng(key = "deviceName")
    private String deviceName;

    @InterfaceC6439ng(key = "deviceType")
    private int deviceType;

    @InterfaceC6439ng(key = "fileMark")
    private String fileMark;

    @InterfaceC6439ng(key = "harddiskSize")
    private String hardDiskSize;

    @InterfaceC6439ng(key = "language")
    private String language;

    @InterfaceC6439ng(key = "manufacturer")
    private String manufacturer;

    @InterfaceC6439ng(key = "model")
    private String model;

    @InterfaceC6439ng(key = "oaid")
    private String oaid;

    @InterfaceC6439ng(key = Constant.PROTOCOL_WEB_VIEW_ORIENTATION)
    private int orientation;

    /* JADX INFO: renamed from: os */
    @InterfaceC6439ng(key = "os")
    private int f23078os;

    @InterfaceC6439ng(key = "osVersion")
    private String osVersion;

    @InterfaceC6439ng(key = "physicalMemory")
    private String physicalMemory;

    @InterfaceC6439ng(key = "planIds")
    private List<String> planIds;

    @InterfaceC6439ng(key = "ppi")
    private float ppi;

    @InterfaceC6439ng(key = "requestUrlMD5")
    private String requestUrlMD5;

    @InterfaceC6439ng(key = "resolutionHeight")
    private int resolutionHeight;

    @InterfaceC6439ng(key = "resolutionWidth")
    private int resolutionWidth;

    @InterfaceC6439ng(key = "said")
    private String said;

    @InterfaceC6439ng(key = "screenHeight")
    private int screenHeight;

    @InterfaceC6439ng(key = "screenWidth")
    private int screenWidth;

    @InterfaceC6439ng(key = "sdkVersion")
    private String sdkVersion;

    @InterfaceC6439ng(key = "spaceStrategyMD5")
    private String spaceStrategyMD5 = "";

    @InterfaceC6439ng(key = "statisticsMD5")
    private String statisticsMD5;

    @InterfaceC6439ng(key = "timeStamp")
    private long timeStamp;

    @InterfaceC6439ng(key = "timeZone")
    private String timeZone;

    @InterfaceC6439ng(key = "updateMark")
    private String updateMark;

    @InterfaceC6439ng(key = "updateMD5")
    private String updateMd5;

    @InterfaceC6439ng(key = "userAgent")
    private String userAgent;

    public void setAppID(String str) {
        this.appID = str;
    }

    public void setBetaPlanIds(List<String> list) {
        this.planIds = list;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setCOAID(String str) {
        this.coaid = str;
    }

    public void setCarrier(String str) {
        this.carrier = str;
    }

    public void setConnectType(int i) {
        this.connectType = i;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setCountry_CN(int i) {
        this.country_CN = i;
    }

    public void setDensity(float f) {
        this.density = f;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceType(int i) {
        this.deviceType = i;
    }

    public void setFileMark(String str) {
        this.fileMark = str;
    }

    public void setHardDiskSize(String str) {
        this.hardDiskSize = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setOAID(String str) {
        this.oaid = str;
    }

    public void setOrientation(int i) {
        this.orientation = i;
    }

    public void setOs(int i) {
        this.f23078os = i;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setPhysicalMemory(String str) {
        this.physicalMemory = str;
    }

    public void setPpi(float f) {
        this.ppi = f;
    }

    public void setRequestUrlMD5(String str) {
        this.requestUrlMD5 = str;
    }

    public void setResolutionHeight(int i) {
        this.resolutionHeight = i;
    }

    public void setResolutionWidth(int i) {
        this.resolutionWidth = i;
    }

    public void setSAID(String str) {
        this.said = str;
    }

    public void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    public void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    public void setSdkVersion(String str) {
        this.sdkVersion = str;
    }

    public void setStatisticsMD5(String str) {
        this.statisticsMD5 = str;
    }

    public void setStrategyMD5(String str) {
        this.spaceStrategyMD5 = str;
    }

    public void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public void setTimeZone(String str) {
        this.timeZone = str;
    }

    public void setUpdateMark(String str) {
        this.updateMark = str;
    }

    public void setUpdateMd5(String str) {
        this.updateMd5 = str;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }
}
