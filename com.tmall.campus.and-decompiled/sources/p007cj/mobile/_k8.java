package p007cj.mobile;

import android.content.Context;
import android.os.Looper;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _k8 implements _b4<C1691_r> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgAdNative.NativeExpressAdListener f1591_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f1592_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ Context f1593_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _k9 f1594_d;

    public _k8(_k9 _k9Var, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, AdSlot adSlot, Context context) {
        this.f1594_d = _k9Var;
        this.f1591_a = nativeExpressAdListener;
        this.f1592_b = adSlot;
        this.f1593_c = context;
    }

    @Override // p007cj.mobile._b4
    /* JADX INFO: renamed from: _a */
    public final void mo369_a(C1691_r c1691_r) {
        _k7 _k7Var = new _k7(this, c1691_r);
        _fu _fuVar = _fu.f1042_a;
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            _k7Var.run();
        } else {
            _fu.f1042_a.post(_k7Var);
        }
    }

    @Override // p007cj.mobile._b4
    public final void onError(AdError adError) {
        PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f1591_a;
        if (nativeExpressAdListener != null) {
            AdErrorImpl adErrorImpl = new AdErrorImpl(adError.getErrorCode(), adError.getMessage(), (Object) null);
            adErrorImpl.f2472_c = PtgApiProvider.providerName;
            nativeExpressAdListener.onError(adErrorImpl);
        }
    }
}
