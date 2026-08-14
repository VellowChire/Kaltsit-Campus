package p007cj.mobile.p013jt.common.utils;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2425a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2296a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2425a f3222a;

    public C2296a(InterfaceC2425a interfaceC2425a) {
        this.f3222a = interfaceC2425a;
    }

    /* JADX INFO: renamed from: a */
    public final void m1462a() {
        try {
            C2168a.m1335a("onNavigationFinished");
            this.f3222a.mo1636a();
        } catch (Exception e) {
            C2168a.m1338b("onNavigationFinished callback error: " + e.getMessage());
        }
    }
}
