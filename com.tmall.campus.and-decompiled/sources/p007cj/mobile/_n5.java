package p007cj.mobile;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _n5 extends _n0 implements PtgAdNative.RewardVideoAdListener {

    /* JADX INFO: renamed from: _a */
    public _jq f2065_a;

    /* JADX INFO: renamed from: _b */
    public PtgAdNative.RewardVideoAdListener f2066_b;

    /* JADX INFO: renamed from: _c */
    public WeakReference<Context> f2067_c;

    /* JADX INFO: renamed from: _d */
    public PtgAdNative f2068_d;

    /* JADX INFO: renamed from: _e */
    public PtgRewardVideoAd f2069_e;

    /* JADX INFO: renamed from: _f */
    public AdSlot f2070_f;

    /* JADX INFO: renamed from: _g */
    public AtomicBoolean f2071_g = new AtomicBoolean();

    /* JADX INFO: renamed from: _h */
    public _ci f2072_h;

    public _n5(_jq _jqVar, _ci _ciVar, PtgAdNative ptgAdNative, Context context, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        this.f2065_a = _jqVar;
        this.f2068_d = ptgAdNative;
        this.f2072_h = _ciVar;
        this.f2066_b = rewardVideoAdListener;
        this.f2067_c = new WeakReference<>(context);
        this.f2070_f = adSlot;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo988_a() {
        PtgRewardVideoAd ptgRewardVideoAd;
        PtgAdNative.RewardVideoAdListener rewardVideoAdListener = this.f2066_b;
        if (rewardVideoAdListener == null || (ptgRewardVideoAd = this.f2069_e) == null) {
            return;
        }
        rewardVideoAdListener.onRewardVideoAdLoad(ptgRewardVideoAd);
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo989_a(AdErrorImpl adErrorImpl) {
        PtgAdNative.RewardVideoAdListener rewardVideoAdListener = this.f2066_b;
        if (rewardVideoAdListener != null) {
            rewardVideoAdListener.onError(adErrorImpl);
        }
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _b */
    public final boolean mo990_b() {
        AdSlot adSlot;
        Context context = this.f2067_c.get();
        if (context == null || (adSlot = this.f2070_f) == null) {
            Logger.m1202d("err reward ad serial request, ");
            onError(new AdErrorImpl(10010, "params miss, request is interrupted", (Object) null));
            return false;
        }
        this.f2068_d.loadRewardVideoAd(context, adSlot, this);
        Logger.m1202d("do reward ad serial request, ");
        return true;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _c */
    public final String mo991_c() {
        return this.f2072_h.f529_c;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _d */
    public final long mo992_d() {
        return this.f2072_h.f534_h;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _e */
    public final _ok mo993_e() {
        AdSlot adSlot = this.f2070_f;
        if (adSlot == null) {
            return null;
        }
        return adSlot.mo1137_t();
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _f */
    public final int mo994_f() {
        return this.f2072_h.f531_e;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _g */
    public final boolean mo995_g() {
        return this.f2069_e != null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        if (!this.f2071_g.compareAndSet(false, true)) {
            Logger.m1202d("err reward ad serial request, ");
            return;
        }
        _jq _jqVar = this.f2065_a;
        if (_jqVar != null) {
            _jqVar.m825_a(this, adError);
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.RewardVideoAdListener
    public final void onRewardVideoAdLoad(PtgRewardVideoAd ptgRewardVideoAd) {
        if (this.f2071_g.compareAndSet(false, true)) {
            this.f2069_e = ptgRewardVideoAd;
            if (ptgRewardVideoAd == null) {
                onError(new AdErrorImpl(10001, "no ad", (Object) null));
            } else {
                this.f2065_a.m828_b(this);
            }
        }
    }
}
