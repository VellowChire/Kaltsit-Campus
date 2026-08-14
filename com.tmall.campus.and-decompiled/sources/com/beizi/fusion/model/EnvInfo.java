package com.beizi.fusion.model;

import android.content.Context;
import android.os.Debug;
import com.beizi.fusion.AbstractC6107c7;
import com.beizi.fusion.AbstractC6670vo;
import com.beizi.fusion.C6302j7;
import com.beizi.fusion.C6508q1;
import com.beizi.fusion.C6633uf;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class EnvInfo {
    private String developerMode;
    private String isDebugApk;
    private String isDebugConnected;
    private String isLockScreen;
    private String isSimulator;
    private String isUsb;
    private String isVpn;
    private String isWifiProxy;
    private String isp;
    private String net;
    private String userAgent;

    public EnvInfo(Context context) {
        this.userAgent = C6633uf.m24733a().m24736b(context);
        this.net = String.valueOf(AbstractC6107c7.m20417c(context));
        if (C6508q1.m23854i().m23878s()) {
            this.isp = String.valueOf(AbstractC6107c7.m20419d(context));
        } else {
            this.isp = C6508q1.m23854i().m23875o();
        }
        this.developerMode = String.valueOf(AbstractC6670vo.m25120n(context));
        this.isDebugApk = String.valueOf(AbstractC6670vo.m25119m(context));
        this.isDebugConnected = String.valueOf(Debug.isDebuggerConnected());
        this.isWifiProxy = String.valueOf(AbstractC6670vo.m25122p(context));
        this.isVpn = String.valueOf(AbstractC6670vo.m25109c());
        this.isSimulator = String.valueOf(C6302j7.m22403h().m22404a(context));
    }

    public String getIsp() {
        return this.isp;
    }

    public String getNet() {
        return this.net;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public String isDeveloperMode() {
        return this.developerMode;
    }

    public String isIsDebugApk() {
        return this.isDebugApk;
    }

    public String isIsDebugConnected() {
        return this.isDebugConnected;
    }

    public String isIsLockScreen() {
        return this.isLockScreen;
    }

    public String isIsSimulator() {
        return this.isSimulator;
    }

    public String isIsUsb() {
        return this.isUsb;
    }

    public String isIsVpn() {
        return this.isVpn;
    }

    public String isIsWifiProxy() {
        return this.isWifiProxy;
    }

    public void setDeveloperMode(String str) {
        this.developerMode = str;
    }

    public void setIsDebugApk(String str) {
        this.isDebugApk = str;
    }

    public void setIsDebugConnected(String str) {
        this.isDebugConnected = str;
    }

    public void setIsLockScreen(String str) {
        this.isLockScreen = str;
    }

    public void setIsSimulator(String str) {
        this.isSimulator = str;
    }

    public void setIsUsb(String str) {
        this.isUsb = str;
    }

    public void setIsVpn(String str) {
        this.isVpn = str;
    }

    public void setIsWifiProxy(String str) {
        this.isWifiProxy = str;
    }

    public void setIsp(String str) {
        this.isp = str;
    }

    public void setNet(String str) {
        this.net = str;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }
}
