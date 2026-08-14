package com.byazt.p505ln;

import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.ln.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 193})
public class C8807cp {

    /* JADX INFO: renamed from: a */
    public static Method f39066a;

    /* JADX INFO: renamed from: vf */
    public static Object f39067vf;

    static {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
            Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
            f39066a = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
            f39067vf = method.invoke(null, new Object[0]);
        } catch (Throwable th) {
            C8826qa.m41122a("Reflection", "reflect bootstrap failed:", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40982vf(String... strArr) {
        Method method;
        Object obj = f39067vf;
        if (obj != null && (method = f39066a) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40981vf() {
        return m40982vf("L");
    }
}
