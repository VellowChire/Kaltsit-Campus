package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import p007cj.mobile._bj;
import p007cj.mobile._ci;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._e */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1951_e implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ci f2604_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Context f2605_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdSlot f2606_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _bj f2607_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ C1949_c f2608_e;

    public RunnableC1951_e(C1949_c c1949_c, _ci _ciVar, Context context, AdSlot adSlot, _bj _bjVar) {
        this.f2608_e = c1949_c;
        this.f2604_a = _ciVar;
        this.f2605_b = context;
        this.f2606_c = adSlot;
        this.f2607_d = _bjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2608_e.m1195_a(this.f2604_a).loadBannerExpressAd(this.f2605_b, this.f2606_c, this.f2607_d);
    }
}
