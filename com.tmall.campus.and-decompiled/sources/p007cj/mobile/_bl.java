package p007cj.mobile;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _bl extends _bg implements PtgAdNative.SplashAdListener {

    /* JADX INFO: renamed from: _h */
    public ViewGroup f383_h;

    /* JADX INFO: renamed from: _i */
    public ViewGroup f384_i;

    /* JADX INFO: renamed from: _j */
    public PtgAdNative.SplashAdListener f385_j;

    /* JADX INFO: renamed from: _k */
    public volatile Integer f386_k;

    /* JADX INFO: renamed from: _l */
    public volatile boolean f387_l;

    /* JADX INFO: renamed from: _m */
    public volatile PtgSplashAd f388_m;

    /* JADX INFO: renamed from: cj.mobile._bl$_a */
    public class RunnableC1470_a implements Runnable {
        public RunnableC1470_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder sbM779_a = _ib.m779_a("doOnLoad--");
            sbM779_a.append(_bl.this.m457_b());
            Logger.m1206e("TrackingManager:", sbM779_a.toString());
            try {
                if (_bl.this.f388_m == null) {
                    PtgAdNative.SplashAdListener splashAdListener = _bl.this.f385_j;
                    if (splashAdListener != null) {
                        splashAdListener.onError(new AdErrorImpl(10001, "no ad in concurrent", (Object) null));
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup = _bl.this.f383_h;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                    _bl _blVar = _bl.this;
                    _blVar.f383_h.addView(_blVar.f384_i);
                }
                _bl.this.f388_m.getInteractionType();
                _bl.this.f388_m.load();
                _bl _blVar2 = _bl.this;
                PtgAdNative.SplashAdListener splashAdListener2 = _blVar2.f385_j;
                if (splashAdListener2 != null) {
                    splashAdListener2.onSplashAdLoad(_blVar2.f388_m);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public _bl(SortedSet sortedSet, _ci _ciVar, ViewGroup viewGroup, ViewGroup viewGroup2, AtomicInteger atomicInteger, PtgAdNative.SplashAdListener splashAdListener) {
        super(sortedSet, _ciVar, atomicInteger);
        this.f383_h = viewGroup;
        this.f384_i = viewGroup2;
        this.f385_j = splashAdListener;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _a */
    public final void mo455_a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC1470_a());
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
        PtgAdNative.SplashAdListener splashAdListener = this.f385_j;
        if (splashAdListener != null) {
            splashAdListener.onError(adErrorImpl);
        }
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _f */
    public final boolean mo461_f() {
        return this.f386_k != null || this.f387_l;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _g */
    public final boolean mo462_g() {
        return this.f388_m != null;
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
        this.f386_k = Integer.valueOf(adError.getErrorCode());
        adError.getMessage();
        this.f361_a.add(this);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
    public final void onSplashAdLoad(PtgSplashAd ptgSplashAd) {
        StringBuilder sbM779_a = _ib.m779_a("onSplashAdLoad--");
        sbM779_a.append(m457_b());
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        this.f388_m = ptgSplashAd;
        this.f361_a.add(this);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
    public final void onTimeout() {
        StringBuilder sbM779_a = _ib.m779_a("onTimeout--");
        sbM779_a.append(m457_b());
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        this.f387_l = true;
        this.f361_a.add(this);
    }
}
