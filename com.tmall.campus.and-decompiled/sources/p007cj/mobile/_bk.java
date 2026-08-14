package p007cj.mobile;

import android.os.Handler;
import android.os.Looper;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _bk extends _bg implements PtgAdNative.RewardVideoAdListener {

    /* JADX INFO: renamed from: _h */
    public PtgRewardVideoAd f379_h;

    /* JADX INFO: renamed from: _i */
    public PtgAdNative.RewardVideoAdListener f380_i;

    /* JADX INFO: renamed from: _j */
    public Integer f381_j;

    /* JADX INFO: renamed from: cj.mobile._bk$_a */
    public class RunnableC1469_a implements Runnable {
        public RunnableC1469_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder sbM779_a = _ib.m779_a("doOnLoad--");
            sbM779_a.append(_bk.this.m457_b());
            Logger.m1206e("TrackingManager:", sbM779_a.toString());
            _bk _bkVar = _bk.this;
            PtgRewardVideoAd ptgRewardVideoAd = _bkVar.f379_h;
            if (ptgRewardVideoAd != null) {
                _bkVar.f380_i.onRewardVideoAdLoad(ptgRewardVideoAd);
            } else {
                _bkVar.f380_i.onError(new AdErrorImpl(10001, "no ad in concurrent", (Object) null));
            }
        }
    }

    public _bk(SortedSet sortedSet, _ci _ciVar, AtomicInteger atomicInteger, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        super(sortedSet, _ciVar, atomicInteger);
        this.f380_i = rewardVideoAdListener;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _a */
    public final void mo455_a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC1469_a());
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _a */
    public final void mo456_a(AdErrorImpl adErrorImpl) {
        StringBuilder sbM779_a = _ib.m779_a("onError--");
        sbM779_a.append(m457_b());
        sbM779_a.append("--onError:");
        sbM779_a.append(adErrorImpl.f2470_a);
        sbM779_a.append("|message:");
        sbM779_a.append(adErrorImpl.f2471_b);
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        this.f380_i.onError(adErrorImpl);
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _f */
    public final boolean mo461_f() {
        return this.f381_j != null;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _g */
    public final boolean mo462_g() {
        return this.f379_h != null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        StringBuilder sbM779_a = _ib.m779_a("onError--");
        sbM779_a.append(m457_b());
        sbM779_a.append("--onError:");
        sbM779_a.append(adError.getErrorCode());
        sbM779_a.append("|message:");
        sbM779_a.append(adError.getMessage());
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        this.f381_j = Integer.valueOf(adError.getErrorCode());
        adError.getMessage();
        this.f361_a.add(this);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.RewardVideoAdListener
    public final void onRewardVideoAdLoad(PtgRewardVideoAd ptgRewardVideoAd) {
        StringBuilder sbM779_a = _ib.m779_a("onRewardVideoAdLoad--");
        sbM779_a.append(m457_b());
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        this.f379_h = ptgRewardVideoAd;
        this.f361_a.add(this);
    }
}
