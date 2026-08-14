package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import p007cj.mobile._bi;
import p007cj.mobile._ci;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._g */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1953_g implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ci f2610_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Context f2611_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdSlot f2612_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _bi f2613_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ C1949_c f2614_e;

    public RunnableC1953_g(C1949_c c1949_c, _ci _ciVar, Context context, AdSlot adSlot, _bi _biVar) {
        this.f2614_e = c1949_c;
        this.f2610_a = _ciVar;
        this.f2611_b = context;
        this.f2612_c = adSlot;
        this.f2613_d = _biVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2614_e.m1195_a(this.f2610_a).loadInteractionExpressAd(this.f2611_b, this.f2612_c, this.f2613_d);
    }
}
