package com.beizi.fusion;

import android.app.Application;
import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.yj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6794yj {

    /* JADX INFO: renamed from: a */
    private static InterfaceC6001ae f27821a;

    /* JADX INFO: renamed from: a */
    public static InterfaceC6001ae m26171a(Context context) {
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        InterfaceC6001ae interfaceC6001ae = f27821a;
        if (interfaceC6001ae != null) {
            return interfaceC6001ae;
        }
        InterfaceC6001ae interfaceC6001aeM26172b = m26172b(context);
        f27821a = interfaceC6001aeM26172b;
        if (interfaceC6001aeM26172b == null || !interfaceC6001aeM26172b.mo19516a()) {
            InterfaceC6001ae interfaceC6001aeM26173c = m26173c(context);
            f27821a = interfaceC6001aeM26173c;
            return interfaceC6001aeM26173c;
        }
        AbstractC6092bk.m20226a("Manufacturer interface has been found: " + f27821a.getClass().getName());
        return f27821a;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC6001ae m26172b(Context context) {
        if (AbstractC6148dk.m20755g() || AbstractC6148dk.m20758j()) {
            return new C6172eh(context);
        }
        if (AbstractC6148dk.m20756h()) {
            return new C6005ai(context);
        }
        if (AbstractC6148dk.m20759k()) {
            return new C6581sj(context);
        }
        if (AbstractC6148dk.m20764p() || AbstractC6148dk.m20757i() || AbstractC6148dk.m20750b()) {
            return new C6560rq(context);
        }
        if (AbstractC6148dk.m20762n()) {
            return new C6797ym(context);
        }
        if (AbstractC6148dk.m20763o()) {
            return new C6293iq(context);
        }
        if (AbstractC6148dk.m20748a()) {
            return new C6075b3(context);
        }
        if (AbstractC6148dk.m20754f() || AbstractC6148dk.m20752d()) {
            return new C6516q9(context);
        }
        if (AbstractC6148dk.m20761m() || AbstractC6148dk.m20760l()) {
            return new C6739wk(context);
        }
        if (AbstractC6148dk.m20749a(context)) {
            return new C6190f6(context);
        }
        if (AbstractC6148dk.m20751c()) {
            return new C6246h6(context);
        }
        if (AbstractC6148dk.m20753e()) {
            return new C6331k8(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC6001ae m26173c(Context context) {
        C6258hi c6258hi = new C6258hi(context);
        if (c6258hi.mo19516a()) {
            AbstractC6092bk.m20226a("Mobile Security Alliance has been found: " + C6258hi.class.getName());
            return c6258hi;
        }
        C6485p6 c6485p6 = new C6485p6();
        AbstractC6092bk.m20226a("OAID was not supported: " + C6485p6.class.getName());
        return c6485p6;
    }
}
