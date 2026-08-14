package p007cj.mobile.p015wm.common.utils;

import android.content.Context;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class ContextContainer {
    public static Context context;

    public static Context getApplicationContext() {
        return context;
    }

    public static void init(Context context2) {
        if (context2 != null) {
            context = context2.getApplicationContext();
        } else {
            DebugLog.common_e(dexc.dexa("DpoufyuDpoubjofs!joju!gbjm-!dpoufyu!jt!ovmm"));
        }
    }
}
