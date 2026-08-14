package p007cj.mobile;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryAdapter;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _kn implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1691_r f1642_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _ko f1643_b;

    /* JADX INFO: renamed from: cj.mobile._kn$_a */
    public class C1623_a implements _ef {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ C1522_f f1644_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ List f1645_b;

        public C1623_a(C1522_f c1522_f, ArrayList arrayList) {
            this.f1644_a = c1522_f;
            this.f1645_b = arrayList;
        }

        @Override // p007cj.mobile._ef
        /* JADX INFO: renamed from: _a */
        public final void mo610_a(long j) {
            C1522_f c1522_f = this.f1644_a;
            c1522_f.f904_m = (int) j;
            _kn.this.m851_a(c1522_f, this.f1645_b);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._kn$_b */
    public class C1624_b implements PtgSplashAd {

        /* JADX INFO: renamed from: _a */
        public boolean f1647_a = false;

        /* JADX INFO: renamed from: _b */
        public boolean f1648_b = false;

        /* JADX INFO: renamed from: _c */
        public InterfaceC1646_m f1649_c;

        /* JADX INFO: renamed from: _d */
        public String f1650_d;

        /* JADX INFO: renamed from: _e */
        public final /* synthetic */ C1522_f f1651_e;

        /* JADX INFO: renamed from: _f */
        public final /* synthetic */ _kq f1652_f;

        /* JADX INFO: renamed from: _g */
        public final /* synthetic */ List f1653_g;

        /* JADX INFO: renamed from: cj.mobile._kn$_b$_a */
        public class _a implements PtgSplashAd.AdInteractionListener {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ PtgSplashAd.AdInteractionListener f1655_a;

            public _a(_km _kmVar) {
                this.f1655_a = _kmVar;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onAdClicked() {
                Logger.m1203d("PtgSplashAdManager", "onAdClicked ad on click");
                this.f1655_a.onAdClicked();
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onAdShow() {
                Logger.m1203d("PtgSplashAdManager", "onAdShow ad on show");
                C1624_b c1624_b = C1624_b.this;
                C1522_f c1522_f = c1624_b.f1651_e;
                c1522_f.f869_A = true;
                if (c1522_f.f908_q != null && _kn.this.f1643_b.f1658_b.mo1137_t() != null) {
                    _oj _ojVar = _kn.this.f1643_b.f1658_b.mo1137_t().f2277_t;
                    String str = C1624_b.this.f1651_e.f908_q.f1736_d;
                    _ojVar.getClass();
                    try {
                        synchronized (_ojVar.f2256_a) {
                            _ojVar.f2256_a.put("enBidPrice", str);
                        }
                    } catch (Exception unused) {
                    }
                }
                this.f1655_a.onAdShow();
                C1624_b c1624_b2 = C1624_b.this;
                if (!c1624_b2.f1647_a) {
                    c1624_b2.f1647_a = true;
                    _om _omVarM1056_a = _om.m1056_a();
                    C1624_b c1624_b3 = C1624_b.this;
                    C1522_f c1522_f2 = c1624_b3.f1651_e;
                    AdSlot adSlot = _kn.this.f1643_b.f1658_b;
                    _lt _ltVar = _omVarM1056_a.f2282_b;
                    if (_ltVar != null) {
                        _ltVar.m905_a(c1522_f2);
                    } else {
                        _lt _ltVar2 = new _lt();
                        _omVarM1056_a.f2282_b = _ltVar2;
                        _ltVar2.m905_a(c1522_f2);
                    }
                }
                _kn.this.f1643_b.f1660_d.f1661_a = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onAdSkip() {
                Logger.m1203d("PtgSplashAdManager", "onAdSkip ad on skip");
                this.f1655_a.onAdSkip();
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onAdTimeOver() {
                Logger.m1203d("PtgSplashAdManager", "onAdTimeOver ad on timeOver");
                this.f1655_a.onAdTimeOver();
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onDismiss(int i) {
                Logger.m1203d("PtgSplashAdManager", "onDismiss ad on onDismiss 关闭类型=" + i);
                this.f1655_a.onDismiss(i);
                _kn.this.f1643_b.f1660_d.f1661_a = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onRenderError(AdError adError) {
                Logger.m1203d("PtgSplashAdManager", "onRenderError ad on RenderError");
                this.f1655_a.onRenderError(adError);
                _kn.this.f1643_b.f1660_d.f1661_a = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onRenderSuccess() {
                Logger.m1203d("PtgSplashAdManager", "onAdTimeOver ad onRenderSuccess");
                this.f1655_a.onRenderSuccess();
            }
        }

        public C1624_b(C1522_f c1522_f, _kq _kqVar, List list) {
            this.f1651_e = c1522_f;
            this.f1652_f = _kqVar;
            this.f1653_g = list;
            this.f1649_c = new _im(c1522_f, _kn.this.f1643_b.f1658_b);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void destroy() {
            _np _npVar = this.f1652_f.f1662_a;
            if (_npVar != null) {
                _npVar.m1004_a();
            }
            _kn.this.f1643_b.f1660_d.f1661_a = null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final InterfaceC1646_m getAdFilterAdapter() {
            return this.f1649_c;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getAdId() {
            C1687_p c1687_pM1002_a;
            if (TextUtils.isEmpty(this.f1650_d) && (c1687_pM1002_a = ((_nb) this.f1649_c).m1002_a()) != null) {
                this.f1650_d = c1687_pM1002_a.f2326_p;
            }
            return this.f1650_d;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
        public final NativeAdvertData getAdvertData() {
            return this.f1652_f.getAdvertData();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getConsumer() {
            return PtgApiProvider.providerName;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final long getEcpm() {
            if (this.f1651_e != null) {
                return r0.f904_m;
            }
            return 0L;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final int getInteractionType() {
            this.f1652_f.m853_a(this.f1653_g);
            return this.f1652_f.getInteractionType();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isReady() {
            C1522_f c1522_f = this.f1651_e;
            return c1522_f != null && c1522_f.m655_s();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isResourceLoaded() {
            C1522_f c1522_f = this.f1651_e;
            return c1522_f != null && c1522_f.f878_J;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
        public final void load() {
            if (_kn.this.f1643_b.f1658_b.mo1104_a() != null) {
                _kn.this.f1643_b.f1658_b.mo1104_a().removeAllViews();
                _np _npVar = this.f1652_f.f1662_a;
                if (_npVar == null || _npVar.getParent() != null) {
                    return;
                }
                ViewGroup viewGroupMo1136_s = _kn.this.f1643_b.f1658_b.mo1136_s();
                if (viewGroupMo1136_s == null || viewGroupMo1136_s.getParent() == null) {
                    viewGroupMo1136_s = _kn.this.f1643_b.f1658_b.mo1104_a();
                }
                if (viewGroupMo1136_s != null) {
                    viewGroupMo1136_s.addView(this.f1652_f.f1662_a);
                }
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
            if (this.f1651_e == null || this.f1648_b) {
                return;
            }
            this.f1648_b = true;
            _om _omVarM1056_a = _om.m1056_a();
            C1522_f c1522_f = this.f1651_e;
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
            if (this.f1651_e == null || this.f1648_b) {
                return;
            }
            this.f1648_b = true;
            _om _omVarM1056_a = _om.m1056_a();
            C1522_f c1522_f = this.f1651_e;
            AdSlot adSlot = _kn.this.f1643_b.f1658_b;
            _lt _ltVar = _omVarM1056_a.f2282_b;
            if (_ltVar != null) {
                _ltVar.m910_b(c1522_f);
                return;
            }
            _lt _ltVar2 = new _lt();
            _omVarM1056_a.f2282_b = _ltVar2;
            _ltVar2.m910_b(c1522_f);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
        public final void preload() {
            this.f1652_f.preload();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
            if (interfaceC1646_m != null) {
                this.f1649_c = interfaceC1646_m;
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
        public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
            this.f1652_f.setDownloadListener(ptgAppDownloadListener);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
        public final void setSplashInteractionListener(PtgSplashAd.AdInteractionListener adInteractionListener) {
            this.f1652_f.setSplashInteractionListener(new _a(new _km(_kn.this.f1642_a, adInteractionListener)));
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
        public final void showAd(ViewGroup viewGroup) {
            if (_kn.this.f1643_b.f1658_b.mo1104_a() != null) {
                Logger.m1205e("SplashView showAd fail, slot already exists container.");
            } else if (viewGroup != null) {
                this.f1652_f.m853_a(this.f1653_g);
                this.f1652_f.showAd(viewGroup);
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
        public final void showAd(ViewGroup viewGroup, Activity activity) {
            if (_kn.this.f1643_b.f1658_b.mo1104_a() != null) {
                Logger.m1205e("SplashView showAd fail, slot already exists container.");
            } else if (viewGroup != null) {
                this.f1652_f.m853_a(this.f1653_g);
                this.f1652_f.showAd(viewGroup, activity);
            }
        }
    }

    public _kn(_ko _koVar, C1691_r c1691_r) {
        this.f1643_b = _koVar;
        this.f1642_a = c1691_r;
    }

    /* JADX INFO: renamed from: _a */
    public final void m851_a(C1522_f c1522_f, List<C1522_f> list) {
        try {
            this.f1643_b.f1658_b.mo1118_c(c1522_f.f904_m);
            try {
                c1522_f.f915_x = C1973_a.m1213_a(String.valueOf(c1522_f.f904_m), _oa.m1014_a());
            } catch (Exception unused) {
                c1522_f.f915_x = "";
            }
            _ci _ciVarMo1127_i = this.f1643_b.f1658_b.mo1127_i();
            if (_ciVarMo1127_i != null) {
                _ciVarMo1127_i.f526_T = c1522_f.f903_l;
            }
            _ko _koVar = this.f1643_b;
            _kq _kqVar = new _kq(_koVar.f1659_c, _koVar.f1657_a);
            _kqVar.f1663_b = c1522_f;
            _np _npVar = _kqVar.f1662_a;
            if (_npVar != null) {
                _npVar.setAdvertInfo(c1522_f);
            }
            AdSlot adSlot = this.f1643_b.f1658_b;
            _kqVar.f1664_c = adSlot;
            _np _npVar2 = _kqVar.f1662_a;
            if (_npVar2 != null) {
                _npVar2.setAdSlot(adSlot);
            }
            C1624_b c1624_b = new C1624_b(c1522_f, _kqVar, list);
            PtgAdNative.SplashAdListener splashAdListener = this.f1643_b.f1657_a;
            if (splashAdListener != null) {
                splashAdListener.onSplashAdLoad(c1624_b);
            }
            _ko _koVar2 = this.f1643_b;
            _kp _kpVar = _koVar2.f1660_d;
            AdSlot adSlot2 = _koVar2.f1658_b;
            _kpVar.getClass();
            if (adSlot2.mo1104_a() != null) {
                ViewGroup viewGroupMo1104_a = adSlot2.mo1104_a();
                if (viewGroupMo1104_a.getParent() != null) {
                    _kqVar.m853_a(list);
                    viewGroupMo1104_a.removeAllViews();
                    viewGroupMo1104_a.addView(_kqVar.f1662_a);
                }
            }
        } catch (Exception unused2) {
            PtgAdNative.SplashAdListener splashAdListener2 = this.f1643_b.f1657_a;
            if (splashAdListener2 != null) {
                splashAdListener2.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
            }
            this.f1643_b.f1660_d.f1661_a = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<C1522_f> list;
        ArrayList arrayList = new ArrayList();
        C1691_r c1691_r = this.f1642_a;
        if (c1691_r != null && (list = c1691_r.f2358_a) != null && !list.isEmpty()) {
            arrayList.addAll(this.f1642_a.f2358_a);
        }
        if (arrayList.isEmpty()) {
            PtgAdNative.SplashAdListener splashAdListener = this.f1643_b.f1657_a;
            if (splashAdListener != null) {
                splashAdListener.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
                return;
            }
            return;
        }
        C1522_f c1522_f = (C1522_f) arrayList.get(0);
        if (!_a9.m387_a()) {
            m851_a(c1522_f, arrayList);
            return;
        }
        try {
            this.f1643_b.f1660_d.f1661_a = new ArbitraryAdapter();
            _ko _koVar = this.f1643_b;
            _koVar.f1660_d.f1661_a.setSts(_koVar.f1658_b.mo1135_q());
            _ko _koVar2 = this.f1643_b;
            _koVar2.f1660_d.f1661_a.setKey(_koVar2.f1658_b.mo1120_d());
            this.f1643_b.f1660_d.f1661_a.setReqId(c1522_f.f914_w);
            ArbitraryAdapter arbitraryAdapter = this.f1643_b.f1660_d.f1661_a;
            C1634_l c1634_l = c1522_f.f908_q;
            arbitraryAdapter.setAdLoaded(c1634_l != null ? c1634_l.f1733_a : 0L, c1522_f.f904_m, c1634_l != null ? c1634_l.f1735_c : 0L, c1634_l != null ? c1634_l.f1734_b : 0L);
            this.f1643_b.f1660_d.f1661_a.setAdLoadCallback(new C1623_a(c1522_f, arrayList));
        } catch (Exception unused) {
            PtgAdNative.SplashAdListener splashAdListener2 = this.f1643_b.f1657_a;
            if (splashAdListener2 != null) {
                splashAdListener2.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
            }
        }
    }
}
