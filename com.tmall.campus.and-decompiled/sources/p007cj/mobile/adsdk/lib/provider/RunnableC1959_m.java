package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import p007cj.mobile._bj;
import p007cj.mobile._ci;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._m */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1959_m implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ci f2631_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Context f2632_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdSlot f2633_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _bj f2634_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ C1949_c f2635_e;

    public RunnableC1959_m(C1949_c c1949_c, _ci _ciVar, Context context, AdSlot adSlot, _bj _bjVar) {
        this.f2635_e = c1949_c;
        this.f2631_a = _ciVar;
        this.f2632_b = context;
        this.f2633_c = adSlot;
        this.f2634_d = _bjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2635_e.m1195_a(this.f2631_a).loadNativeExpressAd(this.f2632_b, this.f2633_c, this.f2634_d);
    }
}
