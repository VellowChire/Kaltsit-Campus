package p007cj.mobile;

import android.os.Handler;
import android.os.Looper;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _bi extends _bg implements PtgAdNative.InteractionExpressAdListener {

    /* JADX INFO: renamed from: _h */
    public PtgInteractionAd f372_h;

    /* JADX INFO: renamed from: _i */
    public PtgAdNative.InteractionExpressAdListener f373_i;

    /* JADX INFO: renamed from: _j */
    public Integer f374_j;

    /* JADX INFO: renamed from: cj.mobile._bi$_a */
    public class RunnableC1468_a implements Runnable {
        public RunnableC1468_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Logger.m1206e("TrackingManager:", "doOnLoad--" + _bi.this.m457_b());
                _bi _biVar = _bi.this;
                PtgInteractionAd ptgInteractionAd = _biVar.f372_h;
                if (ptgInteractionAd != null) {
                    _biVar.f373_i.onInteractionAdLoad(ptgInteractionAd);
                } else {
                    _biVar.f373_i.onError(new AdErrorImpl(10001, "no ad in concurrent", (Object) null));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public _bi(SortedSet sortedSet, _ci _ciVar, AtomicInteger atomicInteger, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        super(sortedSet, _ciVar, atomicInteger);
        this.f373_i = interactionExpressAdListener;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _a */
    public final void mo455_a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC1468_a());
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
        this.f373_i.onError(adErrorImpl);
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _f */
    public final boolean mo461_f() {
        return this.f374_j != null;
    }

    @Override // p007cj.mobile._bg
    /* JADX INFO: renamed from: _g */
    public final boolean mo462_g() {
        return this.f372_h != null;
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
        this.f374_j = Integer.valueOf(adError.getErrorCode());
        adError.getMessage();
        this.f361_a.add(this);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.InteractionExpressAdListener
    public final void onInteractionAdLoad(PtgInteractionAd ptgInteractionAd) {
        StringBuilder sbM779_a = _ib.m779_a("onInteractionAdLoad--");
        sbM779_a.append(m457_b());
        Logger.m1206e("TrackingManager:", sbM779_a.toString());
        this.f372_h = ptgInteractionAd;
        this.f361_a.add(this);
    }
}
