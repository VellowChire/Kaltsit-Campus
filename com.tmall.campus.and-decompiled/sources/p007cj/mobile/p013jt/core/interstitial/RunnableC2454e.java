package p007cj.mobile.p013jt.core.interstitial;

import android.app.Activity;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.e */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2454e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f3627a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JuTuiInterstitialAd f3628b;

    public RunnableC2454e(JuTuiInterstitialAd juTuiInterstitialAd, Activity activity) {
        this.f3628b = juTuiInterstitialAd;
        this.f3627a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3628b.f3603c.m1665a(this.f3627a);
    }
}
