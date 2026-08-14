package p007cj.mobile;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _n3 extends _n0 implements PtgAdNative.InteractionExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public _jq f2049_a;

    /* JADX INFO: renamed from: _b */
    public PtgAdNative.InteractionExpressAdListener f2050_b;

    /* JADX INFO: renamed from: _c */
    public WeakReference<Context> f2051_c;

    /* JADX INFO: renamed from: _d */
    public PtgAdNative f2052_d;

    /* JADX INFO: renamed from: _e */
    public PtgInteractionAd f2053_e;

    /* JADX INFO: renamed from: _f */
    public AdSlot f2054_f;

    /* JADX INFO: renamed from: _g */
    public AtomicBoolean f2055_g = new AtomicBoolean();

    /* JADX INFO: renamed from: _h */
    public _ci f2056_h;

    public _n3(_jq _jqVar, _ci _ciVar, PtgAdNative ptgAdNative, Context context, AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        this.f2049_a = _jqVar;
        this.f2052_d = ptgAdNative;
        this.f2056_h = _ciVar;
        this.f2050_b = interactionExpressAdListener;
        this.f2051_c = new WeakReference<>(context);
        this.f2054_f = adSlot;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo988_a() {
        PtgInteractionAd ptgInteractionAd;
        PtgAdNative.InteractionExpressAdListener interactionExpressAdListener = this.f2050_b;
        if (interactionExpressAdListener == null || (ptgInteractionAd = this.f2053_e) == null) {
            return;
        }
        interactionExpressAdListener.onInteractionAdLoad(ptgInteractionAd);
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo989_a(AdErrorImpl adErrorImpl) {
        PtgAdNative.InteractionExpressAdListener interactionExpressAdListener = this.f2050_b;
        if (interactionExpressAdListener != null) {
            interactionExpressAdListener.onError(adErrorImpl);
        }
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _b */
    public final boolean mo990_b() {
        AdSlot adSlot;
        Context context = this.f2051_c.get();
        if (context == null || (adSlot = this.f2054_f) == null) {
            Logger.m1202d("err interaction ad serial request, ");
            onError(new AdErrorImpl(10010, "params miss, request is interrupted", (Object) null));
            return false;
        }
        this.f2052_d.loadInteractionExpressAd(context, adSlot, this);
        Logger.m1202d("do interaction ad serial request, ");
        return true;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _c */
    public final String mo991_c() {
        return this.f2056_h.f529_c;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _d */
    public final long mo992_d() {
        return this.f2056_h.f534_h;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _e */
    public final _ok mo993_e() {
        AdSlot adSlot = this.f2054_f;
        if (adSlot == null) {
            return null;
        }
        return adSlot.mo1137_t();
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _f */
    public final int mo994_f() {
        return this.f2056_h.f531_e;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _g */
    public final boolean mo995_g() {
        return this.f2053_e != null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        if (!this.f2055_g.compareAndSet(false, true)) {
            Logger.m1202d("err interaction ad serial request, ");
            return;
        }
        _jq _jqVar = this.f2049_a;
        if (_jqVar != null) {
            _jqVar.m825_a(this, adError);
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.InteractionExpressAdListener
    public final void onInteractionAdLoad(PtgInteractionAd ptgInteractionAd) {
        if (this.f2055_g.compareAndSet(false, true)) {
            this.f2053_e = ptgInteractionAd;
            if (ptgInteractionAd == null) {
                onError(new AdErrorImpl(10001, "no ad", (Object) null));
            } else {
                this.f2049_a.m828_b(this);
            }
        }
    }
}
