package p007cj.mobile.adsdk.lib;

import android.content.Context;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib._b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1925_b implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f2452_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ PtgSDKConfig f2453_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ PtgAdNative[] f2454_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ PtgAdSdk.Callback f2455_d;

    public RunnableC1925_b(Context context, PtgSDKConfig ptgSDKConfig, PtgAdSdk.Callback callback, PtgAdNative[] ptgAdNativeArr) {
        this.f2452_a = context;
        this.f2453_b = ptgSDKConfig;
        this.f2454_c = ptgAdNativeArr;
        this.f2455_d = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1924_a.m1151_a(this.f2452_a, this.f2453_b, this.f2455_d, this.f2454_c);
    }
}
