package com.alipay.sdk.p048m.p066i0;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.alipay.sdk.m.i0.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3707b {

    /* JADX INFO: renamed from: a */
    public static final String f5035a = "OpenIdHelper";

    /* JADX INFO: renamed from: b */
    public static Method f5036b;

    /* JADX INFO: renamed from: a */
    public static String m2550a(Context context) {
        C3711f c3711fM2562a = C3711f.m2562a();
        return c3711fM2562a.m2570a(context.getApplicationContext(), c3711fM2562a.f5046c);
    }

    /* JADX INFO: renamed from: a */
    public static void m2551a(boolean z) {
        C3711f.m2562a();
        C3711f.m2565a(z);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m2552a() {
        Context context = null;
        try {
            if (f5036b == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                f5036b = method;
                method.setAccessible(true);
            }
            context = (Context) f5036b.invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e(f5035a, "ActivityThread:currentApplication --> " + e.toString());
        }
        if (context == null) {
            return false;
        }
        return C3711f.m2562a().m2571a(context, false);
    }

    /* JADX INFO: renamed from: b */
    public static String m2553b(Context context) {
        C3711f c3711fM2562a = C3711f.m2562a();
        return c3711fM2562a.m2570a(context.getApplicationContext(), c3711fM2562a.f5045b);
    }

    /* JADX INFO: renamed from: c */
    public static String m2554c(Context context) {
        C3711f c3711fM2562a = C3711f.m2562a();
        return c3711fM2562a.m2570a(context.getApplicationContext(), c3711fM2562a.f5044a);
    }

    /* JADX INFO: renamed from: d */
    public static String m2555d(Context context) {
        C3711f c3711fM2562a = C3711f.m2562a();
        return c3711fM2562a.m2570a(context.getApplicationContext(), c3711fM2562a.f5047d);
    }
}
