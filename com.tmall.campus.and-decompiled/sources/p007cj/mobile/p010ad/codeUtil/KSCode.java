package p007cj.mobile.p010ad.codeUtil;

import com.kwad.sdk.api.KsAdSDK;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class KSCode {
    public String getVersionCode() {
        return KsAdSDK.getSDKVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-ks", "version-" + KsAdSDK.getSDKVersion());
    }
}
