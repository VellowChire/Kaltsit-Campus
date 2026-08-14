package com.yxcorp.kuaishou.addfp.android.p1587b;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.android.b.e */
/* JADX INFO: loaded from: classes8.dex */
public class C24570e {

    /* JADX INFO: renamed from: a */
    private static Object f78206a;

    /* JADX INFO: renamed from: b */
    private static Method f78207b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f78208c = 0;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
                f78207b = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                f78206a = method.invoke(null, new Object[0]);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86408a() {
        Method method;
        String[] strArr = {"L"};
        Object obj = f78206a;
        if (obj != null && (method = f78207b) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
