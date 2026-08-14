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
public final class _n4 extends _n0 implements PtgAdNative.NativeExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public _jq f2057_a;

    /* JADX INFO: renamed from: _b */
    public PtgAdNative.NativeExpressAdListener f2058_b;

    /* JADX INFO: renamed from: _c */
    public WeakReference<Context> f2059_c;

    /* JADX INFO: renamed from: _d */
    public PtgAdNative f2060_d;

    /* JADX INFO: renamed from: _e */
    public PtgNativeExpressAd f2061_e;

    /* JADX INFO: renamed from: _f */
    public AdSlot f2062_f;

    /* JADX INFO: renamed from: _g */
    public AtomicBoolean f2063_g = new AtomicBoolean();

    /* JADX INFO: renamed from: _h */
    public _ci f2064_h;

    public _n4(_jq _jqVar, _ci _ciVar, PtgAdNative ptgAdNative, Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        this.f2057_a = _jqVar;
        this.f2060_d = ptgAdNative;
        this.f2064_h = _ciVar;
        this.f2058_b = nativeExpressAdListener;
        this.f2059_c = new WeakReference<>(context);
        this.f2062_f = adSlot;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo988_a() {
        PtgNativeExpressAd ptgNativeExpressAd;
        PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f2058_b;
        if (nativeExpressAdListener == null || (ptgNativeExpressAd = this.f2061_e) == null) {
            return;
        }
        nativeExpressAdListener.onNativeExpressAdLoad(ptgNativeExpressAd);
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo989_a(AdErrorImpl adErrorImpl) {
        PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f2058_b;
        if (nativeExpressAdListener != null) {
            nativeExpressAdListener.onError(adErrorImpl);
        }
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _b */
    public final boolean mo990_b() {
        AdSlot adSlot;
        Context context = this.f2059_c.get();
        if (context == null || (adSlot = this.f2062_f) == null) {
            Logger.m1202d("err native ad serial request, ");
            onError(new AdErrorImpl(10010, "params miss, request is interrupted", (Object) null));
            return false;
        }
        this.f2060_d.loadNativeExpressAd(context, adSlot, this);
        Logger.m1202d("do native ad serial request, ");
        return true;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _c */
    public final String mo991_c() {
        return this.f2064_h.f529_c;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _d */
    public final long mo992_d() {
        return this.f2064_h.f534_h;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _e */
    public final _ok mo993_e() {
        AdSlot adSlot = this.f2062_f;
        if (adSlot == null) {
            return null;
        }
        return adSlot.mo1137_t();
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _f */
    public final int mo994_f() {
        return this.f2064_h.f531_e;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _g */
    public final boolean mo995_g() {
        return this.f2061_e != null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        if (!this.f2063_g.compareAndSet(false, true)) {
            Logger.m1202d("err native ad serial request, ");
            return;
        }
        _jq _jqVar = this.f2057_a;
        if (_jqVar != null) {
            _jqVar.m825_a(this, adError);
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
    public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
        if (this.f2063_g.compareAndSet(false, true)) {
            this.f2061_e = ptgNativeExpressAd;
            if (ptgNativeExpressAd == null) {
                onError(new AdErrorImpl(10001, "no ad", (Object) null));
            } else {
                this.f2057_a.m828_b(this);
            }
        }
    }
}
