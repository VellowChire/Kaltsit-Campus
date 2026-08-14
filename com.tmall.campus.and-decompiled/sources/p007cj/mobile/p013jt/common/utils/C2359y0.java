package p007cj.mobile.p013jt.common.utils;

import android.content.Context;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2359y0 {
    /* JADX INFO: renamed from: a */
    public static String m1560a(Context context, String str) {
        return context.getSharedPreferences("jutui_sp", 0).getString(str, "");
    }
}
