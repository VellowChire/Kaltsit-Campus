package p007cj.mobile.p013jt.core.nativead;

import p007cj.mobile.p013jt.common.track.event.C2288b;
import p007cj.mobile.p013jt.common.utils.ViewTreeObserverOnGlobalLayoutListenerC2331l1;
import p007cj.mobile.p013jt.core.utils.InterfaceC2639g;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2510c implements InterfaceC2639g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2517i f3809a;

    public C2510c(C2517i c2517i) {
        this.f3809a = c2517i;
    }

    @Override // p007cj.mobile.p013jt.core.utils.InterfaceC2639g
    /* JADX INFO: renamed from: a */
    public final void mo1639a(float f, float f2, float f3) {
        ViewTreeObserverOnGlobalLayoutListenerC2331l1 viewTreeObserverOnGlobalLayoutListenerC2331l1;
        C2517i c2517i = this.f3809a;
        if (!c2517i.f3843v) {
            C2288b c2288b = c2517i.f3839r;
            if (c2288b != null) {
                c2288b.m1459b();
                C2288b c2288b2 = c2517i.f3839r;
                c2288b2.f3216o = 1;
                c2288b2.f3218q = f;
                c2288b2.f3219r = f2;
                c2288b2.f3220s = f3;
            }
            c2517i.m1721a();
        }
        if (!this.f3809a.f3840s || (viewTreeObserverOnGlobalLayoutListenerC2331l1 = this.f3809a.f3821B) == null) {
            return;
        }
        viewTreeObserverOnGlobalLayoutListenerC2331l1.m1532b();
    }
}
