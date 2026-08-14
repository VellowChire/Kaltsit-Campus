package com.baidu.passbqt.common;

/* JADX INFO: loaded from: classes2.dex */
public class Log {

    /* JADX INFO: renamed from: b */
    public static boolean f22033b = false;

    /* JADX INFO: renamed from: b */
    public static void m18846b(String str, Object... objArr) {
        if (f22033b) {
            android.util.Log.i(str, m18848e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18847d(String str, Object... objArr) {
        if (f22033b) {
            android.util.Log.e(str, m18848e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m18848e(String str, Object[] objArr) {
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
                                stringBuffer.append(android.util.Log.getStackTraceString((Throwable) obj));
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
                android.util.Log.e(str, "converArrayToString t: " + th.toString());
                return "converArrayToString null";
            }
        }
        return "";
    }
}
