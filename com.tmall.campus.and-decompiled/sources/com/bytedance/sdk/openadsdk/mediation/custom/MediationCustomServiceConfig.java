package com.bytedance.sdk.openadsdk.mediation.custom;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 310, 1647})
public final class MediationCustomServiceConfig {

    /* JADX INFO: renamed from: a */
    private String f52406a;

    /* JADX INFO: renamed from: dt */
    private int f52407dt;

    /* JADX INFO: renamed from: i */
    private String f52408i;

    /* JADX INFO: renamed from: t */
    private int f52409t;

    /* JADX INFO: renamed from: vf */
    private String f52410vf;

    /* JADX INFO: renamed from: w */
    private Map<String, Object> f52411w = new HashMap();

    public MediationCustomServiceConfig(String str, String str2, int i, int i2, String str3) {
        this.f52410vf = str;
        this.f52406a = str2;
        this.f52409t = i;
        this.f52407dt = i2;
        this.f52408i = str3;
    }

    public MediationCustomServiceConfig(ValueSet valueSet) {
        if (valueSet != null) {
            this.f52410vf = valueSet.stringValue(8003);
            this.f52406a = valueSet.stringValue(2);
            this.f52409t = valueSet.intValue(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes);
            this.f52407dt = valueSet.intValue(8094);
            this.f52408i = valueSet.stringValue(8547);
            Map<? extends String, ? extends Object> map = (Map) valueSet.objectValue(8075, Map.class);
            if (map == null || map.size() <= 0) {
                return;
            }
            this.f52411w.putAll(map);
        }
    }

    public String getADNNetworkName() {
        return this.f52410vf;
    }

    public String getADNNetworkSlotId() {
        return this.f52406a;
    }

    public int getAdStyleType() {
        return this.f52409t;
    }

    public int getSubAdtype() {
        return this.f52407dt;
    }

    public String getCustomAdapterJson() {
        return this.f52408i;
    }

    public Map<String, Object> getExtraData() {
        return this.f52411w;
    }

    public String toString() {
        return "MediationCustomServiceConfig{mADNNetworkName='" + this.f52410vf + DinamicTokenizer.TokenSQ + ", mADNNetworkSlotId='" + this.f52406a + DinamicTokenizer.TokenSQ + ", mAdStyleType=" + this.f52409t + ", mSubAdtype=" + this.f52407dt + ", mCustomAdapterJson='" + this.f52408i + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
