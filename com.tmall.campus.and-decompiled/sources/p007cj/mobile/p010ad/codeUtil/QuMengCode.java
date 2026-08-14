package p007cj.mobile.p010ad.codeUtil;

import com.qumeng.advlib.api.AiClkAdManager;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class QuMengCode {
    public String getVersionCode() {
        return AiClkAdManager.getSdkVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-qm", "version-" + AiClkAdManager.getSdkVersion());
    }
}
