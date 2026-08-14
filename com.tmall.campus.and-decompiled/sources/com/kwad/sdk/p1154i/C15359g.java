package com.kwad.sdk.p1154i;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.i.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15359g {

    /* JADX INFO: renamed from: Nt */
    private String f59683Nt;
    private Map<String, String> aAS;
    private JSONObject aLM;
    private String aQZ;
    private String aRa;
    private String aWY;
    private String aWc;
    private String appId;
    private JSONObject biw;
    private boolean bix;
    private String sdkVersion;

    private C15359g() {
    }

    /* JADX INFO: renamed from: RL */
    public static C15359g m69985RL() {
        return new C15359g();
    }

    /* JADX INFO: renamed from: gP */
    public final C15359g m69991gP(String str) {
        this.appId = str;
        return this;
    }

    /* JADX INFO: renamed from: gQ */
    public final C15359g m69992gQ(String str) {
        this.sdkVersion = str;
        return this;
    }

    /* JADX INFO: renamed from: gR */
    public final C15359g m69993gR(String str) {
        this.aRa = str;
        return this;
    }

    /* JADX INFO: renamed from: gS */
    public final C15359g m69994gS(String str) {
        this.f59683Nt = str;
        return this;
    }

    /* JADX INFO: renamed from: gT */
    public final C15359g m69995gT(String str) {
        this.aWY = str;
        return this;
    }

    /* JADX INFO: renamed from: gU */
    public final C15359g m69996gU(String str) {
        this.aQZ = str;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final C15359g m69999n(JSONObject jSONObject) {
        this.biw = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: cd */
    public final C15359g m69990cd(boolean z) {
        this.bix = z;
        return this;
    }

    /* JADX INFO: renamed from: gV */
    public final C15359g m69997gV(String str) {
        this.aWc = str;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final C15359g m69998i(Map<String, String> map) {
        this.aAS = map;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final C15359g m70000o(JSONObject jSONObject) {
        this.aLM = jSONObject;
        return this;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getOaid() {
        return this.aRa;
    }

    public final String getDeviceId() {
        return this.f59683Nt;
    }

    public final String getAndroidId() {
        return this.aWY;
    }

    public final String getImei() {
        return this.aQZ;
    }

    /* JADX INFO: renamed from: RM */
    public final JSONObject m69986RM() {
        return this.biw;
    }

    /* JADX INFO: renamed from: RN */
    public final boolean m69987RN() {
        return this.bix;
    }

    /* JADX INFO: renamed from: RO */
    public final String m69988RO() {
        return this.aWc;
    }

    public final Map<String, String> getRequestHeader() {
        return this.aAS;
    }

    /* JADX INFO: renamed from: RP */
    public final JSONObject m69989RP() {
        return this.aLM;
    }
}
