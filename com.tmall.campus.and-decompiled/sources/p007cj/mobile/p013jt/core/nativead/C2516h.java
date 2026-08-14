package p007cj.mobile.p013jt.core.nativead;

import android.view.View;
import java.lang.ref.SoftReference;
import p007cj.mobile.p013jt.common.utils.AbstractRunnableC2298a1;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.utils.C2640h;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2516h extends AbstractRunnableC2298a1 {

    /* JADX INFO: renamed from: a */
    public final SoftReference f3817a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2517i f3818b;

    public C2516h(C2517i c2517i, SoftReference<View> softReference) {
        this.f3818b = c2517i;
        this.f3817a = softReference;
    }

    @Override // p007cj.mobile.p013jt.common.utils.AbstractRunnableC2298a1
    /* JADX INFO: renamed from: a */
    public final void mo1463a() {
        synchronized (this.f3818b) {
            if (!this.f3818b.f3841t && !this.f3818b.f3842u && !this.f3818b.f3843v) {
                this.f3818b.f3843v = true;
                C2343q0.m1543a(this.f3818b.f3837p.f3684a, 10);
                this.f3818b.f3839r.m1458a((View) this.f3817a.get(), this.f3818b.f3837p);
                this.f3818b.m1721a();
                C2640h c2640h = this.f3818b.f3846y;
                if (c2640h != null) {
                    c2640h.m1810a();
                }
            }
        }
    }
}
