package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes8.dex */
public final class pblm {

    /* JADX INFO: renamed from: vf */
    private static int f78370vf;

    /* JADX INFO: renamed from: vf */
    public static String m86541vf(Context context) {
        if (context != null) {
            try {
                new DisplayMetrics();
                f78370vf = context.getResources().getDisplayMetrics().densityDpi;
            } catch (Throwable unused) {
            }
        }
        return "" + f78370vf;
    }
}
