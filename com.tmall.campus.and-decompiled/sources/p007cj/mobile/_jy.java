package p007cj.mobile;

import android.app.Activity;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryAdapter;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.activity.C2068_a;
import p007cj.mobile.p012fw.activity.C2069_b;
import p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _jy implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1691_r f1551_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _jz f1552_b;

    /* JADX INFO: renamed from: cj.mobile._jy$_a */
    public class C1615_a implements _ef {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ C1522_f f1553_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ String f1554_b;

        public C1615_a(C1522_f c1522_f, String str) {
            this.f1553_a = c1522_f;
            this.f1554_b = str;
        }

        @Override // p007cj.mobile._ef
        /* JADX INFO: renamed from: _a */
        public final void mo610_a(long j) {
            C1522_f c1522_f = this.f1553_a;
            c1522_f.f904_m = (int) j;
            _jy.this.m833_a(c1522_f, this.f1554_b);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._jy$_b */
    public class C1616_b implements PtgInteractionAd {

        /* JADX INFO: renamed from: _a */
        public InterfaceC1646_m f1556_a;

        /* JADX INFO: renamed from: _b */
        public String f1557_b;

        /* JADX INFO: renamed from: _c */
        public boolean f1558_c = false;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ C1522_f f1559_d;

        /* JADX INFO: renamed from: _e */
        public final /* synthetic */ String f1560_e;

        /* JADX INFO: renamed from: cj.mobile._jy$_b$_a */
        public class _a implements PtgInteractionAd.AdInteractionListener {

            /* JADX INFO: renamed from: _a */
            public boolean f1562_a = false;

            public _a() {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
            public final void onAdClicked() {
                Logger.m1203d("PtgInteractionAdLoader", "loadInteractionAd onAdClicked");
                PtgInteractionAd.AdInteractionListener adInteractionListener = _jy.this.f1552_b.f1567_c.f1569_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdClicked();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
            public final void onAdDismiss() {
                Logger.m1203d("PtgInteractionAdLoader", "loadInteractionAd onAdDismiss");
                PtgInteractionAd.AdInteractionListener adInteractionListener = _jy.this.f1552_b.f1567_c.f1569_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdDismiss();
                }
                _jy.this.f1552_b.f1567_c.f1570_b = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
            public final void onAdShow() {
                Logger.m1203d("PtgInteractionAdLoader", "loadInteractionAd onAdShow");
                C1616_b c1616_b = C1616_b.this;
                C1522_f c1522_f = c1616_b.f1559_d;
                if (c1522_f != null) {
                    c1522_f.f869_A = true;
                    if (c1522_f.f908_q != null && _jy.this.f1552_b.f1566_b.mo1137_t() != null) {
                        _oj _ojVar = _jy.this.f1552_b.f1566_b.mo1137_t().f2277_t;
                        String str = C1616_b.this.f1559_d.f908_q.f1736_d;
                        _ojVar.getClass();
                        try {
                            synchronized (_ojVar.f2256_a) {
                                _ojVar.f2256_a.put("enBidPrice", str);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                PtgInteractionAd.AdInteractionListener adInteractionListener = _jy.this.f1552_b.f1567_c.f1569_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdShow();
                }
                if (!this.f1562_a) {
                    this.f1562_a = true;
                    _om _omVarM1056_a = _om.m1056_a();
                    C1616_b c1616_b2 = C1616_b.this;
                    C1522_f c1522_f2 = c1616_b2.f1559_d;
                    AdSlot adSlot = _jy.this.f1552_b.f1566_b;
                    _lt _ltVar = _omVarM1056_a.f2282_b;
                    if (_ltVar != null) {
                        _ltVar.m905_a(c1522_f2);
                    } else {
                        _lt _ltVar2 = new _lt();
                        _omVarM1056_a.f2282_b = _ltVar2;
                        _ltVar2.m905_a(c1522_f2);
                    }
                }
                _jy.this.f1552_b.f1567_c.f1570_b = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
            public final void onRenderError(AdError adError) {
                Logger.m1203d("PtgInteractionAdLoader", "loadInteractionAd onRenderError");
                PtgInteractionAd.AdInteractionListener adInteractionListener = _jy.this.f1552_b.f1567_c.f1569_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onRenderError(adError);
                }
                _jy.this.f1552_b.f1567_c.f1570_b = null;
            }
        }

        /* JADX INFO: renamed from: cj.mobile._jy$_b$_b */
        public class _b implements PtgVideoAdListener {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ PtgVideoAdListener f1564_a;

            public _b(PtgVideoAdListener ptgVideoAdListener) {
                this.f1564_a = ptgVideoAdListener;
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public final void onVideoComplete() {
                PtgVideoAdListener ptgVideoAdListener = this.f1564_a;
                if (ptgVideoAdListener != null) {
                    ptgVideoAdListener.onVideoComplete();
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public final void onVideoError(int i, String str) {
                PtgVideoAdListener ptgVideoAdListener = this.f1564_a;
                if (ptgVideoAdListener != null) {
                    ptgVideoAdListener.onVideoError(i, str);
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public final void onVideoPause() {
                PtgVideoAdListener ptgVideoAdListener = this.f1564_a;
                if (ptgVideoAdListener != null) {
                    ptgVideoAdListener.onVideoPause();
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public final void onVideoProgressUpdate(long j, long j2) {
                PtgVideoAdListener ptgVideoAdListener = this.f1564_a;
                if (ptgVideoAdListener != null) {
                    ptgVideoAdListener.onVideoProgressUpdate(j, j2);
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public final void onVideoResume() {
                PtgVideoAdListener ptgVideoAdListener = this.f1564_a;
                if (ptgVideoAdListener != null) {
                    ptgVideoAdListener.onVideoResume();
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public final void onVideoStart() {
                PtgVideoAdListener ptgVideoAdListener = this.f1564_a;
                if (ptgVideoAdListener != null) {
                    ptgVideoAdListener.onVideoStart();
                }
            }
        }

        public C1616_b(C1522_f c1522_f, String str) {
            this.f1559_d = c1522_f;
            this.f1560_e = str;
            this.f1556_a = new _im(c1522_f, _jy.this.f1552_b.f1566_b);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
        public final void closureInterstitialAd() {
            PtgInteractionPortraitActivity.InterfaceC2064_d interfaceC2064_d;
            C1522_f c1522_f = this.f1559_d;
            int i = PtgInteractionPortraitActivity.f2733_f;
            if (c1522_f == null) {
                return;
            }
            try {
                _fg _fgVarM667_a = _fg.m667_a();
                String strValueOf = String.valueOf(c1522_f.hashCode());
                _fgVarM667_a.getClass();
                if (TextUtils.isEmpty(strValueOf) || (interfaceC2064_d = _fgVarM667_a.f992_f.get(strValueOf)) == null) {
                    return;
                }
                interfaceC2064_d.mo1242_a();
            } catch (Exception unused) {
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void destroy() {
            _fg.m667_a().m668_a(this.f1560_e);
            _jy.this.f1552_b.f1567_c.f1570_b = null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final InterfaceC1646_m getAdFilterAdapter() {
            return this.f1556_a;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getAdId() {
            C1687_p c1687_pM1002_a;
            if (TextUtils.isEmpty(this.f1557_b) && (c1687_pM1002_a = ((_nb) this.f1556_a).m1002_a()) != null) {
                this.f1557_b = c1687_pM1002_a.f2326_p;
            }
            return this.f1557_b;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
        public final NativeAdvertData getAdvertData() {
            return _i8.m777_a(7, false, this.f1559_d);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getConsumer() {
            return PtgApiProvider.providerName;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final long getEcpm() {
            if (this.f1559_d != null) {
                return r0.f904_m;
            }
            return 0L;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final int getInteractionType() {
            return 0;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
        public final Map<String, Object> getMediaExtraInfo() {
            return Collections.emptyMap();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isReady() {
            C1522_f c1522_f = this.f1559_d;
            return c1522_f != null && c1522_f.m655_s();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isResourceLoaded() {
            C1522_f c1522_f = this.f1559_d;
            return c1522_f != null && c1522_f.f878_J;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
            if (this.f1559_d == null || this.f1558_c) {
                return;
            }
            this.f1558_c = true;
            _om _omVarM1056_a = _om.m1056_a();
            C1522_f c1522_f = this.f1559_d;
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
            if (this.f1559_d == null || this.f1558_c) {
                return;
            }
            this.f1558_c = true;
            _om _omVarM1056_a = _om.m1056_a();
            C1522_f c1522_f = this.f1559_d;
            AdSlot adSlot = _jy.this.f1552_b.f1566_b;
            _lt _ltVar = _omVarM1056_a.f2282_b;
            if (_ltVar != null) {
                _ltVar.m910_b(c1522_f);
                return;
            }
            _lt _ltVar2 = new _lt();
            _omVarM1056_a.f2282_b = _ltVar2;
            _ltVar2.m910_b(c1522_f);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
            if (interfaceC1646_m != null) {
                this.f1556_a = interfaceC1646_m;
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
        public final void setAdInteractionListener(PtgInteractionAd.AdInteractionListener adInteractionListener) {
            _jy _jyVar = _jy.this;
            _jyVar.f1552_b.f1567_c.f1569_a = new _jx(_jyVar.f1551_a, adInteractionListener);
            _fg _fgVarM667_a = _fg.m667_a();
            String str = this.f1560_e;
            _a _aVar = new _a();
            _fgVarM667_a.getClass();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (_fgVarM667_a.f990_d.contains(str)) {
                _fgVarM667_a.f990_d.remove(str);
            }
            _fgVarM667_a.f990_d.put(str, _aVar);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
        public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
        public final void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
            _fg _fgVarM667_a = _fg.m667_a();
            String str = this.f1560_e;
            _b _bVar = new _b(ptgVideoAdListener);
            _fgVarM667_a.getClass();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (_fgVarM667_a.f991_e.contains(str)) {
                _fgVarM667_a.f991_e.remove(str);
            }
            _fgVarM667_a.f991_e.put(str, _bVar);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgInteractionAd
        public final void showInteractionAd(Activity activity) {
            String str;
            if (!this.f1559_d.m655_s()) {
                PtgInteractionAd.AdInteractionListener adInteractionListener = _jy.this.f1552_b.f1567_c.f1569_a;
                if (adInteractionListener != null) {
                    AdErrorImpl adErrorImpl = new AdErrorImpl();
                    adErrorImpl.f2472_c = PtgApiProvider.providerName;
                    adErrorImpl.f2473_d = 10016;
                    adErrorImpl.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_5;
                    adErrorImpl.f2470_a = 10016;
                    adErrorImpl.f2471_b = PtgErrorCode.SDK_RENDER_ERROR_5;
                    adInteractionListener.onRenderError(adErrorImpl);
                    return;
                }
                return;
            }
            C1522_f c1522_f = this.f1559_d;
            AdSlot adSlot = _jy.this.f1552_b.f1566_b;
            int i = PtgInteractionPortraitActivity.f2733_f;
            C2068_a c2068_a = new C2068_a(activity, c1522_f, adSlot);
            try {
                if (c1522_f == null) {
                    if (c1522_f != null) {
                        _fg.m667_a().m669_a(String.valueOf(c1522_f.hashCode()), "资源对象为空!");
                        _fg.m667_a().m668_a(String.valueOf(c1522_f.hashCode()));
                        return;
                    }
                    return;
                }
                if (c1522_f.m656_t()) {
                    _kv _kvVarM649_m = c1522_f.m649_m();
                    str = TextUtil.isNotEmpty(_kvVarM649_m.f1717_b) ? _kvVarM649_m.f1717_b : _kvVarM649_m.f1716_a;
                } else {
                    List<_jw> listM644_h = c1522_f.m644_h();
                    str = (listM644_h == null || listM644_h.isEmpty()) ? "" : listM644_h.get(0).f1547_a;
                }
                C2069_b c2069_b = new C2069_b(c1522_f, c2068_a);
                AtomicBoolean atomicBoolean = _ev.f853_a;
                if (TextUtil.isEmpty(str)) {
                    return;
                }
                C1976_d.m1230_b(new _ex(str, c2069_b));
            } catch (Exception e) {
                StringBuilder sbM779_a = _ib.m779_a("资源加载异常: ");
                sbM779_a.append(e.getMessage());
                String string = sbM779_a.toString();
                if (c2068_a.f2759_b != null) {
                    _fg.m667_a().m669_a(String.valueOf(c2068_a.f2759_b.hashCode()), string);
                    _fg.m667_a().m668_a(String.valueOf(c2068_a.f2759_b.hashCode()));
                }
            }
        }
    }

    public _jy(_jz _jzVar, C1691_r c1691_r) {
        this.f1552_b = _jzVar;
        this.f1551_a = c1691_r;
    }

    /* JADX INFO: renamed from: _a */
    public final void m833_a(C1522_f c1522_f, String str) {
        try {
            this.f1552_b.f1566_b.mo1118_c(c1522_f.f904_m);
            try {
                c1522_f.f915_x = C1973_a.m1213_a(String.valueOf(c1522_f.f904_m), _oa.m1014_a());
            } catch (Exception unused) {
                c1522_f.f915_x = "";
            }
            _ci _ciVarMo1127_i = this.f1552_b.f1566_b.mo1127_i();
            if (_ciVarMo1127_i != null) {
                _ciVarMo1127_i.f526_T = c1522_f.f903_l;
            }
            this.f1552_b.f1565_a.onInteractionAdLoad(new C1616_b(c1522_f, str));
        } catch (Exception unused2) {
            PtgAdNative.InteractionExpressAdListener interactionExpressAdListener = this.f1552_b.f1565_a;
            if (interactionExpressAdListener != null) {
                interactionExpressAdListener.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
            }
            this.f1552_b.f1567_c.f1570_b = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<C1522_f> list;
        C1691_r c1691_r = this.f1551_a;
        List<C1522_f> list2 = (c1691_r == null || (list = c1691_r.f2358_a) == null || list.isEmpty()) ? null : this.f1551_a.f2358_a;
        if (list2 == null) {
            this.f1552_b.f1565_a.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
            return;
        }
        C1522_f c1522_f = list2.get(0);
        String strValueOf = String.valueOf(c1522_f.hashCode());
        if (!_a9.m387_a()) {
            m833_a(c1522_f, strValueOf);
            return;
        }
        try {
            this.f1552_b.f1567_c.f1570_b = new ArbitraryAdapter();
            _jz _jzVar = this.f1552_b;
            _jzVar.f1567_c.f1570_b.setSts(_jzVar.f1566_b.mo1135_q());
            _jz _jzVar2 = this.f1552_b;
            _jzVar2.f1567_c.f1570_b.setKey(_jzVar2.f1566_b.mo1120_d());
            this.f1552_b.f1567_c.f1570_b.setReqId(c1522_f.f914_w);
            ArbitraryAdapter arbitraryAdapter = this.f1552_b.f1567_c.f1570_b;
            C1634_l c1634_l = c1522_f.f908_q;
            arbitraryAdapter.setAdLoaded(c1634_l != null ? c1634_l.f1733_a : 0L, c1522_f.f904_m, c1634_l != null ? c1634_l.f1735_c : 0L, c1634_l != null ? c1634_l.f1734_b : 0L);
            this.f1552_b.f1567_c.f1570_b.setAdLoadCallback(new C1615_a(c1522_f, strValueOf));
        } catch (Exception unused) {
            PtgAdNative.InteractionExpressAdListener interactionExpressAdListener = this.f1552_b.f1565_a;
            if (interactionExpressAdListener != null) {
                interactionExpressAdListener.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
            }
        }
    }
}
