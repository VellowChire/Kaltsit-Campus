package p007cj.mobile.p013jt.core.splash;

import android.view.ViewGroup;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2544c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f3907a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JuTuiSplashAd f3908b;

    public RunnableC2544c(JuTuiSplashAd juTuiSplashAd, ViewGroup viewGroup) {
        this.f3908b = juTuiSplashAd;
        this.f3907a = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3908b.f3894b.m1738a(this.f3907a);
    }
}
