package com.bytedance.sdk.openadsdk.mediation.bridge.custom;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 309, 310, 311})
public class MediationCustomInitConfig {

    /* JADX INFO: renamed from: a */
    private String f52333a;

    /* JADX INFO: renamed from: dt */
    private String f52334dt;

    /* JADX INFO: renamed from: fo */
    private String f52335fo;

    /* JADX INFO: renamed from: g */
    private String f52336g;

    /* JADX INFO: renamed from: i */
    private String f52337i;

    /* JADX INFO: renamed from: mj */
    private String f52338mj;

    /* JADX INFO: renamed from: t */
    private String f52339t;

    /* JADX INFO: renamed from: vf */
    private String f52340vf;

    /* JADX INFO: renamed from: w */
    private String f52341w;

    /* JADX INFO: renamed from: y */
    private String f52342y;

    /* JADX INFO: renamed from: z */
    private String f52343z;

    public MediationCustomInitConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f52339t = str;
        this.f52340vf = str2;
        this.f52333a = str3;
        this.f52334dt = str4;
        this.f52337i = str5;
        this.f52341w = str6;
        this.f52338mj = str7;
        this.f52342y = str8;
        this.f52336g = str9;
        this.f52335fo = str10;
        this.f52343z = str11;
    }

    public MediationCustomInitConfig(ValueSet valueSet) {
        if (valueSet != null) {
            this.f52339t = valueSet.stringValue(8003);
            this.f52340vf = valueSet.stringValue(8534);
            this.f52333a = valueSet.stringValue(8535);
            this.f52334dt = valueSet.stringValue(8536);
            this.f52337i = valueSet.stringValue(8537);
            this.f52341w = valueSet.stringValue(8538);
            this.f52338mj = valueSet.stringValue(8539);
            this.f52342y = valueSet.stringValue(8540);
            this.f52336g = valueSet.stringValue(8541);
            this.f52335fo = valueSet.stringValue(8542);
            this.f52343z = valueSet.stringValue(8543);
        }
    }

    public String getAppId() {
        return this.f52340vf;
    }

    public String getAppKey() {
        return this.f52333a;
    }

    public String getADNName() {
        return this.f52339t;
    }

    public String getAdnInitClassName() {
        return this.f52334dt;
    }

    public String getBannerClassName() {
        return this.f52337i;
    }

    public String getInterstitialClassName() {
        return this.f52341w;
    }

    public String getRewardClassName() {
        return this.f52338mj;
    }

    public String getFullVideoClassName() {
        return this.f52342y;
    }

    public String getSplashClassName() {
        return this.f52336g;
    }

    public String getFeedClassName() {
        return this.f52335fo;
    }

    public String getDrawClassName() {
        return this.f52343z;
    }

    public String toString() {
        return "MediationCustomInitConfig{mAppId='" + this.f52340vf + DinamicTokenizer.TokenSQ + ", mAppKey='" + this.f52333a + DinamicTokenizer.TokenSQ + ", mADNName='" + this.f52339t + DinamicTokenizer.TokenSQ + ", mAdnInitClassName='" + this.f52334dt + DinamicTokenizer.TokenSQ + ", mBannerClassName='" + this.f52337i + DinamicTokenizer.TokenSQ + ", mInterstitialClassName='" + this.f52341w + DinamicTokenizer.TokenSQ + ", mRewardClassName='" + this.f52338mj + DinamicTokenizer.TokenSQ + ", mFullVideoClassName='" + this.f52342y + DinamicTokenizer.TokenSQ + ", mSplashClassName='" + this.f52336g + DinamicTokenizer.TokenSQ + ", mFeedClassName='" + this.f52335fo + DinamicTokenizer.TokenSQ + ", mDrawClassName='" + this.f52343z + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
