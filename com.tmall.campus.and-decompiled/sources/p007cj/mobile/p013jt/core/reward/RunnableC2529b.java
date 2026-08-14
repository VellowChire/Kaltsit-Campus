package p007cj.mobile.p013jt.core.reward;

import android.app.Activity;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2529b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f3871a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JuTuiRewardVideoAd f3872b;

    public RunnableC2529b(JuTuiRewardVideoAd juTuiRewardVideoAd, Activity activity) {
        this.f3872b = juTuiRewardVideoAd;
        this.f3871a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3872b.f3858c.m1730a(this.f3871a);
    }
}
