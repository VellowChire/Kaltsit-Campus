package p007cj.mobile.p010ad.codeUtil;

import p007cj.mobile.adsdk.lib.PtgSDKConfig;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class FWCode {
    public String getVersionCode() {
        return "ly-" + new PtgSDKConfig().getSdkVersionName();
    }

    public void printVersionCode() {
        LogUtils.logI("code-fw", "version-ly-" + new PtgSDKConfig().getSdkVersionName());
    }
}
