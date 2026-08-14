package com.alipay.sdk.p048m.p064h0;

import android.content.Context;
import com.alipay.sdk.p048m.p049a.InterfaceC3641a;

/* JADX INFO: renamed from: com.alipay.sdk.m.h0.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3704a {
    /* JADX INFO: renamed from: a */
    public static String m2539a(Context context) {
        if (InterfaceC3641a.b.f4906a) {
            return InterfaceC3641a.c.b.f4914a.m2397a(context.getApplicationContext(), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* JADX INFO: renamed from: b */
    public static String m2541b(Context context) {
        if (InterfaceC3641a.b.f4906a) {
            return InterfaceC3641a.c.b.f4914a.m2397a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* JADX INFO: renamed from: c */
    public static String m2542c(Context context) {
        if (InterfaceC3641a.b.f4906a) {
            return InterfaceC3641a.c.b.f4914a.m2397a(context.getApplicationContext(), "GUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* JADX INFO: renamed from: d */
    public static String m2543d(Context context) {
        if (InterfaceC3641a.b.f4906a) {
            return InterfaceC3641a.c.b.f4914a.m2397a(context.getApplicationContext(), "DUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* JADX INFO: renamed from: e */
    public static void m2544e(Context context) {
        InterfaceC3641a.b.f4907b = InterfaceC3641a.c.b.f4914a.m2398a(context.getApplicationContext());
        InterfaceC3641a.b.f4906a = true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2540a() {
        if (InterfaceC3641a.b.f4906a) {
            return InterfaceC3641a.b.f4907b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
