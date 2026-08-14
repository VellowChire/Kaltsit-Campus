package com.kwad.sdk.api.loader;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.i */
/* JADX INFO: loaded from: classes5.dex */
final class C14419i {
    static String aIf = "autoRevert";

    /* JADX INFO: renamed from: d */
    private static void m66471d(Context context, String str, String str2) {
        C14412b.m66450c(context, str, str2);
    }

    private static String getVersion(Context context, String str) {
        return C14412b.m66447b(context, str, "");
    }

    /* JADX INFO: renamed from: bo */
    public static String m66468bo(Context context) {
        return getVersion(context, "curversion");
    }

    /* JADX INFO: renamed from: s */
    public static void m66472s(Context context, String str) {
        m66471d(context, "curversion", str);
    }

    /* JADX INFO: renamed from: bp */
    public static String m66469bp(Context context) {
        return getVersion(context, "newversion");
    }

    /* JADX INFO: renamed from: t */
    public static void m66473t(Context context, String str) {
        m66471d(context, "newversion", str);
    }

    /* JADX INFO: renamed from: bq */
    public static String m66470bq(Context context) {
        return getVersion(context, "apiversion");
    }

    /* JADX INFO: renamed from: u */
    public static void m66474u(Context context, String str) {
        m66471d(context, "apiversion", str);
    }

    /* JADX INFO: renamed from: N */
    public static boolean m66467N(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return false;
        }
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return true;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        for (int i = 0; i < strArrSplit.length && i < strArrSplit2.length; i++) {
            try {
                int i2 = Integer.parseInt(strArrSplit[i]) - Integer.parseInt(strArrSplit2[i]);
                if (i2 > 0) {
                    return true;
                }
                if (i2 < 0) {
                    return false;
                }
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return strArrSplit.length > strArrSplit2.length;
    }
}
