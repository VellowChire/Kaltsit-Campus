package com.beizi.fusion;

import com.beizi.p235ad.model.BeiZiLocation;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BeiZiCustomController {
    public boolean forbidSensor() {
        return false;
    }

    public String getAndroidId() {
        return null;
    }

    public String getDevOaid() {
        return null;
    }

    public BeiZiLocation getLocation() {
        return null;
    }

    public String getOaidVersion() {
        return null;
    }

    public boolean isCanUseAndroidId() {
        return true;
    }

    public boolean isCanUseAppList() {
        return true;
    }

    public boolean isCanUseGaid() {
        return true;
    }

    public boolean isCanUseLocation() {
        return true;
    }

    public boolean isCanUseOaid() {
        return true;
    }

    public boolean isCanUsePhoneState() {
        return true;
    }

    public boolean isCanUseWifiState() {
        return true;
    }
}
