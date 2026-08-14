package p007cj.mobile.p010ad.codeUtil;

import com.windmill.sdk.WindMillAd;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class TBCode {
    public String getVersionCode() {
        return WindMillAd.getVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-tb", "version-" + getVersionCode());
    }
}
