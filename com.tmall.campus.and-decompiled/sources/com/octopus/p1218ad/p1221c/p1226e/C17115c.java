package com.octopus.p1218ad.p1221c.p1226e;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.octopus.ad.c.e.c */
/* JADX INFO: compiled from: OpenIdHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17115c {

    /* JADX INFO: renamed from: a */
    private static Method f62873a;

    /* JADX INFO: renamed from: a */
    public static final boolean m74178a() {
        Context context = null;
        try {
            if (f62873a == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                f62873a = method;
                method.setAccessible(true);
            }
            context = (Context) f62873a.invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
        if (context == null) {
            return false;
        }
        return C17116d.m74179a().m74187a(context, false);
    }

    /* JADX INFO: renamed from: a */
    public static String m74177a(Context context) {
        C17116d c17116dM74179a = C17116d.m74179a();
        return c17116dM74179a.m74186a(context.getApplicationContext(), c17116dM74179a.f62877b);
    }
}
