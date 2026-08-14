package p007cj.mobile.p010ad.codeUtil;

import com.qlick.adx.sdk.api.QlickSdk;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class QXCode {
    public String getVersionCode() {
        return QlickSdk.getConfig().getSdkVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-qx", "version-" + QlickSdk.getConfig().getSdkVersion());
    }
}
