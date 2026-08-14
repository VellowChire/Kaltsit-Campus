package p007cj.mobile;

import android.content.Context;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _ip implements _b4<C1691_r> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgAdNative.NativeExpressAdListener f1421_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f1422_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ Context f1423_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _iq f1424_d;

    public _ip(_iq _iqVar, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, AdSlot adSlot, Context context) {
        this.f1424_d = _iqVar;
        this.f1421_a = nativeExpressAdListener;
        this.f1422_b = adSlot;
        this.f1423_c = context;
    }

    @Override // p007cj.mobile._b4
    /* JADX INFO: renamed from: _a */
    public final void mo369_a(C1691_r c1691_r) {
        C1976_d.m1231_c(new _io(this, c1691_r));
    }

    @Override // p007cj.mobile._b4
    public final void onError(AdError adError) {
        PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f1421_a;
        AdErrorImpl adErrorImpl = new AdErrorImpl(adError.getErrorCode(), adError.getMessage(), (Object) null);
        adErrorImpl.f2472_c = PtgApiProvider.providerName;
        nativeExpressAdListener.onError(adErrorImpl);
    }
}
