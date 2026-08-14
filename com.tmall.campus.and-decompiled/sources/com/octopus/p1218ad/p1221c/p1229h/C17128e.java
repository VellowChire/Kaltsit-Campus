package com.octopus.p1218ad.p1221c.p1229h;

import android.content.Context;
import com.octopus.p1218ad.p1221c.p1229h.C17124a;

/* JADX INFO: renamed from: com.octopus.ad.c.h.e */
/* JADX INFO: compiled from: OpenIDSDK.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17128e {
    /* JADX INFO: renamed from: a */
    public static void m74205a(Context context) {
        C17125b.f62904b = C17124a.a.f62902a.m74199a(context.getApplicationContext());
        C17125b.f62903a = true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m74206a() {
        if (C17125b.f62903a) {
            return C17125b.f62904b;
        }
        throw new RuntimeException();
    }

    /* JADX INFO: renamed from: b */
    public static String m74207b(Context context) {
        if (C17125b.f62903a) {
            return C17124a.a.f62902a.m74200b(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
