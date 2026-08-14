package p007cj.mobile;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryAdapter;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _io implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1691_r f1408_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _ip f1409_b;

    /* JADX INFO: renamed from: cj.mobile._io$_a */
    public class C1592_a implements _ef {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ C1522_f f1410_a;

        public C1592_a(C1522_f c1522_f) {
            this.f1410_a = c1522_f;
        }

        @Override // p007cj.mobile._ef
        /* JADX INFO: renamed from: _a */
        public final void mo610_a(long j) {
            C1522_f c1522_f = this.f1410_a;
            c1522_f.f904_m = (int) j;
            _io.this.m797_a(c1522_f);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._io$_b */
    public class C1593_b implements PtgNativeExpressAd {

        /* JADX INFO: renamed from: _a */
        public boolean f1412_a = false;

        /* JADX INFO: renamed from: _b */
        public boolean f1413_b = false;

        /* JADX INFO: renamed from: _c */
        public InterfaceC1646_m f1414_c;

        /* JADX INFO: renamed from: _d */
        public String f1415_d;

        /* JADX INFO: renamed from: _e */
        public final /* synthetic */ C1522_f f1416_e;

        /* JADX INFO: renamed from: _f */
        public final /* synthetic */ _ka f1417_f;

        /* JADX INFO: renamed from: cj.mobile._io$_b$_a */
        public class _a implements PtgNativeExpressAd.AdInteractionListener {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ PtgNativeExpressAd.AdInteractionListener f1419_a;

            public _a(_k6 _k6Var) {
                this.f1419_a = _k6Var;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onAdClicked() {
                this.f1419_a.onAdClicked();
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onAdDismiss() {
                this.f1419_a.onAdDismiss();
                _io.this.f1409_b.f1424_d.f1426_b = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onAdShow() {
                C1593_b c1593_b = C1593_b.this;
                C1522_f c1522_f = c1593_b.f1416_e;
                c1522_f.f869_A = true;
                if (c1522_f.f908_q != null && _io.this.f1409_b.f1422_b.mo1137_t() != null) {
                    _oj _ojVar = _io.this.f1409_b.f1422_b.mo1137_t().f2277_t;
                    String str = C1593_b.this.f1416_e.f908_q.f1736_d;
                    _ojVar.getClass();
                    try {
                        synchronized (_ojVar.f2256_a) {
                            _ojVar.f2256_a.put("enBidPrice", str);
                        }
                    } catch (Exception unused) {
                    }
                }
                this.f1419_a.onAdShow();
                C1593_b c1593_b2 = C1593_b.this;
                if (!c1593_b2.f1412_a) {
                    c1593_b2.f1412_a = true;
                    _om _omVarM1056_a = _om.m1056_a();
                    C1593_b c1593_b3 = C1593_b.this;
                    C1522_f c1522_f2 = c1593_b3.f1416_e;
                    AdSlot adSlot = _io.this.f1409_b.f1422_b;
                    _lt _ltVar = _omVarM1056_a.f2282_b;
                    if (_ltVar != null) {
                        _ltVar.m905_a(c1522_f2);
                    } else {
                        _lt _ltVar2 = new _lt();
                        _omVarM1056_a.f2282_b = _ltVar2;
                        _ltVar2.m905_a(c1522_f2);
                    }
                }
                _io.this.f1409_b.f1424_d.f1426_b = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onRenderFail(AdError adError) {
                this.f1419_a.onRenderFail(adError);
                _io.this.f1409_b.f1424_d.f1426_b = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onRenderSuccess(View view) {
                this.f1419_a.onRenderSuccess(view);
            }
        }

        public C1593_b(C1522_f c1522_f, _ka _kaVar) {
            this.f1416_e = c1522_f;
            this.f1417_f = _kaVar;
            this.f1414_c = new _im(c1522_f, _io.this.f1409_b.f1422_b);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd, p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void destroy() {
            _ka _kaVar = this.f1417_f;
            if (_kaVar != null) {
                _kaVar.destroy();
            }
            _io.this.f1409_b.f1424_d.f1426_b = null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final InterfaceC1646_m getAdFilterAdapter() {
            return this.f1414_c;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getAdId() {
            _ok _okVarMo1137_t;
            if (TextUtils.isEmpty(this.f1415_d) && (_okVarMo1137_t = _io.this.f1409_b.f1422_b.mo1137_t()) != null) {
                this.f1415_d = _okVarMo1137_t.f2265_h;
            }
            return this.f1415_d;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final NativeAdvertData getAdvertData() {
            return _i8.m777_a(5, isSelfRender(), this.f1416_e);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getConsumer() {
            return PtgApiProvider.providerName;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final PtgNativeExpressAd.CustomizeVideo getCustomizeVideo() {
            return null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final long getEcpm() {
            if (this.f1416_e != null) {
                return r0.f904_m;
            }
            return 0L;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final View getExpressAdView() {
            return this.f1417_f.getExpressAdView();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final List<Object> getFilterWords() {
            return null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final int getImageMode() {
            return 0;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final int getInteractionType() {
            return this.f1417_f.getInteractionType();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final Map<String, Object> getMediaExtraInfo() {
            return null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final View getMediaView() {
            return this.f1417_f.getMediaView();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isReady() {
            C1522_f c1522_f = this.f1416_e;
            return c1522_f != null && c1522_f.m655_s();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isResourceLoaded() {
            C1522_f c1522_f = this.f1416_e;
            return c1522_f != null && c1522_f.f878_J;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final boolean isSelfRender() {
            return this.f1417_f.f1597_a.isSelfRender();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final boolean isVideo() {
            return false;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
            if (this.f1416_e == null || this.f1413_b) {
                return;
            }
            this.f1413_b = true;
            _om _omVarM1056_a = _om.m1056_a();
            C1522_f c1522_f = this.f1416_e;
            _lt _ltVar = _omVarM1056_a.f2282_b;
            if (_ltVar != null) {
                _ltVar.m906_a(c1522_f, adBidLossReason);
                return;
            }
            _lt _ltVar2 = new _lt();
            _omVarM1056_a.f2282_b = _ltVar2;
            _ltVar2.m906_a(c1522_f, adBidLossReason);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void notifyBidWin(double d, double d2) {
            if (this.f1416_e == null || this.f1413_b) {
                return;
            }
            this.f1413_b = true;
            _om _omVarM1056_a = _om.m1056_a();
            C1522_f c1522_f = this.f1416_e;
            AdSlot adSlot = _io.this.f1409_b.f1422_b;
            _lt _ltVar = _omVarM1056_a.f2282_b;
            if (_ltVar != null) {
                _ltVar.m910_b(c1522_f);
                return;
            }
            _lt _ltVar2 = new _lt();
            _omVarM1056_a.f2282_b = _ltVar2;
            _ltVar2.m910_b(c1522_f);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void pauseVideo() {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void registerAdvertViews(ViewGroup viewGroup, List<View> list, List<View> list2, View view) {
            this.f1417_f.registerAdvertViews(viewGroup, list, list2, view);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void render() {
            if (!this.f1416_e.m655_s()) {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = _io.this.f1409_b.f1424_d.f1425_a;
                if (adInteractionListener != null) {
                    AdErrorImpl adErrorImpl = new AdErrorImpl();
                    adErrorImpl.f2472_c = PtgApiProvider.providerName;
                    adErrorImpl.f2473_d = 10016;
                    adErrorImpl.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_5;
                    adErrorImpl.f2470_a = 10016;
                    adErrorImpl.f2471_b = PtgErrorCode.SDK_RENDER_ERROR_5;
                    adInteractionListener.onRenderFail(adErrorImpl);
                    return;
                }
                return;
            }
            if (_io.this.f1409_b.f1422_b.isSelfRender()) {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener2 = _io.this.f1409_b.f1424_d.f1425_a;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onRenderFail(new AdErrorImpl(10016, "selfRender 非法，请联系相关人员处理", (Object) null));
                    return;
                }
                return;
            }
            _ka _kaVar = this.f1417_f;
            C1522_f c1522_f = this.f1416_e;
            _kaVar.f1598_b = c1522_f;
            if (_kaVar.f1597_a.isSelfRender()) {
                _dm _dmVar = _kaVar.f1600_d;
                if (_dmVar != null) {
                    _dmVar.f726_c = c1522_f;
                }
            } else {
                _do _doVar = _kaVar.f1601_e;
                if (_doVar != null) {
                    _doVar.setAdvertInfo(c1522_f);
                }
            }
            this.f1417_f.render();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
            if (interfaceC1646_m != null) {
                this.f1414_c = interfaceC1646_m;
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setCanInterruptVideoPlay(boolean z) {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
            this.f1417_f.getClass();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setExpressInteractionListener(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
            _io _ioVar = _io.this;
            _ioVar.f1409_b.f1424_d.f1425_a = adInteractionListener;
            this.f1417_f.setExpressInteractionListener(new _a(new _k6(_ioVar.f1408_a, adInteractionListener)));
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setExpressViewColor(String str) {
            this.f1417_f.setExpressViewColor(str);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setSlideIntervalTime(int i) {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void showInteractionExpressAd(Activity activity) {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void startVideo() {
        }
    }

    public _io(_ip _ipVar, C1691_r c1691_r) {
        this.f1409_b = _ipVar;
        this.f1408_a = c1691_r;
    }

    /* JADX INFO: renamed from: _a */
    public final void m797_a(C1522_f c1522_f) {
        try {
            c1522_f.getClass();
            this.f1409_b.f1422_b.mo1118_c(c1522_f.f904_m);
            try {
                c1522_f.f915_x = C1973_a.m1213_a(String.valueOf(c1522_f.f904_m), _oa.m1014_a());
            } catch (Exception unused) {
                c1522_f.f915_x = "";
            }
            _ci _ciVarMo1127_i = this.f1409_b.f1422_b.mo1127_i();
            if (_ciVarMo1127_i != null) {
                _ciVarMo1127_i.f526_T = c1522_f.f903_l;
            }
            _ip _ipVar = this.f1409_b;
            _ka _kaVar = new _ka(_ipVar.f1423_c, c1522_f, _ipVar.f1422_b);
            C1593_b c1593_b = new C1593_b(c1522_f, _kaVar);
            AdSlot adSlot = this.f1409_b.f1422_b;
            _kaVar.f1597_a = adSlot;
            if (adSlot.isSelfRender()) {
                _dm _dmVar = _kaVar.f1600_d;
                if (_dmVar != null) {
                    _dmVar.f725_b = adSlot;
                }
            } else {
                _do _doVar = _kaVar.f1601_e;
                if (_doVar != null) {
                    _doVar.setAdvertSlot(adSlot);
                }
            }
            this.f1409_b.f1421_a.onNativeExpressAdLoad(c1593_b);
        } catch (Exception unused2) {
            PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f1409_b.f1421_a;
            if (nativeExpressAdListener != null) {
                _c4.m488_a(10001, AdError.ERROR_NO_AD_STR, null, nativeExpressAdListener);
            }
            this.f1409_b.f1424_d.f1426_b = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<C1522_f> list;
        C1691_r c1691_r = this.f1408_a;
        List<C1522_f> list2 = (c1691_r == null || (list = c1691_r.f2358_a) == null || list.isEmpty()) ? null : this.f1408_a.f2358_a;
        if (list2 == null) {
            _c4.m488_a(10001, AdError.ERROR_NO_AD_STR, null, this.f1409_b.f1421_a);
            return;
        }
        C1522_f c1522_f = list2.get(0);
        if (!_a9.m387_a()) {
            m797_a(c1522_f);
            return;
        }
        try {
            this.f1409_b.f1424_d.f1426_b = new ArbitraryAdapter();
            _ip _ipVar = this.f1409_b;
            _ipVar.f1424_d.f1426_b.setSts(_ipVar.f1422_b.mo1135_q());
            _ip _ipVar2 = this.f1409_b;
            _ipVar2.f1424_d.f1426_b.setKey(_ipVar2.f1422_b.mo1120_d());
            this.f1409_b.f1424_d.f1426_b.setReqId(c1522_f.f914_w);
            ArbitraryAdapter arbitraryAdapter = this.f1409_b.f1424_d.f1426_b;
            C1634_l c1634_l = c1522_f.f908_q;
            arbitraryAdapter.setAdLoaded(c1634_l != null ? c1634_l.f1733_a : 0L, c1522_f.f904_m, c1634_l != null ? c1634_l.f1735_c : 0L, c1634_l != null ? c1634_l.f1734_b : 0L);
            this.f1409_b.f1424_d.f1426_b.setAdLoadCallback(new C1592_a(c1522_f));
        } catch (Exception unused) {
            PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f1409_b.f1421_a;
            if (nativeExpressAdListener != null) {
                _c4.m488_a(10001, AdError.ERROR_NO_AD_STR, null, nativeExpressAdListener);
            }
        }
    }
}
