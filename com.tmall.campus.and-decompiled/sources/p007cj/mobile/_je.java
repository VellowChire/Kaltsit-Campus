package p007cj.mobile;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _je implements PtgNativeExpressAd {

    /* JADX INFO: renamed from: _a */
    public AdSlot f1510_a;

    /* JADX INFO: renamed from: _b */
    public PtgNativeExpressAd f1511_b;

    /* JADX INFO: renamed from: _c */
    public _ok f1512_c;

    /* JADX INFO: renamed from: cj.mobile._je$_a */
    public class C1608_a implements PtgNativeExpressAd.AdInteractionListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgNativeExpressAd.AdInteractionListener f1513_a;

        public C1608_a(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
            this.f1513_a = adInteractionListener;
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onAdClicked() {
            _je _jeVar = _je.this;
            _ok _okVar = _jeVar.f1512_c;
            if (_okVar != null) {
                _okVar.f2277_t.m1025_b(_jeVar.f1510_a.mo1138_u());
            }
            _om.m1056_a().m1057_a(_je.this.f1510_a.mo1127_i().m514_d(), "inAppClick", _je.this.f1512_c, null);
            if (!Boolean.parseBoolean(_je.this.f1512_c.m1049_a())) {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1513_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdClicked();
                    return;
                }
                return;
            }
            _ok _okVar2 = _je.this.f1512_c;
            String strValueOf = String.valueOf(false);
            synchronized (_okVar2.f2276_s) {
                try {
                    if (!TextUtils.isEmpty("iReportM")) {
                        _okVar2.f2276_s.put("iReportM", strValueOf);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onAdDismiss() {
            PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1513_a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdDismiss();
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onAdShow() {
            _je _jeVar = _je.this;
            if (_jeVar.f1511_b != null && _jeVar.f1512_c.f2273_p) {
                _om.m1056_a().m1057_a(_je.this.f1510_a.mo1127_i().m518_h(), "inAppImp", _je.this.f1512_c, null);
                _je.this.f1512_c.m1055_d();
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1513_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdShow();
                }
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onRenderFail(AdError adError) {
            AdSlot adSlot;
            _je _jeVar = _je.this;
            if (_jeVar.f1512_c != null && (adSlot = _jeVar.f1510_a) != null && adSlot.mo1127_i() != null) {
                _je.this.f1512_c.m1051_a(adError);
                _om.m1056_a().m1057_a(_je.this.f1510_a.mo1127_i().m517_g(), "inAppErr", _je.this.f1512_c, null);
            }
            PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1513_a;
            if (adInteractionListener != null) {
                adInteractionListener.onRenderFail(adError);
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onRenderSuccess(View view) {
            PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1513_a;
            if (adInteractionListener == null || view == null) {
                return;
            }
            adInteractionListener.onRenderSuccess(view);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._je$_b */
    public class RunnableC1609_b implements Runnable {
        public RunnableC1609_b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgNativeExpressAd ptgNativeExpressAd = _je.this.f1511_b;
            if (ptgNativeExpressAd != null) {
                ptgNativeExpressAd.destroy();
                _je.this.f1511_b = null;
            }
        }
    }

    public _je(PtgNativeExpressAd ptgNativeExpressAd, AdSlot adSlot, _ok _okVar) {
        this.f1511_b = ptgNativeExpressAd;
        this.f1510_a = adSlot;
        this.f1512_c = _okVar;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd, p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void destroy() {
        C1976_d.m1231_c(new RunnableC1609_b());
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final InterfaceC1646_m getAdFilterAdapter() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return null;
        }
        return ptgNativeExpressAd.getAdFilterAdapter();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getAdId() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        return ptgNativeExpressAd == null ? "" : ptgNativeExpressAd.getAdId();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final NativeAdvertData getAdvertData() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return null;
        }
        return ptgNativeExpressAd.getAdvertData();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getConsumer() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        return ptgNativeExpressAd == null ? "" : ptgNativeExpressAd.getConsumer();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final PtgNativeExpressAd.CustomizeVideo getCustomizeVideo() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return null;
        }
        return ptgNativeExpressAd.getCustomizeVideo();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final long getEcpm() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd != null) {
            return ptgNativeExpressAd.getEcpm();
        }
        return 0L;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final View getExpressAdView() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return null;
        }
        return ptgNativeExpressAd.getExpressAdView();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final List<Object> getFilterWords() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return null;
        }
        return ptgNativeExpressAd.getFilterWords();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final int getImageMode() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return -1;
        }
        return ptgNativeExpressAd.getImageMode();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final int getInteractionType() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return -1;
        }
        return ptgNativeExpressAd.getInteractionType();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final Map<String, Object> getMediaExtraInfo() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return null;
        }
        return ptgNativeExpressAd.getMediaExtraInfo();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final View getMediaView() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return null;
        }
        return ptgNativeExpressAd.getMediaView();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isReady() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return false;
        }
        return ptgNativeExpressAd.isReady();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isResourceLoaded() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return false;
        }
        return ptgNativeExpressAd.isResourceLoaded();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final boolean isSelfRender() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return false;
        }
        return ptgNativeExpressAd.isSelfRender();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final boolean isVideo() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return false;
        }
        return ptgNativeExpressAd.isVideo();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
        _ci _ciVarMo1127_i;
        AdSlot adSlot = this.f1510_a;
        if (adSlot != null && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f1510_a);
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(this.f1510_a.mo1128_j());
            _oj _ojVar = _okVar.f2277_t;
            if (_ojVar != null) {
                _ojVar.m1035_f(_ciVarMo1127_i.f529_c);
                _ojVar.m1033_e(_ciVarMo1127_i.m515_e());
                _ojVar.m1026_b(_ciVarMo1127_i.f534_h);
                _ojVar.m1022_a(_ciVarMo1127_i.f535_i);
                _ojVar.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _ojVar.m1045_n(this.f1510_a.getUserID());
                _ojVar.m1044_m(this.f1510_a.getPtgSlotID());
                _ojVar.m1028_c(_ciVarMo1127_i.f525_S);
                _ojVar.m1030_d(_ciVarMo1127_i.f531_e);
                if (adBidLossReason != null) {
                    _ojVar.m1031_d(adBidLossReason.getReason());
                }
            }
            _om.m1056_a().m1057_a(_ciVarMo1127_i.f515_I, "inAppBidLoss", _okVar, null);
        }
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd != null) {
            ptgNativeExpressAd.notifyBidLoss(adBidLossReason);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidWin(double d, double d2) {
        _ci _ciVarMo1127_i;
        AdSlot adSlot = this.f1510_a;
        if (adSlot != null && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f1510_a);
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(this.f1510_a.mo1128_j());
            _oj _ojVar = _okVar.f2277_t;
            if (_ojVar != null) {
                _ojVar.m1035_f(_ciVarMo1127_i.f529_c);
                _ojVar.m1033_e(_ciVarMo1127_i.m515_e());
                _ojVar.m1026_b(_ciVarMo1127_i.f534_h);
                _ojVar.m1022_a(_ciVarMo1127_i.f535_i);
                _ojVar.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _ojVar.m1045_n(this.f1510_a.getUserID());
                _ojVar.m1044_m(this.f1510_a.getPtgSlotID());
                _ojVar.m1028_c(_ciVarMo1127_i.f525_S);
                _ojVar.m1030_d(_ciVarMo1127_i.f531_e);
                _ojVar.m1020_a(d);
                _ojVar.m1024_b(d2);
            }
            _om.m1056_a().m1057_a(_ciVarMo1127_i.f516_J, "inAppBidWin", _okVar, null);
        }
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd != null) {
            ptgNativeExpressAd.notifyBidWin(d, d2);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void pauseVideo() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.pauseVideo();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void registerAdvertViews(ViewGroup viewGroup, List<View> list, List<View> list2, View view) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd != null) {
            ptgNativeExpressAd.registerAdvertViews(viewGroup, list, list2, view);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void render() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.render();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.setAdFilterAdapter(interfaceC1646_m);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setCanInterruptVideoPlay(boolean z) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.setCanInterruptVideoPlay(z);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.setDownloadListener(ptgAppDownloadListener);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setExpressInteractionListener(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.setExpressInteractionListener(new C1608_a(adInteractionListener));
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setExpressViewColor(String str) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.setExpressViewColor(str);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setSlideIntervalTime(int i) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.setSlideIntervalTime(i);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.setVideoAdListener(ptgVideoAdListener);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void showInteractionExpressAd(Activity activity) {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.showInteractionExpressAd(activity);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void startVideo() {
        PtgNativeExpressAd ptgNativeExpressAd = this.f1511_b;
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.startVideo();
    }
}
