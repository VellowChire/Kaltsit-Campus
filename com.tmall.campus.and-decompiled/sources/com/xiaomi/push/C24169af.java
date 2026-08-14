package com.xiaomi.push;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.xiaomi.push.af */
/* JADX INFO: loaded from: classes8.dex */
public class C24169af {

    /* JADX INFO: renamed from: a */
    public static String f76048a = null;

    /* JADX INFO: renamed from: a */
    public static boolean f76049a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f76050b;

    static {
        try {
            String strM85874a = C24422s.m85874a("log.tag.debug.xmsf", "false");
            if (!TextUtils.isEmpty(strM85874a)) {
                f76049a = Boolean.parseBoolean(strM85874a);
            }
        } catch (Throwable unused) {
        }
        f76050b = false;
        f76048a = "10.237.14.141";
    }
}
