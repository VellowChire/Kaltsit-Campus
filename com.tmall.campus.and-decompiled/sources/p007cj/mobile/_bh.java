package p007cj.mobile;

import android.os.Handler;
import android.os.Looper;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _bh extends _bg implements PtgAdNative.NativeExpressAdListener {

    /* JADX INFO: renamed from: _h */
    public PtgNativeExpressAd f368_h;

    /* JADX INFO: renamed from: _i */
    public PtgAdNative.NativeExpressAdListener f369_i;

    /* JADX INFO: renamed from: _j */
    public Integer f370_j;

    /* JADX INFO: renamed from: cj.mobile._bh$_a */
    public class RunnableC1467_a implements Runnable {
        public RunnableC1467_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder sbM779_a = _ib.m779_a("doOnLoad--");
            sbM779_a.append(_bh.this.m457_b());
            Logger.m1206e("TrackingManager:", sbM779_a.toString());
            _bh _bhVar = _bh.this;
            PtgNativeExpressAd ptgNativeExpressAd = _bhVar.f368_h;
            if (ptgNativeExpressAd != null) {
                _bhVar.f369_i.onNativeExpressAdLoad(ptgNativeExpressAd);
            } else {
                _c4.m488_a(10001, "no ad in concurrent", null, _bhVar.f369_i);
            }
        }
    }

    public _bh(SortedSet sortedSet, _ci _ciVar, AtomicInteger atomicInteger, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        super(sortedSet, _ciVar, atomicInteger);
        this.f369_i = nativeExpressAdListener;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _a */
    public final void mo455_a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC1467_a());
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
        this.f369_i.onError(adErrorImpl);
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _f */
    public final boolean mo461_f() {
        return this.f370_j != null;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _g */
    public final boolean mo462_g() {
        return this.f368_h != null;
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
        this.f370_j = Integer.valueOf(adError.getErrorCode());
        adError.getMessage();
        this.f361_a.add(this);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
    public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
        StringBuilder sbM779_a = _ib.m779_a("DrawFeed onNativeExpressAdLoad--");
        sbM779_a.append(m457_b());
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        this.f368_h = ptgNativeExpressAd;
        this.f361_a.add(this);
    }
}
