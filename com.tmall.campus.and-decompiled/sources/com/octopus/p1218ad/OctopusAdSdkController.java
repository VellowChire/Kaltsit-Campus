package com.octopus.p1218ad;

import com.octopus.p1218ad.model.OctLocation;
import com.octopus.p1218ad.model.ShakeValue;

/* JADX INFO: loaded from: classes6.dex */
public abstract class OctopusAdSdkController {
    public OctLocation getLocation() {
        return null;
    }

    public ShakeValue getShakeValue() {
        return null;
    }

    public boolean isCanShake() {
        return true;
    }

    public boolean isCanUseAppList() {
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

    public boolean isShowFeedBack() {
        return true;
    }

    public boolean isUseHttps() {
        return false;
    }

    public String getImei() {
        return "";
    }

    public String getOaid() {
        return "";
    }

    public String getAuthorities() {
        return "";
    }
}
