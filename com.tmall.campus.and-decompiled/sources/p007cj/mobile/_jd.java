package p007cj.mobile;

import android.app.Activity;
import android.text.TextUtils;
import java.util.Map;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _jd implements PtgInteractionAd {

    /* JADX INFO: renamed from: _a */
    public final AdSlot f1503_a;

    /* JADX INFO: renamed from: _b */
    public final PtgInteractionAd f1504_b;

    /* JADX INFO: renamed from: _c */
    public final _ok f1505_c;

    /* JADX INFO: renamed from: cj.mobile._jd$_a */
    public class C1605_a implements PtgInteractionAd.AdInteractionListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgInteractionAd.AdInteractionListener f1506_a;

        public C1605_a(PtgInteractionAd.AdInteractionListener adInteractionListener) {
            this.f1506_a = adInteractionListener;
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
        public final void onAdClicked() {
            _jd _jdVar = _jd.this;
            _ok _okVar = _jdVar.f1505_c;
            if (_okVar != null) {
                _okVar.f2277_t.m1025_b(_jdVar.f1503_a.mo1138_u());
            }
            _om.m1056_a().m1057_a(_jd.this.f1503_a.mo1127_i().m514_d(), "inAppClick", _jd.this.f1505_c, null);
            _ok _okVar2 = _jd.this.f1505_c;
            if (_okVar2 != null) {
                String strM1049_a = _okVar2.m1049_a();
                if (!TextUtils.isEmpty(strM1049_a) && Boolean.parseBoolean(strM1049_a)) {
                    _ok _okVar3 = _jd.this.f1505_c;
                    String strValueOf = String.valueOf(false);
                    synchronized (_okVar3.f2276_s) {
                        try {
                            if (!TextUtils.isEmpty("iReportM")) {
                                _okVar3.f2276_s.put("iReportM", strValueOf);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
            }
            PtgInteractionAd.AdInteractionListener adInteractionListener = this.f1506_a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClicked();
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
        public final void onAdDismiss() {
            PtgInteractionAd.AdInteractionListener adInteractionListener = this.f1506_a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdDismiss();
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
        public final void onAdShow() {
            if (_jd.this.f1505_c.f2273_p) {
                _om.m1056_a().m1057_a(_jd.this.f1503_a.mo1127_i().m518_h(), "inAppImp", _jd.this.f1505_c, null);
                _jd.this.f1505_c.m1055_d();
                PtgInteractionAd.AdInteractionListener adInteractionListener = this.f1506_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdShow();
                }
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
        public final void onRenderError(AdError adError) {
            AdSlot adSlot;
            _jd _jdVar = _jd.this;
            if (_jdVar.f1505_c != null && (adSlot = _jdVar.f1503_a) != null && adSlot.mo1127_i() != null) {
                _jd.this.f1505_c.m1051_a(adError);
                _om.m1056_a().m1057_a(_jd.this.f1503_a.mo1127_i().m517_g(), "inAppErr", _jd.this.f1505_c, null);
            }
            PtgInteractionAd.AdInteractionListener adInteractionListener = this.f1506_a;
            if (adInteractionListener != null) {
                adInteractionListener.onRenderError(adError);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._jd$_b */
    public class C1606_b implements PtgVideoAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgVideoAdListener f1508_a;

        public C1606_b(PtgVideoAdListener ptgVideoAdListener) {
            this.f1508_a = ptgVideoAdListener;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoComplete() {
            PtgVideoAdListener ptgVideoAdListener = this.f1508_a;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoComplete();
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoError(int i, String str) {
            PtgVideoAdListener ptgVideoAdListener = this.f1508_a;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoError(i, str);
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoPause() {
            PtgVideoAdListener ptgVideoAdListener = this.f1508_a;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoPause();
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoProgressUpdate(long j, long j2) {
            PtgVideoAdListener ptgVideoAdListener = this.f1508_a;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoProgressUpdate(j, j2);
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoResume() {
            PtgVideoAdListener ptgVideoAdListener = this.f1508_a;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoResume();
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoStart() {
            PtgVideoAdListener ptgVideoAdListener = this.f1508_a;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoStart();
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._jd$_c */
    public class RunnableC1607_c implements Runnable {
        public RunnableC1607_c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            _jd.this.f1504_b.destroy();
        }
    }

    public _jd(PtgInteractionAd ptgInteractionAd, AdSlot adSlot, _ok _okVar) {
        this.f1504_b = ptgInteractionAd;
        this.f1503_a = adSlot;
        this.f1505_c = _okVar;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
    public final void closureInterstitialAd() {
        this.f1504_b.closureInterstitialAd();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void destroy() {
        C1976_d.m1231_c(new RunnableC1607_c());
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final InterfaceC1646_m getAdFilterAdapter() {
        return this.f1504_b.getAdFilterAdapter();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getAdId() {
        return this.f1504_b.getAdId();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
    public final NativeAdvertData getAdvertData() {
        return this.f1504_b.getAdvertData();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getConsumer() {
        return this.f1504_b.getConsumer();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final long getEcpm() {
        PtgInteractionAd ptgInteractionAd = this.f1504_b;
        if (ptgInteractionAd != null) {
            return ptgInteractionAd.getEcpm();
        }
        return 0L;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final int getInteractionType() {
        return this.f1504_b.getInteractionType();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
    public final Map<String, Object> getMediaExtraInfo() {
        return this.f1504_b.getMediaExtraInfo();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isReady() {
        return this.f1504_b.isReady();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isResourceLoaded() {
        return this.f1504_b.isResourceLoaded();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
        _ci _ciVarMo1127_i;
        AdSlot adSlot = this.f1503_a;
        if (adSlot != null && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f1503_a);
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(this.f1503_a.mo1128_j());
            _oj _ojVar = _okVar.f2277_t;
            if (_ojVar != null) {
                _ojVar.m1035_f(_ciVarMo1127_i.f529_c);
                _ojVar.m1033_e(_ciVarMo1127_i.m515_e());
                _ojVar.m1026_b(_ciVarMo1127_i.f534_h);
                _ojVar.m1022_a(_ciVarMo1127_i.f535_i);
                _ojVar.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _ojVar.m1045_n(this.f1503_a.getUserID());
                _ojVar.m1044_m(this.f1503_a.getPtgSlotID());
                _ojVar.m1028_c(_ciVarMo1127_i.f525_S);
                _ojVar.m1030_d(_ciVarMo1127_i.f531_e);
                if (adBidLossReason != null) {
                    _ojVar.m1031_d(adBidLossReason.getReason());
                }
            }
            _om.m1056_a().m1057_a(_ciVarMo1127_i.f515_I, "inAppBidLoss", _okVar, null);
        }
        PtgInteractionAd ptgInteractionAd = this.f1504_b;
        if (ptgInteractionAd != null) {
            ptgInteractionAd.notifyBidLoss(adBidLossReason);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidWin(double d, double d2) {
        _ci _ciVarMo1127_i;
        AdSlot adSlot = this.f1503_a;
        if (adSlot != null && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f1503_a);
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(this.f1503_a.mo1128_j());
            _oj _ojVar = _okVar.f2277_t;
            if (_ojVar != null) {
                _ojVar.m1035_f(_ciVarMo1127_i.f529_c);
                _ojVar.m1033_e(_ciVarMo1127_i.m515_e());
                _ojVar.m1026_b(_ciVarMo1127_i.f534_h);
                _ojVar.m1022_a(_ciVarMo1127_i.f535_i);
                _ojVar.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _ojVar.m1045_n(this.f1503_a.getUserID());
                _ojVar.m1044_m(this.f1503_a.getPtgSlotID());
                _ojVar.m1028_c(_ciVarMo1127_i.f525_S);
                _ojVar.m1030_d(_ciVarMo1127_i.f531_e);
                _ojVar.m1020_a(d);
                _ojVar.m1024_b(d2);
            }
            _om.m1056_a().m1057_a(_ciVarMo1127_i.f516_J, "inAppBidWin", _okVar, null);
        }
        PtgInteractionAd ptgInteractionAd = this.f1504_b;
        if (ptgInteractionAd != null) {
            ptgInteractionAd.notifyBidWin(d, d2);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
        this.f1504_b.setAdFilterAdapter(interfaceC1646_m);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
    public final void setAdInteractionListener(PtgInteractionAd.AdInteractionListener adInteractionListener) {
        this.f1504_b.setAdInteractionListener(new C1605_a(adInteractionListener));
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
    public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
        this.f1504_b.setDownloadListener(ptgAppDownloadListener);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
    public final void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
        this.f1504_b.setVideoAdListener(new C1606_b(ptgVideoAdListener));
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
    public final void showInteractionAd(Activity activity) {
        this.f1504_b.showInteractionAd(activity);
    }
}
