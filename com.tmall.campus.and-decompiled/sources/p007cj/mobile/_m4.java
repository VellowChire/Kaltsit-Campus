package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public class _m4 implements PtgAdNative.RewardVideoAdListener {

    /* JADX INFO: renamed from: _a */
    public final PtgAdNative.RewardVideoAdListener f1863_a;

    /* JADX INFO: renamed from: cj.mobile._m4$_a */
    public class RunnableC1648_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdError f1864_a;

        public RunnableC1648_a(AdError adError) {
            this.f1864_a = adError;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _m4.this.f1863_a.onError(this.f1864_a);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._m4$_b */
    public class RunnableC1649_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgRewardVideoAd f1866_a;

        public RunnableC1649_b(PtgRewardVideoAd ptgRewardVideoAd) {
            this.f1866_a = ptgRewardVideoAd;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _m4.this.f1863_a.onRewardVideoAdLoad(this.f1866_a);
        }
    }

    public _m4(PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        this.f1863_a = rewardVideoAdListener;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public void onError(AdError adError) {
        if (this.f1863_a != null) {
            C1976_d.m1231_c(new RunnableC1648_a(adError));
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.RewardVideoAdListener
    public final void onRewardVideoAdLoad(PtgRewardVideoAd ptgRewardVideoAd) {
        if (this.f1863_a != null) {
            C1976_d.m1231_c(new RunnableC1649_b(ptgRewardVideoAd));
        }
    }
}
