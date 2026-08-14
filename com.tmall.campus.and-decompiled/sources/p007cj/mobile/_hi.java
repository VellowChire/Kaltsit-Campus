package p007cj.mobile;

import android.content.Context;
import androidx.core.app.NotificationManagerCompat;

/* JADX INFO: loaded from: classes.dex */
public final class _hi {
    /* JADX INFO: renamed from: _a */
    public static boolean m740_a(Context context) {
        if (context != null) {
            try {
                return NotificationManagerCompat.from(context).areNotificationsEnabled();
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
