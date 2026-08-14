package p007cj.mobile.p010ad.codeUtil;

import p007cj.mobile.p015wm.appsdkdex.WMAdSdk;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class WangMCode {
    public String getVersion() {
        return WMAdSdk.getSdkVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-wm", "version-" + getVersion());
    }
}
