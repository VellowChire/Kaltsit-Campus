package p007cj.mobile;

import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _bj extends _bg implements PtgAdNative.NativeExpressAdListener {

    /* JADX INFO: renamed from: _h */
    public PtgAdNative.NativeExpressAdListener f376_h;

    /* JADX INFO: renamed from: _i */
    public volatile Integer f377_i;

    /* JADX INFO: renamed from: _j */
    public volatile PtgNativeExpressAd f378_j;

    public _bj(SortedSet sortedSet, _ci _ciVar, AtomicInteger atomicInteger, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        super(sortedSet, _ciVar, atomicInteger);
        this.f376_h = nativeExpressAdListener;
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
        this.f376_h.onError(adErrorImpl);
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _f */
    public final boolean mo461_f() {
        return this.f377_i != null;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _g */
    public final boolean mo462_g() {
        return this.f378_j != null;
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
        this.f377_i = Integer.valueOf(adError.getErrorCode());
        adError.getMessage();
        this.f361_a.add(this);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
    public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
        StringBuilder sbM779_a = _ib.m779_a("onNativeExpressAdLoad--");
        sbM779_a.append(m457_b());
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        this.f378_j = ptgNativeExpressAd;
        this.f361_a.add(this);
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _a */
    public final void mo455_a() {
        StringBuilder sbM779_a = _ib.m779_a("doOnLoad--");
        sbM779_a.append(m457_b());
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        if (this.f378_j != null) {
            this.f376_h.onNativeExpressAdLoad(this.f378_j);
        } else {
            _c4.m488_a(10001, "no ad in concurrent", null, this.f376_h);
        }
    }
}
