package p007cj.mobile.adsdk.lib.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.security.NetworkSecurityPolicy;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import p007cj.mobile.adsdk.lib.PtgAdSdk;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils._b */
/* JADX INFO: loaded from: classes.dex */
public final class C1974_b {

    /* JADX INFO: renamed from: _a */
    public static volatile Integer f2669_a;

    /* JADX INFO: renamed from: _a */
    public static void m1227_a() {
        Context context = PtgAdSdk.getContext();
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo.targetSdkVersion < 28) {
                f2669_a = 1;
            } else if ((applicationInfo.flags & AMapEngineUtils.HALF_MAX_P20_WIDTH) != 0) {
                f2669_a = 1;
            } else {
                f2669_a = Integer.valueOf(NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() ? 1 : 0);
            }
        } catch (Exception e) {
            Logger.m1207e("HttpChecker", "Error checking manifest config", e);
            f2669_a = -1;
        }
    }

    /* JADX INFO: renamed from: _b */
    public static boolean m1228_b() {
        Boolean supportHttp = PtgAdSdk.getConfig().getSupportHttp();
        if (supportHttp != null) {
            return supportHttp.booleanValue();
        }
        if (f2669_a == null) {
            m1227_a();
        }
        return f2669_a.intValue() == 1;
    }
}
