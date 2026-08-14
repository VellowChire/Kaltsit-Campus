package p007cj.mobile.p010ad.codeUtil;

import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class JTCode {
    public String getVersionCode() {
        return JuTuiAdSdk.getVersionName();
    }

    public void printVersionCode() {
        LogUtils.logI("code-jt", "version-" + JuTuiAdSdk.getVersionName());
    }
}
