package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ng extends _ak {

    /* JADX INFO: renamed from: cj.mobile._ng$_a */
    public class C1673_a implements PtgAdNative.SplashAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdSlot f2104_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _cf f2105_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ PtgAdNative.SplashAdListener f2106_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ _em f2107_d;

        public C1673_a(_cf _cfVar, AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener, _em _emVar) {
            this.f2104_a = adSlot;
            this.f2105_b = _cfVar;
            this.f2106_c = splashAdListener;
            this.f2107_d = _emVar;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            int iM402_b = _ak.m402_b(this.f2105_b, this.f2104_a);
            if (iM402_b <= 0) {
                Logger.m1203d("LAYER_REQUEST", "---> req err,return result...");
                this.f2106_c.onError(adError);
                return;
            }
            Logger.m1203d("LAYER_REQUEST", "---> req err,req next layer...");
            _cf _cfVar = this.f2105_b;
            AdSlot adSlot = this.f2104_a;
            adSlot.mo1121_d(iM402_b);
            _ng.m1003_a(_cfVar, adSlot, this.f2106_c, this.f2107_d);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
        public final void onSplashAdLoad(PtgSplashAd ptgSplashAd) {
            this.f2106_c.onSplashAdLoad(ptgSplashAd);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
        public final void onTimeout() {
            int iM402_b = _ak.m402_b(this.f2105_b, this.f2104_a);
            if (iM402_b <= 0) {
                Logger.m1203d("LAYER_REQUEST", "---> req err,return result...");
                this.f2106_c.onTimeout();
                return;
            }
            Logger.m1203d("LAYER_REQUEST", "---> req err,req next layer...");
            _cf _cfVar = this.f2105_b;
            AdSlot adSlot = this.f2104_a;
            adSlot.mo1121_d(iM402_b);
            _ng.m1003_a(_cfVar, adSlot, this.f2106_c, this.f2107_d);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1003_a(_cf _cfVar, AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener, _em<AdSlot, _nh> _emVar) {
        _nh _nhVar = new _nh(new C1673_a(_cfVar, adSlot, splashAdListener, _emVar));
        _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _nhVar);
        if (_chVarM401_a == null) {
            return;
        }
        StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
        sbM779_a.append(adSlot.mo1122_e());
        Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
        _emVar.mo616_a(adSlot, _chVarM401_a, _nhVar);
    }
}
