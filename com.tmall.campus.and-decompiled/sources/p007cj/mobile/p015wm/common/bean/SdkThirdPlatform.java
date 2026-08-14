package p007cj.mobile.p015wm.common.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class SdkThirdPlatform {
    public String classType;

    /* JADX INFO: renamed from: id */
    public int f4275id;
    public String name;
    public int requestIndex;
    public SdkThirdPlatformAdslotConfig sdkThirdAdslotConfig;

    public String getClassType() {
        return this.classType;
    }

    public int getId() {
        return this.f4275id;
    }

    public String getName() {
        return this.name;
    }

    public int getRequestIndex() {
        return this.requestIndex;
    }

    public SdkThirdPlatformAdslotConfig getSdkThirdAdslotConfig() {
        return this.sdkThirdAdslotConfig;
    }

    public void setClassType(String str) {
        this.classType = str;
    }

    public void setId(int i) {
        this.f4275id = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRequestIndex(int i) {
        this.requestIndex = i;
    }

    public void setSdkThirdAdslotConfig(SdkThirdPlatformAdslotConfig sdkThirdPlatformAdslotConfig) {
        this.sdkThirdAdslotConfig = sdkThirdPlatformAdslotConfig;
    }

    public String toString() {
        return dexc.dexa("TelUijseQmbugpsn|je>") + this.f4275id + dexc.dexa("-!obnf>(") + this.name + DinamicTokenizer.TokenSQ + dexc.dexa("-!dmbttUzqf>(") + this.classType + DinamicTokenizer.TokenSQ + dexc.dexa("-!telUijseBetmpuDpogjh>") + this.sdkThirdAdslotConfig + DinamicTokenizer.TokenRBR;
    }
}
