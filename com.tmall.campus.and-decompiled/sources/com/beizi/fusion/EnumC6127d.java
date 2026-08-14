package com.beizi.fusion;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.beizi.fusion.d */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6127d {
    BANNER("banner", "4"),
    NATIVE("native", "3"),
    UNIFIED("unified", ""),
    INTERSTITIAL(MediationConstant.RIT_TYPE_INTERSTITIAL, "2"),
    VIDEO("video", ""),
    SPLASH(MediationConstant.RIT_TYPE_SPLASH, "1"),
    S2S("S2S", "");


    /* JADX INFO: renamed from: a */
    private final String f23396a;

    /* JADX INFO: renamed from: b */
    private final String f23397b;

    EnumC6127d(String str, String str2) {
        this.f23396a = str;
        this.f23397b = str2;
    }

    /* JADX INFO: renamed from: b */
    public String m20510b() {
        return this.f23397b;
    }

    /* JADX INFO: renamed from: c */
    public String m20511c() {
        return this.f23396a;
    }
}
