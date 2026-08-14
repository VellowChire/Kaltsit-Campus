package com.unionpay.utils;

import android.util.Log;

/* JADX INFO: renamed from: com.unionpay.utils.j */
/* JADX INFO: loaded from: classes8.dex */
public final class C23900j {

    /* JADX INFO: renamed from: a */
    private static int f75489a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    private static int m83303a(int i, String str, String str2) {
        if (str != null && str2 != null) {
            if (i == 2) {
                return Log.v(str, str2);
            }
            if (i == 3) {
                return Log.d(str, str2);
            }
            if (i == 4) {
                return Log.i(str, str2);
            }
            if (i == 5) {
                return Log.w(str, str2);
            }
            if (i == 6) {
                return Log.e(str, str2);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m83304a(String str, String str2) {
        if (f75489a > 3) {
            return 0;
        }
        m83303a(3, str, str2);
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m83305b(String str, String str2) {
        if (f75489a > 4) {
            return 0;
        }
        m83303a(4, str, str2);
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m83306c(String str, String str2) {
        if (f75489a <= 6) {
            return m83303a(6, str, str2);
        }
        return 0;
    }
}
