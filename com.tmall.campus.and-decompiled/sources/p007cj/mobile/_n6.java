package p007cj.mobile;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;

/* JADX INFO: loaded from: classes.dex */
public final class _n6 extends _n0 implements PtgAdNative.SplashAdListener {

    /* JADX INFO: renamed from: _a */
    public _jq f2073_a;

    /* JADX INFO: renamed from: _b */
    public PtgAdNative.SplashAdListener f2074_b;

    /* JADX INFO: renamed from: _c */
    public WeakReference<Context> f2075_c;

    /* JADX INFO: renamed from: _d */
    public ViewGroup f2076_d;

    /* JADX INFO: renamed from: _e */
    public ViewGroup f2077_e;

    /* JADX INFO: renamed from: _f */
    public PtgAdNative f2078_f;

    /* JADX INFO: renamed from: _g */
    public PtgSplashAd f2079_g;

    /* JADX INFO: renamed from: _h */
    public AdSlot f2080_h;

    /* JADX INFO: renamed from: _i */
    public AtomicBoolean f2081_i = new AtomicBoolean();

    /* JADX INFO: renamed from: _j */
    public _ci f2082_j;

    /* JADX INFO: renamed from: cj.mobile._n6$_a */
    public class RunnableC1670_a implements Runnable {
        public RunnableC1670_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgSplashAd ptgSplashAd;
            try {
                _n6.this.f2076_d.removeAllViews();
                _n6 _n6Var = _n6.this;
                _n6Var.f2076_d.addView(_n6Var.f2077_e);
                _n6.this.f2079_g.getInteractionType();
                _n6.this.f2079_g.load();
                _n6 _n6Var2 = _n6.this;
                PtgAdNative.SplashAdListener splashAdListener = _n6Var2.f2074_b;
                if (splashAdListener == null || (ptgSplashAd = _n6Var2.f2079_g) == null) {
                    return;
                }
                splashAdListener.onSplashAdLoad(ptgSplashAd);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public _n6(_jq _jqVar, _ci _ciVar, PtgAdNative ptgAdNative, Context context, AdSlot adSlot, ViewGroup viewGroup, ViewGroup viewGroup2, PtgAdNative.SplashAdListener splashAdListener) {
        this.f2073_a = _jqVar;
        this.f2076_d = viewGroup;
        this.f2077_e = viewGroup2;
        this.f2078_f = ptgAdNative;
        this.f2074_b = splashAdListener;
        this.f2075_c = new WeakReference<>(context);
        this.f2080_h = adSlot;
        this.f2082_j = _ciVar;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo988_a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC1670_a());
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _a */
    public final void mo989_a(AdErrorImpl adErrorImpl) {
        PtgAdNative.SplashAdListener splashAdListener = this.f2074_b;
        if (splashAdListener != null) {
            splashAdListener.onError(adErrorImpl);
        }
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _b */
    public final boolean mo990_b() {
        AdSlot adSlot;
        Context context = this.f2075_c.get();
        if (context == null || (adSlot = this.f2080_h) == null) {
            onError(new AdErrorImpl(10010, "params miss, request is interrupted", (Object) null));
            return false;
        }
        this.f2078_f.loadSplashAd(context, adSlot, this);
        return true;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _c */
    public final String mo991_c() {
        return this.f2082_j.f529_c;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _d */
    public final long mo992_d() {
        return this.f2082_j.f534_h;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _e */
    public final _ok mo993_e() {
        AdSlot adSlot = this.f2080_h;
        if (adSlot == null) {
            return null;
        }
        return adSlot.mo1137_t();
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _f */
    public final int mo994_f() {
        return this.f2082_j.f531_e;
    }

    @Override // p007cj.mobile._n0
    /* JADX INFO: renamed from: _g */
    public final boolean mo995_g() {
        return this.f2079_g != null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        _jq _jqVar;
        if (!this.f2081_i.compareAndSet(false, true) || (_jqVar = this.f2073_a) == null) {
            return;
        }
        _jqVar.m825_a(this, adError);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
    public final void onSplashAdLoad(PtgSplashAd ptgSplashAd) {
        if (this.f2081_i.compareAndSet(false, true)) {
            this.f2079_g = ptgSplashAd;
            if (ptgSplashAd == null) {
                onError(new AdErrorImpl(10001, "no ad", (Object) null));
            } else {
                this.f2073_a.m828_b(this);
            }
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
    public final void onTimeout() {
        PtgAdNative.SplashAdListener splashAdListener = this.f2074_b;
        if (splashAdListener != null) {
            splashAdListener.onTimeout();
        }
    }
}
