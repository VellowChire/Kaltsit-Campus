package com.alipay.sdk.p048m.p068j0;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.alipay.sdk.m.j0.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3717b {

    /* JADX INFO: renamed from: a */
    public static final String f5075a = "IdentifierManager";

    /* JADX INFO: renamed from: b */
    public static Object f5076b;

    /* JADX INFO: renamed from: c */
    public static Class<?> f5077c;

    /* JADX INFO: renamed from: d */
    public static Method f5078d;

    /* JADX INFO: renamed from: e */
    public static Method f5079e;

    /* JADX INFO: renamed from: f */
    public static Method f5080f;

    /* JADX INFO: renamed from: g */
    public static Method f5081g;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f5077c = cls;
            f5076b = cls.newInstance();
            f5078d = f5077c.getMethod("getUDID", Context.class);
            f5079e = f5077c.getMethod("getOAID", Context.class);
            f5080f = f5077c.getMethod("getVAID", Context.class);
            f5081g = f5077c.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            Log.e(f5075a, "reflect exception!", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2594a() {
        return (f5077c == null || f5076b == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static String m2595b(Context context) {
        return m2593a(context, f5079e);
    }

    /* JADX INFO: renamed from: c */
    public static String m2596c(Context context) {
        return m2593a(context, f5078d);
    }

    /* JADX INFO: renamed from: d */
    public static String m2597d(Context context) {
        return m2593a(context, f5080f);
    }

    /* JADX INFO: renamed from: a */
    public static String m2592a(Context context) {
        return m2593a(context, f5081g);
    }

    /* JADX INFO: renamed from: a */
    public static String m2593a(Context context, Method method) {
        Object obj = f5076b;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e) {
            Log.e(f5075a, "invoke exception!", e);
            return null;
        }
    }
}
