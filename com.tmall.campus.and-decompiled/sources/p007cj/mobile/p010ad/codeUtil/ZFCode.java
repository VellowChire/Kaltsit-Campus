package p007cj.mobile.p010ad.codeUtil;

import cj.mobile.zf.ZFCJAdSdk;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class ZFCode {
    public String getVersionCode() {
        return ZFCJAdSdk.getSdkVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-zf", "version-" + ZFCJAdSdk.getSdkVersion());
    }
}
