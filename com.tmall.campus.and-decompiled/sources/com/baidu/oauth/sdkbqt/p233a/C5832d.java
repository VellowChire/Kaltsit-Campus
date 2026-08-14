package com.baidu.oauth.sdkbqt.p233a;

import android.util.Log;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5832d {

    /* JADX INFO: renamed from: b */
    public static boolean f21926b = false;

    /* JADX INFO: renamed from: a */
    public static void m18729a(String str, Object... objArr) {
        if (f21926b) {
            Log.d("oauth_" + str, m18733e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18731b(String str, Object... objArr) {
        if (f21926b) {
            Log.i("oauth_" + str, m18733e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18730a(Throwable th) {
        m18728a("oauth_", th);
    }

    /* JADX INFO: renamed from: a */
    public static void m18728a(String str, Throwable th) {
        m18732d(str, th);
    }

    /* JADX INFO: renamed from: d */
    public static void m18732d(String str, Object... objArr) {
        if (f21926b) {
            Log.e("oauth_" + str, m18733e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m18733e(String str, Object[] objArr) {
        if (objArr != null) {
            try {
                if (objArr.length == 0) {
                    return "";
                }
                StringBuffer stringBuffer = new StringBuffer();
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    Object obj = objArr[i];
                    if (obj != null) {
                        if (i != 0) {
                            stringBuffer.append("|");
                        }
                        try {
                            if (obj instanceof Throwable) {
                                stringBuffer.append(Log.getStackTraceString((Throwable) obj));
                            } else {
                                stringBuffer.append(obj.toString());
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                str = stringBuffer.toString();
                return str;
            } catch (Throwable th) {
                Log.e(str, "converArrayToString t: " + th.toString());
                return "converArrayToString null";
            }
        }
        return "";
    }
}
