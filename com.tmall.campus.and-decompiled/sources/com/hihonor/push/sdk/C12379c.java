package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12379c {
    /* JADX INFO: renamed from: a */
    public static void m56046a(String str) {
        String strSubstring;
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                strSubstring = "";
                break;
            } else {
                if (!stackTrace[i].getClass().equals(C12379c.class)) {
                    String className = stackTrace[i].getClassName();
                    strSubstring = className.substring(className.lastIndexOf(46) + 1);
                    break;
                }
                i++;
            }
        }
        m56047a("HonorPush_" + strSubstring, str, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m56047a(String str, String str2, Throwable th) {
        if (str2.length() > 4000) {
            int i = 0;
            while (i < str2.length()) {
                int i2 = i + 4000;
                if (str2.length() > i2) {
                    str2.substring(i, i2);
                } else {
                    str2.substring(i);
                }
                i = i2;
            }
        }
    }
}
