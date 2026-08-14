package com.octopus.p1218ad.p1221c.p1227f;

import android.content.Context;
import com.alipay.sdk.p048m.p068j0.C3717b;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.octopus.ad.c.f.a */
/* JADX INFO: compiled from: IdentifierManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17121a {

    /* JADX INFO: renamed from: a */
    private static Object f62890a;

    /* JADX INFO: renamed from: b */
    private static Class<?> f62891b;

    /* JADX INFO: renamed from: c */
    private static Method f62892c;

    /* JADX INFO: renamed from: d */
    private static Method f62893d;

    /* JADX INFO: renamed from: e */
    private static Method f62894e;

    /* JADX INFO: renamed from: f */
    private static Method f62895f;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f62891b = cls;
            f62890a = cls.newInstance();
            f62892c = f62891b.getMethod("getUDID", Context.class);
            f62893d = f62891b.getMethod("getOAID", Context.class);
            f62894e = f62891b.getMethod("getVAID", Context.class);
            f62895f = f62891b.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            C17177f.m74450a(C3717b.f5075a, "reflect exception!", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m74197a() {
        return (f62891b == null || f62890a == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static String m74195a(Context context) {
        return m74196a(context, f62893d);
    }

    /* JADX INFO: renamed from: a */
    private static String m74196a(Context context, Method method) {
        Object obj = f62890a;
        if (obj != null && method != null) {
            try {
                Object objInvoke = method.invoke(obj, context);
                if (objInvoke != null) {
                    return (String) objInvoke;
                }
                return null;
            } catch (Exception e) {
                C17177f.m74450a(C3717b.f5075a, "invoke exception!", e);
            }
        }
        return null;
    }
}
