package p007cj.mobile.p013jt.common.track.event;

import p007cj.mobile.p013jt.common.cryptor.C2145a;
import p007cj.mobile.p013jt.common.track.C2282a;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.event.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2287a extends C2282a {

    /* JADX INFO: renamed from: g */
    public final int f3206g;

    /* JADX INFO: renamed from: h */
    public final int f3207h;

    public C2287a(int i, int i2, String str, String str2) {
        super(str2);
        this.f3186a = str;
        this.f3206g = i;
        this.f3207h = i2;
    }

    @Override // p007cj.mobile.p013jt.common.track.C2282a
    /* JADX INFO: renamed from: a */
    public final void mo1454a() {
        super.mo1454a();
        if ("bid_fail".equals(this.f3186a)) {
            this.f3187b.put("__LOSS_CODE__", String.valueOf(this.f3207h));
        }
        this.f3187b.put("_PRICE_", C2145a.m1312b(String.valueOf(this.f3206g)));
    }
}
