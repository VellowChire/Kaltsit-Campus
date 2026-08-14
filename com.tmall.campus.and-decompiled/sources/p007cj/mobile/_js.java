package p007cj.mobile;

import android.app.Activity;
import android.view.ViewGroup;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _js implements PtgSplashAd {

    /* JADX INFO: renamed from: _a */
    public final AdSlot f1542_a;

    /* JADX INFO: renamed from: _b */
    public final PtgSplashAd f1543_b;

    /* JADX INFO: renamed from: _c */
    public final _ok f1544_c;

    /* JADX INFO: renamed from: cj.mobile._js$_a */
    public class C1614_a implements PtgSplashAd.AdInteractionListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgSplashAd.AdInteractionListener f1545_a;

        public C1614_a(PtgSplashAd.AdInteractionListener adInteractionListener) {
            this.f1545_a = adInteractionListener;
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
        public final void onAdClicked() {
            _js _jsVar = _js.this;
            _ok _okVar = _jsVar.f1544_c;
            if (_okVar != null) {
                _okVar.f2277_t.m1025_b(_jsVar.f1542_a.mo1138_u());
            }
            _om.m1056_a().m1057_a(_js.this.f1542_a.mo1127_i().m514_d(), "inAppClick", _js.this.f1544_c, null);
            if (Boolean.parseBoolean(_js.this.f1544_c.m1049_a())) {
                return;
            }
            this.f1545_a.onAdClicked();
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
        public final void onAdShow() {
            if (_js.this.f1544_c.f2273_p) {
                _om.m1056_a().m1057_a(_js.this.f1542_a.mo1127_i().m518_h(), "inAppImp", _js.this.f1544_c, null);
                _js.this.f1544_c.m1055_d();
                this.f1545_a.onAdShow();
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
        public final void onAdSkip() {
            this.f1545_a.onAdSkip();
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
        public final void onAdTimeOver() {
            this.f1545_a.onAdTimeOver();
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
        public final void onDismiss(int i) {
            this.f1545_a.onDismiss(i);
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
        public final void onRenderError(AdError adError) {
            AdSlot adSlot;
            _js _jsVar = _js.this;
            if (_jsVar.f1544_c != null && (adSlot = _jsVar.f1542_a) != null && adSlot.mo1127_i() != null) {
                _js.this.f1544_c.m1051_a(adError);
                _om.m1056_a().m1057_a(_js.this.f1542_a.mo1127_i().m517_g(), "inAppErr", _js.this.f1544_c, null);
            }
            this.f1545_a.onRenderError(adError);
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
        public final void onRenderSuccess() {
            this.f1545_a.onRenderSuccess();
        }
    }

    public _js(PtgSplashAd ptgSplashAd, AdSlot adSlot, _ok _okVar) {
        this.f1543_b = ptgSplashAd;
        this.f1542_a = adSlot;
        this.f1544_c = _okVar;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void destroy() {
        this.f1543_b.destroy();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final InterfaceC1646_m getAdFilterAdapter() {
        return this.f1543_b.getAdFilterAdapter();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getAdId() {
        return this.f1543_b.getAdId();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final NativeAdvertData getAdvertData() {
        return this.f1543_b.getAdvertData();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getConsumer() {
        return this.f1543_b.getConsumer();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final long getEcpm() {
        PtgSplashAd ptgSplashAd = this.f1543_b;
        if (ptgSplashAd != null) {
            return ptgSplashAd.getEcpm();
        }
        return 0L;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final int getInteractionType() {
        return this.f1543_b.getInteractionType();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isReady() {
        return this.f1543_b.isReady();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isResourceLoaded() {
        return this.f1543_b.isResourceLoaded();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void load() {
        this.f1543_b.load();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
        _ci _ciVarMo1127_i;
        AdSlot adSlot = this.f1542_a;
        if (adSlot != null && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f1542_a);
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(this.f1542_a.mo1128_j());
            _oj _ojVar = _okVar.f2277_t;
            if (_ojVar != null) {
                _ojVar.m1035_f(_ciVarMo1127_i.f529_c);
                _ojVar.m1033_e(_ciVarMo1127_i.m515_e());
                _ojVar.m1026_b(_ciVarMo1127_i.f534_h);
                _ojVar.m1022_a(_ciVarMo1127_i.f535_i);
                _ojVar.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _ojVar.m1045_n(this.f1542_a.getUserID());
                _ojVar.m1044_m(this.f1542_a.getPtgSlotID());
                _ojVar.m1028_c(_ciVarMo1127_i.f525_S);
                _ojVar.m1030_d(_ciVarMo1127_i.f531_e);
                if (adBidLossReason != null) {
                    _ojVar.m1031_d(adBidLossReason.getReason());
                }
            }
            _om.m1056_a().m1057_a(_ciVarMo1127_i.f515_I, "inAppBidLoss", _okVar, null);
        }
        PtgSplashAd ptgSplashAd = this.f1543_b;
        if (ptgSplashAd != null) {
            ptgSplashAd.notifyBidLoss(adBidLossReason);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidWin(double d, double d2) {
        _ci _ciVarMo1127_i;
        AdSlot adSlot = this.f1542_a;
        if (adSlot != null && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f1542_a);
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(this.f1542_a.mo1128_j());
            _oj _ojVar = _okVar.f2277_t;
            if (_ojVar != null) {
                _ojVar.m1035_f(_ciVarMo1127_i.f529_c);
                _ojVar.m1033_e(_ciVarMo1127_i.m515_e());
                _ojVar.m1026_b(_ciVarMo1127_i.f534_h);
                _ojVar.m1022_a(_ciVarMo1127_i.f535_i);
                _ojVar.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _ojVar.m1045_n(this.f1542_a.getUserID());
                _ojVar.m1044_m(this.f1542_a.getPtgSlotID());
                _ojVar.m1028_c(_ciVarMo1127_i.f525_S);
                _ojVar.m1030_d(_ciVarMo1127_i.f531_e);
                _ojVar.m1020_a(d);
                _ojVar.m1024_b(d2);
            }
            _om.m1056_a().m1057_a(_ciVarMo1127_i.f516_J, "inAppBidWin", _okVar, null);
        }
        PtgSplashAd ptgSplashAd = this.f1543_b;
        if (ptgSplashAd != null) {
            ptgSplashAd.notifyBidWin(d, d2);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void preload() {
        PtgSplashAd ptgSplashAd = this.f1543_b;
        if (ptgSplashAd != null) {
            ptgSplashAd.preload();
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
        this.f1543_b.setAdFilterAdapter(interfaceC1646_m);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
        this.f1543_b.setDownloadListener(ptgAppDownloadListener);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void setSplashInteractionListener(PtgSplashAd.AdInteractionListener adInteractionListener) {
        this.f1543_b.setSplashInteractionListener(new C1614_a(adInteractionListener));
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void showAd(ViewGroup viewGroup) {
        if (this.f1542_a.mo1104_a() != null) {
            Logger.m1205e("SplashView showAd fail, slot already exists container.");
        } else if (viewGroup != null) {
            this.f1543_b.showAd(viewGroup);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void showAd(ViewGroup viewGroup, Activity activity) {
        if (this.f1542_a.mo1104_a() != null) {
            Logger.m1205e("SplashView showAd fail, slot already exists container.");
        } else if (viewGroup != null) {
            this.f1543_b.showAd(viewGroup, activity);
        }
    }
}
