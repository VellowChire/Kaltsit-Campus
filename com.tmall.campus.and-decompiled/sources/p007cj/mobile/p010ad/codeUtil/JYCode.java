package p007cj.mobile.p010ad.codeUtil;

import cn.jy.ad.sdk.AdSdk;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class JYCode {
    public String getVersionCode() {
        return AdSdk.getAdManager().getSdkVersion() + "";
    }

    public void printVersionCode() {
        LogUtils.logI("code-qy", "version-" + getVersionCode());
    }
}
