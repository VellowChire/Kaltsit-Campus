package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import p007cj.mobile._bk;
import p007cj.mobile._ci;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._o */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1961_o implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ci f2637_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Context f2638_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdSlot f2639_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _bk f2640_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ C1949_c f2641_e;

    public RunnableC1961_o(C1949_c c1949_c, _ci _ciVar, Context context, AdSlot adSlot, _bk _bkVar) {
        this.f2641_e = c1949_c;
        this.f2637_a = _ciVar;
        this.f2638_b = context;
        this.f2639_c = adSlot;
        this.f2640_d = _bkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2641_e.m1195_a(this.f2637_a).loadRewardVideoAd(this.f2638_b, this.f2639_c, this.f2640_d);
    }
}
