package com.beizi.fusion;

import android.app.Application;
import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.xj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6766xj {

    /* JADX INFO: renamed from: a */
    private static InterfaceC6816zd f27594a;

    /* JADX INFO: renamed from: a */
    public static InterfaceC6816zd m25728a(Context context) {
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        InterfaceC6816zd interfaceC6816zd = f27594a;
        if (interfaceC6816zd != null) {
            return interfaceC6816zd;
        }
        InterfaceC6816zd interfaceC6816zdM25729b = m25729b(context);
        f27594a = interfaceC6816zdM25729b;
        if (interfaceC6816zdM25729b == null || !interfaceC6816zdM25729b.mo19443a()) {
            InterfaceC6816zd interfaceC6816zdM25730c = m25730c(context);
            f27594a = interfaceC6816zdM25730c;
            return interfaceC6816zdM25730c;
        }
        AbstractC6007ak.m19535a("Manufacturer interface has been found: " + f27594a.getClass().getName());
        return f27594a;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC6816zd m25729b(Context context) {
        if (AbstractC6120ck.m20466g() || AbstractC6120ck.m20469j()) {
            return new C6145dh(context);
        }
        if (AbstractC6120ck.m20467h()) {
            return new C6820zh(context);
        }
        if (AbstractC6120ck.m20470k()) {
            return new C6553rj(context);
        }
        if (AbstractC6120ck.m20475p() || AbstractC6120ck.m20468i() || AbstractC6120ck.m20461b()) {
            return new C6533qq(context);
        }
        if (AbstractC6120ck.m20473n()) {
            return new C6769xm(context);
        }
        if (AbstractC6120ck.m20474o()) {
            return new C6266hq(context);
        }
        if (AbstractC6120ck.m20459a()) {
            return new C5990a3(context);
        }
        if (AbstractC6120ck.m20465f() || AbstractC6120ck.m20463d()) {
            return new C6488p9(context);
        }
        if (AbstractC6120ck.m20472m() || AbstractC6120ck.m20471l()) {
            return new C6666vk(context);
        }
        if (AbstractC6120ck.m20460a(context)) {
            return new C6161e6(context);
        }
        if (AbstractC6120ck.m20462c()) {
            return new C6218g6(context);
        }
        if (AbstractC6120ck.m20464e()) {
            return new C6303j8(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC6816zd m25730c(Context context) {
        C6230gi c6230gi = new C6230gi(context);
        if (c6230gi.mo19443a()) {
            AbstractC6007ak.m19535a("Mobile Security Alliance has been found: " + C6230gi.class.getName());
            return c6230gi;
        }
        C6515q8 c6515q8 = new C6515q8(context);
        if (c6515q8.mo19443a()) {
            AbstractC6007ak.m19535a("Google Play Service has been found: " + C6515q8.class.getName());
            return c6515q8;
        }
        C6457o6 c6457o6 = new C6457o6();
        AbstractC6007ak.m19535a("OAID was not supported: " + C6457o6.class.getName());
        return c6457o6;
    }
}
