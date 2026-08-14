package p007cj.mobile;

import android.os.Looper;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _kd implements _b4<C1691_r> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ AdSlot f1614_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ PtgAdNative.RewardVideoAdListener f1615_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _ke f1616_c;

    /* JADX INFO: renamed from: cj.mobile._kd$_a */
    public class RunnableC1622_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdError f1617_a;

        public RunnableC1622_a(AdError adError) {
            this.f1617_a = adError;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAdNative.RewardVideoAdListener rewardVideoAdListener = _kd.this.f1616_c.f1619_a;
            if (rewardVideoAdListener != null) {
                AdErrorImpl adErrorImpl = new AdErrorImpl(this.f1617_a.getErrorCode(), this.f1617_a.getMessage(), (Object) null);
                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                rewardVideoAdListener.onError(adErrorImpl);
            }
        }
    }

    public _kd(_ke _keVar, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        this.f1616_c = _keVar;
        this.f1614_a = adSlot;
        this.f1615_b = rewardVideoAdListener;
    }

    @Override // p007cj.mobile._b4
    /* JADX INFO: renamed from: _a */
    public final void mo369_a(C1691_r c1691_r) {
        C1976_d.m1231_c(new _kc(this, c1691_r));
    }

    @Override // p007cj.mobile._b4
    public final void onError(AdError adError) {
        RunnableC1622_a runnableC1622_a = new RunnableC1622_a(adError);
        _fv _fvVar = _fv.f1043_a;
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            runnableC1622_a.run();
        } else {
            _fv.f1043_a.post(runnableC1622_a);
        }
    }
}
