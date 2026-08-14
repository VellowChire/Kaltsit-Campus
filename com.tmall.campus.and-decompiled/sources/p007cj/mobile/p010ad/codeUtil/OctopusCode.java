package p007cj.mobile.p010ad.codeUtil;

import cj.mobile.zy.ad.LYAd;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class OctopusCode {
    public String getVersionCode() {
        return LYAd.getSdkVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-zy", "version-" + getVersionCode());
    }
}
