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
public final class _k7 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1691_r f1578_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _k8 f1579_b;

    /* JADX INFO: renamed from: cj.mobile._k7$_a */
    public class C1618_a implements _ef {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ C1522_f f1580_a;

        public C1618_a(C1522_f c1522_f) {
            this.f1580_a = c1522_f;
        }

        @Override // p007cj.mobile._ef
        /* JADX INFO: renamed from: _a */
        public final void mo610_a(long j) {
            C1522_f c1522_f = this.f1580_a;
            c1522_f.f904_m = (int) j;
            _k7.this.m835_a(c1522_f);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._k7$_b */
    public class C1619_b implements PtgNativeExpressAd {

        /* JADX INFO: renamed from: _a */
        public InterfaceC1646_m f1582_a;

        /* JADX INFO: renamed from: _b */
        public String f1583_b;

        /* JADX INFO: renamed from: _c */
        public boolean f1584_c = false;

        /* JADX INFO: renamed from: _d */
        public boolean f1585_d = false;

        /* JADX INFO: renamed from: _e */
        public final /* synthetic */ C1522_f f1586_e;

        /* JADX INFO: renamed from: _f */
        public final /* synthetic */ _ka f1587_f;

        /* JADX INFO: renamed from: cj.mobile._k7$_b$_a */
        public class _a implements PtgNativeExpressAd.AdInteractionListener {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ PtgNativeExpressAd.AdInteractionListener f1589_a;

            public _a(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
                this.f1589_a = adInteractionListener;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onAdClicked() {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1589_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdClicked();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onAdDismiss() {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1589_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdDismiss();
                }
                _k7.this.f1579_b.f1594_d.f1596_b = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onAdShow() {
                C1619_b c1619_b = C1619_b.this;
                C1522_f c1522_f = c1619_b.f1586_e;
                if (c1522_f != null) {
                    c1522_f.f869_A = true;
                }
                if (c1522_f.f908_q != null && _k7.this.f1579_b.f1592_b.mo1137_t() != null) {
                    _oj _ojVar = _k7.this.f1579_b.f1592_b.mo1137_t().f2277_t;
                    String str = C1619_b.this.f1586_e.f908_q.f1736_d;
                    _ojVar.getClass();
                    try {
                        synchronized (_ojVar.f2256_a) {
                            _ojVar.f2256_a.put("enBidPrice", str);
                        }
                    } catch (Exception unused) {
                    }
                }
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1589_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdShow();
                }
                C1619_b c1619_b2 = C1619_b.this;
                if (!c1619_b2.f1584_c) {
                    c1619_b2.f1584_c = true;
                    _om _omVarM1056_a = _om.m1056_a();
                    C1619_b c1619_b3 = C1619_b.this;
                    C1522_f c1522_f2 = c1619_b3.f1586_e;
                    AdSlot adSlot = _k7.this.f1579_b.f1592_b;
                    _lt _ltVar = _omVarM1056_a.f2282_b;
                    if (_ltVar != null) {
                        _ltVar.m905_a(c1522_f2);
                    } else {
                        _lt _ltVar2 = new _lt();
                        _omVarM1056_a.f2282_b = _ltVar2;
                        _ltVar2.m905_a(c1522_f2);
                    }
                }
                _k7.this.f1579_b.f1594_d.f1596_b = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onRenderFail(AdError adError) {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1589_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onRenderFail(adError);
                }
                _k7.this.f1579_b.f1594_d.f1596_b = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public final void onRenderSuccess(View view) {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1589_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onRenderSuccess(view);
                }
            }
        }

        public C1619_b(C1522_f c1522_f, _ka _kaVar) {
            this.f1586_e = c1522_f;
            this.f1587_f = _kaVar;
            this.f1582_a = new _im(c1522_f, _k7.this.f1579_b.f1592_b);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd, p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void destroy() {
            this.f1587_f.destroy();
            _k9 _k9Var = _k7.this.f1579_b.f1594_d;
            _k9Var.f1595_a = null;
            _k9Var.f1596_b = null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final InterfaceC1646_m getAdFilterAdapter() {
            return this.f1582_a;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getAdId() {
            C1687_p c1687_pM1002_a;
            if (TextUtils.isEmpty(this.f1583_b) && (c1687_pM1002_a = ((_nb) this.f1582_a).m1002_a()) != null) {
                this.f1583_b = c1687_pM1002_a.f2326_p;
            }
            return this.f1583_b;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final NativeAdvertData getAdvertData() {
            return _i8.m777_a(8, isSelfRender(), this.f1586_e);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getConsumer() {
            return PtgApiProvider.providerName;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final PtgNativeExpressAd.CustomizeVideo getCustomizeVideo() {
            return this.f1587_f.getCustomizeVideo();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final long getEcpm() {
            if (this.f1586_e != null) {
                return r0.f904_m;
            }
            return 0L;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final View getExpressAdView() {
            return this.f1587_f.getExpressAdView();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final List<Object> getFilterWords() {
            this.f1587_f.getClass();
            return null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final int getImageMode() {
            C1522_f c1522_f = this.f1586_e;
            if (c1522_f == null) {
                return -1;
            }
            try {
                return Integer.parseInt(c1522_f.m647_k());
            } catch (Exception unused) {
                return 0;
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final int getInteractionType() {
            C1522_f c1522_f = this.f1586_e;
            if (c1522_f == null) {
                return -1;
            }
            int i = c1522_f.f892_a;
            if (i == 0) {
                return 0;
            }
            if (i != 1) {
                return i != 2 ? -1 : 3;
            }
            return 1;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final Map<String, Object> getMediaExtraInfo() {
            this.f1587_f.getClass();
            return null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final View getMediaView() {
            return this.f1587_f.getMediaView();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isReady() {
            C1522_f c1522_f = this.f1586_e;
            return c1522_f != null && c1522_f.m655_s();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isResourceLoaded() {
            C1522_f c1522_f = this.f1586_e;
            return c1522_f != null && c1522_f.f878_J;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final boolean isSelfRender() {
            return this.f1587_f.f1597_a.isSelfRender();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final boolean isVideo() {
            return this.f1587_f.isVideo();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
            if (this.f1586_e == null || this.f1585_d) {
                return;
            }
            this.f1585_d = true;
            _om _omVarM1056_a = _om.m1056_a();
            C1522_f c1522_f = this.f1586_e;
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
            if (this.f1586_e == null || this.f1585_d) {
                return;
            }
            this.f1585_d = true;
            _om _omVarM1056_a = _om.m1056_a();
            C1522_f c1522_f = this.f1586_e;
            AdSlot adSlot = _k7.this.f1579_b.f1592_b;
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
            this.f1587_f.pauseVideo();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void registerAdvertViews(ViewGroup viewGroup, List<View> list, List<View> list2, View view) {
            this.f1587_f.registerAdvertViews(viewGroup, list, list2, view);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void render() {
            C1522_f c1522_f = this.f1586_e;
            if (c1522_f != null && !c1522_f.m655_s()) {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = _k7.this.f1579_b.f1594_d.f1595_a;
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
            _ka _kaVar = this.f1587_f;
            C1522_f c1522_f2 = this.f1586_e;
            _kaVar.f1598_b = c1522_f2;
            if (_kaVar.f1597_a.isSelfRender()) {
                _dm _dmVar = _kaVar.f1600_d;
                if (_dmVar != null) {
                    _dmVar.f726_c = c1522_f2;
                }
            } else {
                _do _doVar = _kaVar.f1601_e;
                if (_doVar != null) {
                    _doVar.setAdvertInfo(c1522_f2);
                }
            }
            this.f1587_f.render();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
            if (interfaceC1646_m != null) {
                this.f1582_a = interfaceC1646_m;
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setCanInterruptVideoPlay(boolean z) {
            this.f1587_f.getClass();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
            this.f1587_f.getClass();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setExpressInteractionListener(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
            _k7.this.f1579_b.f1594_d.f1595_a = adInteractionListener;
            this.f1587_f.setExpressInteractionListener(new _a(adInteractionListener));
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setExpressViewColor(String str) {
            this.f1587_f.setExpressViewColor(str);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setSlideIntervalTime(int i) {
            this.f1587_f.getClass();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
            this.f1587_f.setVideoAdListener(ptgVideoAdListener);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void showInteractionExpressAd(Activity activity) {
            this.f1587_f.getClass();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
        public final void startVideo() {
            this.f1587_f.startVideo();
        }
    }

    public _k7(_k8 _k8Var, C1691_r c1691_r) {
        this.f1579_b = _k8Var;
        this.f1578_a = c1691_r;
    }

    /* JADX INFO: renamed from: _a */
    public final void m835_a(C1522_f c1522_f) {
        try {
            this.f1579_b.f1592_b.mo1118_c(c1522_f.f904_m);
            try {
                c1522_f.f915_x = C1973_a.m1213_a(String.valueOf(c1522_f.f904_m), _oa.m1014_a());
            } catch (Exception unused) {
                c1522_f.f915_x = "";
            }
            _ci _ciVarMo1127_i = this.f1579_b.f1592_b.mo1127_i();
            if (_ciVarMo1127_i != null) {
                _ciVarMo1127_i.f526_T = c1522_f.f903_l;
            }
            _k8 _k8Var = this.f1579_b;
            C1619_b c1619_b = new C1619_b(c1522_f, new _ka(_k8Var.f1593_c, c1522_f, _k8Var.f1592_b));
            PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f1579_b.f1591_a;
            if (nativeExpressAdListener != null) {
                nativeExpressAdListener.onNativeExpressAdLoad(c1619_b);
            }
        } catch (Exception unused2) {
            PtgAdNative.NativeExpressAdListener nativeExpressAdListener2 = this.f1579_b.f1591_a;
            if (nativeExpressAdListener2 != null) {
                _c4.m488_a(10001, AdError.ERROR_NO_AD_STR, null, nativeExpressAdListener2);
            }
            this.f1579_b.f1594_d.f1596_b = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<C1522_f> list = this.f1578_a.f2358_a;
        if (list == null || list.isEmpty()) {
            _c4.m488_a(10001, AdError.ERROR_NO_AD_STR, null, this.f1579_b.f1591_a);
            return;
        }
        C1522_f c1522_f = list.get(0);
        if (!_a9.m387_a()) {
            m835_a(c1522_f);
            return;
        }
        try {
            this.f1579_b.f1594_d.f1596_b = new ArbitraryAdapter();
            _k8 _k8Var = this.f1579_b;
            _k8Var.f1594_d.f1596_b.setSts(_k8Var.f1592_b.mo1135_q());
            _k8 _k8Var2 = this.f1579_b;
            _k8Var2.f1594_d.f1596_b.setKey(_k8Var2.f1592_b.mo1120_d());
            this.f1579_b.f1594_d.f1596_b.setReqId(c1522_f.f914_w);
            ArbitraryAdapter arbitraryAdapter = this.f1579_b.f1594_d.f1596_b;
            C1634_l c1634_l = c1522_f.f908_q;
            arbitraryAdapter.setAdLoaded(c1634_l != null ? c1634_l.f1733_a : 0L, c1522_f.f904_m, c1634_l != null ? c1634_l.f1735_c : 0L, c1634_l != null ? c1634_l.f1734_b : 0L);
            this.f1579_b.f1594_d.f1596_b.setAdLoadCallback(new C1618_a(c1522_f));
        } catch (Exception unused) {
            PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f1579_b.f1591_a;
            if (nativeExpressAdListener != null) {
                _c4.m488_a(10001, AdError.ERROR_NO_AD_STR, null, nativeExpressAdListener);
            }
        }
    }
}
