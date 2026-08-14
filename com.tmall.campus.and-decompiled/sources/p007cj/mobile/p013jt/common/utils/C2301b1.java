package p007cj.mobile.p013jt.common.utils;

import android.app.Activity;
import android.os.PowerManager;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2301b1 {
    /* JADX INFO: renamed from: a */
    public static boolean m1467a(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            PowerManager powerManager = (PowerManager) activity.getSystemService("power");
            if (powerManager == null) {
                if (powerManager != null) {
                    return ((Boolean) powerManager.getClass().getMethod("isScreenOn", new Class[0]).invoke(powerManager, new Object[0])).booleanValue();
                }
                return true;
            }
            boolean zIsInteractive = powerManager.isInteractive();
            C2168a.m1336a("ScreenUtils", "Screen state via PowerManager: " + zIsInteractive);
            return zIsInteractive;
        } catch (Exception e) {
            C2168a.m1339b("ScreenUtils", "Error checking screen state: " + e.getMessage());
            return true;
        }
    }
}
