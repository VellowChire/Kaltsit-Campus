package p007cj.mobile.p015wm.common.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class MediaAdSlotIdConfig {
    public SdkAdSlotConfig sdkAdslotConfig;
    public String sdkAdslotId;
    public List<SdkThirdPlatform> sdkThirdPlatforms;

    public SdkAdSlotConfig getSdkAdslotConfig() {
        return this.sdkAdslotConfig;
    }

    public String getSdkAdslotId() {
        return this.sdkAdslotId;
    }

    public List<SdkThirdPlatform> getSdkThirdPlatforms() {
        return this.sdkThirdPlatforms;
    }

    public void setSdkAdslotConfig(SdkAdSlotConfig sdkAdSlotConfig) {
        this.sdkAdslotConfig = sdkAdSlotConfig;
    }

    public void setSdkAdslotId(String str) {
        this.sdkAdslotId = str;
    }

    public void setSdkThirdPlatforms(List<SdkThirdPlatform> list) {
        this.sdkThirdPlatforms = list;
    }

    public String toString() {
        return dexc.dexa("NfjebBetmpuJeDpogjh|telBetmpuJe>(") + this.sdkAdslotId + DinamicTokenizer.TokenSQ + dexc.dexa("-!telUijseQmbugpsnt>") + this.sdkThirdPlatforms + dexc.dexa("-!telBetmpuDpogjh>") + this.sdkAdslotConfig + DinamicTokenizer.TokenRBR;
    }
}
