package p007cj.mobile.p010ad.codeUtil;

import com.sigmob.windad.WindAds;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class SigMobCode {
    public String getVersionCode() {
        return WindAds.getVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-sig", "version-" + WindAds.getVersion());
    }
}
