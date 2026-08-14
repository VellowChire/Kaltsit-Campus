package p007cj.mobile;

import android.content.Context;
import android.os.BatteryManager;

/* JADX INFO: loaded from: classes.dex */
public final class _at {
    /* JADX INFO: renamed from: _a */
    public static int m420_a(Context context) {
        try {
            return ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: _b */
    public static boolean m421_b(Context context) {
        try {
            return ((BatteryManager) context.getSystemService("batterymanager")).isCharging();
        } catch (Exception unused) {
            return false;
        }
    }
}
