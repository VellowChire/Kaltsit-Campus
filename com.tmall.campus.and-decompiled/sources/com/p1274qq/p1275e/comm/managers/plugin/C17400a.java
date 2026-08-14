package com.p1274qq.p1275e.comm.managers.plugin;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17400a {

    /* JADX INFO: renamed from: a */
    public static Method f64832a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f64833b = false;

    /* JADX INFO: renamed from: a */
    public static void m76242a(Throwable th) throws Throwable {
        if (f64833b) {
            return;
        }
        if (f64832a == null) {
            Method declaredMethod = Class.forName("com.tencent.bugly.crashreport.CrashReport").getDeclaredMethod("postCatchedException", Throwable.class);
            f64832a = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        f64832a.invoke(null, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m76243a(Throwable th, String str) {
        try {
            m76242a(new Exception("插件错误：" + str, th));
        } catch (Throwable unused) {
            f64833b = true;
        }
    }
}
