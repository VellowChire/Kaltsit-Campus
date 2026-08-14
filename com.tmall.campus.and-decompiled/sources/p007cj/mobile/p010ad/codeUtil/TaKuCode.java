package p007cj.mobile.p010ad.codeUtil;

import com.anythink.core.api.ATSDK;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class TaKuCode {
    public String getVersionCode() {
        return ATSDK.getSDKVersionName();
    }

    public void printVersionCode() {
        LogUtils.logI("code-tk", "version-" + getVersionCode());
    }
}
