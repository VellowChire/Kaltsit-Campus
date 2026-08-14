package com.bytedance.sdk.openadsdk.mediation.custom;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 310, 311})
public class MediationCustomInitConfig {

    /* JADX INFO: renamed from: a */
    private String f52395a;

    /* JADX INFO: renamed from: dt */
    private String f52396dt;

    /* JADX INFO: renamed from: fo */
    private String f52397fo;

    /* JADX INFO: renamed from: g */
    private String f52398g;

    /* JADX INFO: renamed from: i */
    private String f52399i;

    /* JADX INFO: renamed from: mj */
    private String f52400mj;

    /* JADX INFO: renamed from: t */
    private String f52401t;

    /* JADX INFO: renamed from: vf */
    private String f52402vf;

    /* JADX INFO: renamed from: w */
    private String f52403w;

    /* JADX INFO: renamed from: y */
    private String f52404y;

    /* JADX INFO: renamed from: z */
    private String f52405z;

    public MediationCustomInitConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f52401t = str;
        this.f52402vf = str2;
        this.f52395a = str3;
        this.f52396dt = str4;
        this.f52399i = str5;
        this.f52403w = str6;
        this.f52400mj = str7;
        this.f52404y = str8;
        this.f52398g = str9;
        this.f52397fo = str10;
        this.f52405z = str11;
    }

    public MediationCustomInitConfig(ValueSet valueSet) {
        if (valueSet != null) {
            this.f52401t = valueSet.stringValue(8003);
            this.f52402vf = valueSet.stringValue(8534);
            this.f52395a = valueSet.stringValue(8535);
            this.f52396dt = valueSet.stringValue(8536);
            this.f52399i = valueSet.stringValue(8537);
            this.f52403w = valueSet.stringValue(8538);
            this.f52400mj = valueSet.stringValue(8539);
            this.f52404y = valueSet.stringValue(8540);
            this.f52398g = valueSet.stringValue(8541);
            this.f52397fo = valueSet.stringValue(8542);
            this.f52405z = valueSet.stringValue(8543);
        }
    }

    public String getAppId() {
        return this.f52402vf;
    }

    public String getAppKey() {
        return this.f52395a;
    }

    public String getADNName() {
        return this.f52401t;
    }

    public String getAdnInitClassName() {
        return this.f52396dt;
    }

    public String getBannerClassName() {
        return this.f52399i;
    }

    public String getInterstitialClassName() {
        return this.f52403w;
    }

    public String getRewardClassName() {
        return this.f52400mj;
    }

    public String getFullVideoClassName() {
        return this.f52404y;
    }

    public String getSplashClassName() {
        return this.f52398g;
    }

    public String getFeedClassName() {
        return this.f52397fo;
    }

    public String getDrawClassName() {
        return this.f52405z;
    }

    public String toString() {
        return "MediationCustomInitConfig{mAppId='" + this.f52402vf + DinamicTokenizer.TokenSQ + ", mAppKey='" + this.f52395a + DinamicTokenizer.TokenSQ + ", mADNName='" + this.f52401t + DinamicTokenizer.TokenSQ + ", mAdnInitClassName='" + this.f52396dt + DinamicTokenizer.TokenSQ + ", mBannerClassName='" + this.f52399i + DinamicTokenizer.TokenSQ + ", mInterstitialClassName='" + this.f52403w + DinamicTokenizer.TokenSQ + ", mRewardClassName='" + this.f52400mj + DinamicTokenizer.TokenSQ + ", mFullVideoClassName='" + this.f52404y + DinamicTokenizer.TokenSQ + ", mSplashClassName='" + this.f52398g + DinamicTokenizer.TokenSQ + ", mFeedClassName='" + this.f52397fo + DinamicTokenizer.TokenSQ + ", mDrawClassName='" + this.f52405z + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
