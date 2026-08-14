package p007cj.mobile.p010ad.codeUtil;

import com.jd.ad.sdk.bl.initsdk.JADYunSdk;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class JDCode {
    public String getVersionCode() {
        return JADYunSdk.getSDKVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-jd", "version-" + JADYunSdk.getSDKVersion());
    }
}
