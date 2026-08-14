package p007cj.mobile.p010ad.codeUtil;

import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class TencentCode {
    public String getVersionCode() {
        return SDKStatus.getIntegrationSDKVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-gdt", "version-" + SDKStatus.getIntegrationSDKVersion());
    }
}
