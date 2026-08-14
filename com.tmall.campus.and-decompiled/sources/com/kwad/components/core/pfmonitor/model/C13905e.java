package com.kwad.components.core.pfmonitor.model;

import android.content.Context;
import android.os.Environment;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.model.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13905e {
    private String aix;
    private String aiy;
    private String aiz;

    private C13905e(String str, String str2, String str3) {
        this.aix = str;
        this.aiy = str2;
        this.aiz = str3;
    }

    /* JADX INFO: renamed from: j */
    public static C13905e m64489j(Context context, String str) {
        if (str.startsWith("/appInner/")) {
            return new C13905e("/appInner/", str, m64488aK(context) + str.substring(9));
        }
        if (str.startsWith("/appInnerFiles/")) {
            try {
                return new C13905e("/appInnerFiles/", str, context.getFilesDir().getAbsolutePath() + str.substring(14));
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
                return null;
            }
        }
        if (str.startsWith("/appInnerCache/")) {
            try {
                return new C13905e("/appInnerCache/", str, context.getCacheDir().getAbsolutePath() + str.substring(14));
            } catch (Exception e2) {
                C14994c.printStackTraceOnly(e2);
                return null;
            }
        }
        if (str.startsWith("/appExternal/")) {
            String strSubstring = str.substring(12);
            String strM64485aH = m64485aH(context);
            if (strM64485aH == null) {
                return null;
            }
            return new C13905e("/appExternal/", str, strM64485aH + strSubstring);
        }
        if (str.startsWith("/appExternalFiles/")) {
            String strSubstring2 = str.substring(17);
            return new C13905e("/appExternalFiles/", str, m64486aI(context) + strSubstring2);
        }
        if (str.startsWith("/appExternalCache/")) {
            String strSubstring3 = str.substring(17);
            return new C13905e("/appExternalCache/", str, m64487aJ(context) + strSubstring3);
        }
        if (!str.startsWith("/sdcard/")) {
            return null;
        }
        return new C13905e("/sdcard/", str, Environment.getExternalStorageDirectory().getAbsolutePath() + str.substring(7));
    }

    /* JADX INFO: renamed from: aH */
    private static String m64485aH(Context context) {
        try {
            return context.getExternalFilesDir(null).getParent();
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: aI */
    private static String m64486aI(Context context) {
        try {
            return context.getExternalFilesDir(null).getAbsolutePath();
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: aJ */
    private static String m64487aJ(Context context) {
        try {
            return context.getExternalFilesDir(null).getAbsolutePath();
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: aK */
    private static String m64488aK(Context context) {
        return context.getDataDir().getAbsolutePath();
    }

    /* JADX INFO: renamed from: vv */
    public final String m64490vv() {
        return this.aiz;
    }

    /* JADX INFO: renamed from: vw */
    public final String m64491vw() {
        return this.aiy;
    }
}
