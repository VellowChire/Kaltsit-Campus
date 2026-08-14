package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.ext;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ReqDeviceExtModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "coaid")
    private String coaid;

    @InterfaceC6439ng(key = "coreVersion")
    private String coreVersion;

    @InterfaceC6439ng(key = "deviceName")
    private String deviceName;

    @InterfaceC6439ng(key = "fileMark")
    private String fileMark;

    @InterfaceC6439ng(key = "harddiskSize")
    private String hardDiskSize;

    @InterfaceC6439ng(key = "hoaid")
    private String honorOAID;

    @InterfaceC6439ng(key = "isDeveloper")
    private int isDeveloper;

    @InterfaceC6439ng(key = "isPrompt")
    private int isPrompt;

    @InterfaceC6439ng(key = "oaid")
    private String oaid;

    @InterfaceC6439ng(key = "openSDKVersion")
    private String openSDKVersion;

    @InterfaceC6439ng(key = "physicalMemory")
    private String physicalMemory;

    @InterfaceC6439ng(key = "romv")
    private String romVersion;

    @InterfaceC6439ng(key = "said")
    private String said;

    @InterfaceC6439ng(key = "storeVersion")
    private String storeVersion;

    @InterfaceC6439ng(key = "updateMark")
    private String updateMark;

    @InterfaceC6439ng(key = "wxInstall")
    private int wxInstall;

    @InterfaceC6439ng(key = "wxVersion")
    private String wxVersion;

    public void setCoaid(String str) {
        this.coaid = str;
    }

    public void setCoreVersion(String str) {
        this.coreVersion = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setFileMark(String str) {
        this.fileMark = str;
    }

    public void setHardDiskSize(String str) {
        this.hardDiskSize = str;
    }

    public void setHonorOAID(String str) {
        this.honorOAID = str;
    }

    public void setIsDeveloper(int i) {
        this.isDeveloper = i;
    }

    public void setIsPrompt(int i) {
        this.isPrompt = i;
    }

    public void setOaid(String str) {
        this.oaid = str;
    }

    public void setOpenSDKVersion(String str) {
        this.openSDKVersion = str;
    }

    public void setPhysicalMemory(String str) {
        this.physicalMemory = str;
    }

    public void setRomVersion(String str) {
        this.romVersion = str;
    }

    public void setSaid(String str) {
        this.said = str;
    }

    public void setStoreVersion(String str) {
        this.storeVersion = str;
    }

    public void setUpdateMark(String str) {
        this.updateMark = str;
    }

    public void setWxInstall(boolean z) {
        this.wxInstall = z ? 1 : 0;
    }

    public void setWxSupportApiVersion(String str) {
        this.wxVersion = str;
    }
}
