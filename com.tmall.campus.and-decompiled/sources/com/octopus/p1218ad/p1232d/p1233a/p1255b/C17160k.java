package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.app.Application;
import android.content.Context;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.C17170g;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.k */
/* JADX INFO: compiled from: OAIDFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17160k {

    /* JADX INFO: renamed from: a */
    private static InterfaceC17167d f63050a;

    /* JADX INFO: renamed from: a */
    public static InterfaceC17167d m74397a(Context context) {
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        InterfaceC17167d interfaceC17167d = f63050a;
        if (interfaceC17167d != null) {
            return interfaceC17167d;
        }
        InterfaceC17167d interfaceC17167dM74398b = m74398b(context);
        f63050a = interfaceC17167dM74398b;
        if (interfaceC17167dM74398b != null && interfaceC17167dM74398b.mo74393a()) {
            C17169f.m74406a("Manufacturer interface has been found: " + f63050a.getClass().getName());
            return f63050a;
        }
        InterfaceC17167d interfaceC17167dM74399c = m74399c(context);
        f63050a = interfaceC17167dM74399c;
        return interfaceC17167dM74399c;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC17167d m74398b(Context context) {
        if (C17170g.m74420k() || C17170g.m74423n()) {
            return new C17156g(context);
        }
        if (C17170g.m74419j()) {
            return new C17157h(context);
        }
        if (C17170g.m74421l()) {
            return new C17159j(context);
        }
        if (C17170g.m74414e() || C17170g.m74415f() || C17170g.m74416g()) {
            return new C17165p(context);
        }
        if (C17170g.m74418i()) {
            return new C17163n(context);
        }
        if (C17170g.m74413d()) {
            return new C17164o(context);
        }
        if (C17170g.m74422m()) {
            return new C17150a(context);
        }
        if (C17170g.m74409a() || C17170g.m74411b()) {
            return new C17155f(context);
        }
        if (C17170g.m74412c() || C17170g.m74417h()) {
            return new C17162m(context);
        }
        if (C17170g.m74410a(context)) {
            return new C17151b(context);
        }
        if (C17170g.m74425p()) {
            return new C17152c(context);
        }
        if (C17170g.m74424o()) {
            return new C17154e(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC17167d m74399c(Context context) {
        C17158i c17158i = new C17158i(context);
        if (c17158i.mo74393a()) {
            C17169f.m74406a("Mobile Security Alliance has been found: " + C17158i.class.getName());
            return c17158i;
        }
        C17153d c17153d = new C17153d();
        C17169f.m74406a("OAID/GAID was not supported: " + C17153d.class.getName());
        return c17153d;
    }
}
