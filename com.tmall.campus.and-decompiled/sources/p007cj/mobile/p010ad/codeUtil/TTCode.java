package p007cj.mobile.p010ad.codeUtil;

import com.bytedance.sdk.openadsdk.TTAdSdk;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class TTCode {
    public String getVersionCode() {
        return TTAdSdk.getAdManager().getSDKVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-csj", "version-" + TTAdSdk.getAdManager().getSDKVersion());
    }
}
