package p007cj.mobile.p013jt.common.track.event;

import p007cj.mobile.p013jt.common.cryptor.C2145a;
import p007cj.mobile.p013jt.common.track.C2282a;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.event.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2292f extends C2282a {

    /* JADX INFO: renamed from: g */
    public final int f3221g;

    public C2292f(String str, int i) {
        super(str);
        this.f3221g = i;
    }

    @Override // p007cj.mobile.p013jt.common.track.C2282a
    /* JADX INFO: renamed from: a */
    public final void mo1454a() {
        super.mo1454a();
        this.f3187b.put("_PRICE_", C2145a.m1312b(String.valueOf(this.f3221g)));
    }
}
