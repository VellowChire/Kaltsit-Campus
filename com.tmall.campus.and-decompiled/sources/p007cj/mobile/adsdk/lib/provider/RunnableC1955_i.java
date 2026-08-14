package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import p007cj.mobile._bh;
import p007cj.mobile._ci;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._i */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1955_i implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ci f2616_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Context f2617_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdSlot f2618_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _bh f2619_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ C1949_c f2620_e;

    public RunnableC1955_i(C1949_c c1949_c, _ci _ciVar, Context context, AdSlot adSlot, _bh _bhVar) {
        this.f2620_e = c1949_c;
        this.f2616_a = _ciVar;
        this.f2617_b = context;
        this.f2618_c = adSlot;
        this.f2619_d = _bhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2620_e.m1195_a(this.f2616_a).loadDrawExpressAd(this.f2617_b, this.f2618_c, this.f2619_d);
    }
}
