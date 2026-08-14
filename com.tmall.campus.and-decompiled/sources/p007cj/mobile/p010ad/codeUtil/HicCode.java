package p007cj.mobile.p010ad.codeUtil;

import com.hxad.sdk.ling.ic.bh.BHAdSdk;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class HicCode {
    public String getVersionCode() {
        return BHAdSdk.getSdkVersion();
    }

    public void printVersionCode() {
        LogUtils.logI("code-hic", "version-" + BHAdSdk.getSdkVersion());
    }
}
