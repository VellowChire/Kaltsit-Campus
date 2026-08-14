package p007cj.mobile;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _n2 extends _n0 implements PtgAdNative.NativeExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public _jq f2041_a;

    /* JADX INFO: renamed from: _b */
    public PtgAdNative.NativeExpressAdListener f2042_b;

    /* JADX INFO: renamed from: _c */
    public WeakReference<Context> f2043_c;

    /* JADX INFO: renamed from: _d */
    public PtgAdNative f2044_d;

    /* JADX INFO: renamed from: _e */
    public PtgNativeExpressAd f2045_e;

    /* JADX INFO: renamed from: _f */
    public AdSlot f2046_f;

    /* JADX INFO: renamed from: _g */
    public AtomicBoolean f2047_g = new AtomicBoolean();

    /* JADX INFO: renamed from: _h */
    public _ci f2048_h;

    public _n2(_jq _jqVar, _ci _ciVar, PtgAdNative ptgAdNative, Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        this.f2041_a = _jqVar;
        this.f2044_d = ptgAdNative;
        this.f2048_h = _ciVar;
        this.f2042_b = nativeExpressAdListener;
        this.f2043_c = new WeakReference<>(context);
        this.f2046_f = adSlot;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo988_a() {
        PtgNativeExpressAd ptgNativeExpressAd;
        PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f2042_b;
        if (nativeExpressAdListener == null || (ptgNativeExpressAd = this.f2045_e) == null) {
            return;
        }
        nativeExpressAdListener.onNativeExpressAdLoad(ptgNativeExpressAd);
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo989_a(AdErrorImpl adErrorImpl) {
        PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f2042_b;
        if (nativeExpressAdListener != null) {
            nativeExpressAdListener.onError(adErrorImpl);
        }
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _b */
    public final boolean mo990_b() {
        AdSlot adSlot;
        Context context = this.f2043_c.get();
        if (context == null || (adSlot = this.f2046_f) == null) {
            Logger.m1202d("err drawFeed ad serial request, ");
            onError(new AdErrorImpl(10010, "params miss, request is interrupted", (Object) null));
            return false;
        }
        this.f2044_d.loadDrawExpressAd(context, adSlot, this);
        Logger.m1202d("do drawFeed ad serial request, ");
        return true;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _c */
    public final String mo991_c() {
        return this.f2048_h.f529_c;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _d */
    public final long mo992_d() {
        return this.f2048_h.f534_h;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _e */
    public final _ok mo993_e() {
        AdSlot adSlot = this.f2046_f;
        if (adSlot == null) {
            return null;
        }
        return adSlot.mo1137_t();
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _f */
    public final int mo994_f() {
        return this.f2048_h.f531_e;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _g */
    public final boolean mo995_g() {
        return this.f2045_e != null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        if (!this.f2047_g.compareAndSet(false, true)) {
            Logger.m1202d("err interaction ad serial request, ");
            return;
        }
        _jq _jqVar = this.f2041_a;
        if (_jqVar != null) {
            _jqVar.m825_a(this, adError);
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
    public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
        if (this.f2047_g.compareAndSet(false, true)) {
            this.f2045_e = ptgNativeExpressAd;
            if (ptgNativeExpressAd == null) {
                onError(new AdErrorImpl(10001, "no ad", (Object) null));
            } else {
                this.f2041_a.m828_b(this);
            }
        }
    }
}
