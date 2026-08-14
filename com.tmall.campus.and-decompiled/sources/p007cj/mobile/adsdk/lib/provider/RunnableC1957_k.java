package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import p007cj.mobile._bl;
import p007cj.mobile._ci;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._k */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1957_k implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ci f2625_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Context f2626_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdSlot f2627_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _bl f2628_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ C1949_c f2629_e;

    public RunnableC1957_k(C1949_c c1949_c, _ci _ciVar, Context context, AdSlot adSlot, _bl _blVar) {
        this.f2629_e = c1949_c;
        this.f2625_a = _ciVar;
        this.f2626_b = context;
        this.f2627_c = adSlot;
        this.f2628_d = _blVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2629_e.m1195_a(this.f2625_a).loadSplashAd(this.f2626_b, this.f2627_c, this.f2628_d);
    }
}
