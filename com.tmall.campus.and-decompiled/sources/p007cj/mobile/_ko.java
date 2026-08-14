package p007cj.mobile;

import android.content.Context;
import android.os.Looper;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _ko implements _b4<C1691_r> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgAdNative.SplashAdListener f1657_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f1658_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ Context f1659_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _kp f1660_d;

    public _ko(_kp _kpVar, PtgAdNative.SplashAdListener splashAdListener, AdSlot adSlot, Context context) {
        this.f1660_d = _kpVar;
        this.f1657_a = splashAdListener;
        this.f1658_b = adSlot;
        this.f1659_c = context;
    }

    @Override // p007cj.mobile._b4
    /* JADX INFO: renamed from: _a */
    public final void mo369_a(C1691_r c1691_r) {
        _kn _knVar = new _kn(this, c1691_r);
        _fv _fvVar = _fv.f1043_a;
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            _knVar.run();
        } else {
            _fv.f1043_a.post(_knVar);
        }
    }

    @Override // p007cj.mobile._b4
    public final void onError(AdError adError) {
        PtgAdNative.SplashAdListener splashAdListener = this.f1657_a;
        if (splashAdListener != null) {
            AdErrorImpl adErrorImpl = new AdErrorImpl(adError.getErrorCode(), adError.getMessage(), (Object) null);
            adErrorImpl.f2472_c = PtgApiProvider.providerName;
            splashAdListener.onError(adErrorImpl);
        }
    }
}
