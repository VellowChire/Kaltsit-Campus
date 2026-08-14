package p007cj.mobile.p010ad.codeUtil;

import com.baidu.mobads.sdk.api.AdSettings;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class BDCode {
    public String getVersionCode() {
        return AdSettings.getSDKVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-bd", "version-" + AdSettings.getSDKVersion());
    }
}
