package com.anythink.core.common.p202v;

import android.util.Log;

/* JADX INFO: renamed from: com.anythink.core.common.v.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5199m {

    /* JADX INFO: renamed from: a */
    public static boolean f17763a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f17764b = false;

    /* JADX INFO: renamed from: c */
    private static boolean f17765c = false;

    /* JADX INFO: renamed from: d */
    private static boolean f17766d = false;

    /* JADX INFO: renamed from: e */
    private static boolean f17767e = false;

    /* JADX INFO: renamed from: f */
    private static boolean f17768f = false;

    /* JADX INFO: renamed from: g */
    private static boolean f17769g = false;

    /* JADX INFO: renamed from: h */
    private static boolean f17770h = false;

    private C5199m() {
    }

    /* JADX INFO: renamed from: a */
    private static void m14581a(String str, String str2) {
        if (f17765c) {
            Log.v(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14582a(String str, String str2, Throwable th) {
        if (f17765c) {
            Log.v(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m14585b(String str, String str2) {
        if (f17766d) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m14586b(String str, String str2, Throwable th) {
        if (f17766d) {
            Log.d(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m14588c(String str, String str2) {
        if (f17767e) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m14589c(String str, String str2, Throwable th) {
        if (f17767e) {
            Log.i(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m14591d(String str, String str2) {
        if (f17768f) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m14592d(String str, String str2, Throwable th) {
        if (f17768f) {
            Log.w(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14584a(String str, Throwable th) {
        if (f17768f) {
            Log.w(str, th);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m14594e(String str, String str2) {
        if (f17769g) {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m14595e(String str, String str2, Throwable th) {
        if (f17769g) {
            Log.e(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m14596f(String str, String str2) {
        if (f17767e) {
            int length = 2001 - str.length();
            while (str2.length() > length) {
                Log.d(str, str2.substring(0, length));
                str2 = str2.substring(length);
            }
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14583a(String str, String str2, Object... objArr) {
        if (f17766d) {
            try {
                Log.d(str, String.format(str2, objArr) + " threadId=" + Thread.currentThread().getId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m14587b(String str, String str2, Object... objArr) {
        if (f17766d) {
            try {
                Log.i(str, String.format(str2, objArr) + " threadId=" + Thread.currentThread().getId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m14590c(String str, String str2, Object... objArr) {
        if (f17766d) {
            try {
                Log.w(str, String.format(str2, objArr) + " threadId=" + Thread.currentThread().getId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m14593d(String str, String str2, Object... objArr) {
        if (f17769g) {
            try {
                Log.e(str, String.format(str2, objArr) + " threadId=" + Thread.currentThread().getId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
