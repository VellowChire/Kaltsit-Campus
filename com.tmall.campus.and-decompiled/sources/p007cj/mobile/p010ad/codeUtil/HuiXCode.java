package p007cj.mobile.p010ad.codeUtil;

import com.hxad.sdk.HXSDK;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class HuiXCode {
    public String getVersionCode() {
        return HXSDK.getSDKVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-hx", "version-" + HXSDK.getSDKVersion());
    }
}
