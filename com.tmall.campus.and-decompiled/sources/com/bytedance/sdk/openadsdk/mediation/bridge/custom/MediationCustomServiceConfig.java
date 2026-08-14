package com.bytedance.sdk.openadsdk.mediation.bridge.custom;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 309, 310, 1647})
public final class MediationCustomServiceConfig {

    /* JADX INFO: renamed from: a */
    private String f52351a;

    /* JADX INFO: renamed from: dt */
    private int f52352dt;

    /* JADX INFO: renamed from: i */
    private String f52353i;

    /* JADX INFO: renamed from: t */
    private int f52354t;

    /* JADX INFO: renamed from: vf */
    private String f52355vf;

    public MediationCustomServiceConfig(String str, String str2, int i, int i2, String str3) {
        this.f52355vf = str;
        this.f52351a = str2;
        this.f52354t = i;
        this.f52352dt = i2;
        this.f52353i = str3;
    }

    public MediationCustomServiceConfig(ValueSet valueSet) {
        if (valueSet != null) {
            this.f52355vf = valueSet.stringValue(8003);
            this.f52351a = valueSet.stringValue(2);
            this.f52354t = valueSet.intValue(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes);
            this.f52352dt = valueSet.intValue(8094);
            this.f52353i = valueSet.stringValue(8547);
        }
    }

    public String getADNNetworkName() {
        return this.f52355vf;
    }

    public String getADNNetworkSlotId() {
        return this.f52351a;
    }

    public int getAdStyleType() {
        return this.f52354t;
    }

    public int getSubAdtype() {
        return this.f52352dt;
    }

    public String getCustomAdapterJson() {
        return this.f52353i;
    }

    public String toString() {
        return "MediationCustomServiceConfig{mADNNetworkName='" + this.f52355vf + DinamicTokenizer.TokenSQ + ", mADNNetworkSlotId='" + this.f52351a + DinamicTokenizer.TokenSQ + ", mAdStyleType=" + this.f52354t + ", mSubAdtype=" + this.f52352dt + ", mCustomAdapterJson='" + this.f52353i + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
