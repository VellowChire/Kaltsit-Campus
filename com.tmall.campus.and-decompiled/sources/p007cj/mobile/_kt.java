package p007cj.mobile;

import android.content.Context;
import java.util.Map;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.C1948_b;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;

/* JADX INFO: loaded from: classes.dex */
public final class _kt implements PtgAdNative {

    /* JADX INFO: renamed from: _a */
    public PtgAdNative f1684_a;

    /* JADX INFO: renamed from: cj.mobile._kt$_a */
    public class C1626_a implements PtgAdNative.SplashAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _ok f1685_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _ci f1686_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ PtgAdNative.SplashAdListener f1687_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ AdSlot f1688_d;

        /* JADX INFO: renamed from: cj.mobile._kt$_a$_a */
        public class _a implements PtgSplashAd.AdInteractionListener {
            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onAdClicked() {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onAdShow() {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onAdSkip() {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onAdTimeOver() {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onDismiss(int i) {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onRenderError(AdError adError) {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
            public final void onRenderSuccess() {
            }
        }

        public C1626_a(_ok _okVar, _ci _ciVar, PtgAdNative.SplashAdListener splashAdListener, AdSlot adSlot) {
            this.f1685_a = _okVar;
            this.f1686_b = _ciVar;
            this.f1687_c = splashAdListener;
            this.f1688_d = adSlot;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            this.f1685_a.m1051_a(adError);
            this.f1685_a.f2277_t.m1034_f(0);
            if (adError.getErrorCode() != 10001) {
                _om.m1056_a().m1057_a(this.f1686_b.m517_g(), "inAppErr", this.f1685_a, null);
            }
            this.f1687_c.onError(adError);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
        public final void onSplashAdLoad(PtgSplashAd ptgSplashAd) {
            this.f1685_a.m1052_a(this.f1688_d);
            _kt.m865_a(_kt.this, ptgSplashAd.getAdFilterAdapter(), this.f1685_a);
            _pa.f2348_e.m1096_a(this.f1688_d, ptgSplashAd);
            this.f1685_a.f2277_t.m1026_b(this.f1686_b.f534_h);
            this.f1685_a.f2277_t.m1022_a(this.f1686_b.f535_i);
            this.f1685_a.m1054_c();
            boolean zM987_a = C1669_n.m987_a(ptgSplashAd.getAdFilterAdapter(), this.f1685_a);
            this.f1685_a.f2277_t.m1038_h(!zM987_a ? 1 : 0);
            _om.m1056_a().m1057_a(this.f1686_b.m512_b(), "inAppBidSuc", this.f1685_a, null);
            if (!zM987_a) {
                if (ptgSplashAd.getAdFilterAdapter() != null && ((_nb) ptgSplashAd.getAdFilterAdapter()).m1002_a() != null) {
                    _om.m1056_a().m1057_a(this.f1686_b.f513_G, "inAppFilter", this.f1685_a, ((_nb) ptgSplashAd.getAdFilterAdapter()).m1002_a().m1078_a().toString());
                }
                onError(new AdErrorImpl(10001, "the ad prohibits display", (Object) null));
                return;
            }
            if (!this.f1688_d.mo1141_x()) {
                _om.m1056_a().m1057_a(this.f1686_b.m510_a(), "bidSel", this.f1685_a, null);
            }
            _js _jsVar = new _js(ptgSplashAd, this.f1688_d, this.f1685_a);
            _jsVar.setSplashInteractionListener(new _a());
            this.f1687_c.onSplashAdLoad(_jsVar);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
        public final void onTimeout() {
            this.f1685_a.m1051_a(new AdErrorImpl(10004, "advert time out", (Object) null));
            this.f1685_a.f2277_t.m1034_f(0);
            _om.m1056_a().m1057_a(this.f1686_b.m517_g(), "inAppErr", this.f1685_a, null);
            this.f1687_c.onTimeout();
        }
    }

    /* JADX INFO: renamed from: cj.mobile._kt$_b */
    public class C1627_b implements PtgAdNative.NativeExpressAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _ok f1690_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _ci f1691_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ PtgAdNative.NativeExpressAdListener f1692_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ AdSlot f1693_d;

        public C1627_b(_ok _okVar, _ci _ciVar, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, AdSlot adSlot) {
            this.f1690_a = _okVar;
            this.f1691_b = _ciVar;
            this.f1692_c = nativeExpressAdListener;
            this.f1693_d = adSlot;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            this.f1690_a.m1051_a(adError);
            this.f1690_a.f2277_t.m1034_f(0);
            if (adError.getErrorCode() != 10001) {
                _om.m1056_a().m1057_a(this.f1691_b.m517_g(), "inAppErr", this.f1690_a, null);
            }
            this.f1692_c.onError(adError);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
        public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
            this.f1690_a.m1052_a(this.f1693_d);
            _kt.m865_a(_kt.this, ptgNativeExpressAd.getAdFilterAdapter(), this.f1690_a);
            this.f1690_a.f2277_t.m1026_b(this.f1691_b.f534_h);
            this.f1690_a.f2277_t.m1022_a(this.f1691_b.f535_i);
            this.f1690_a.m1054_c();
            boolean zM987_a = C1669_n.m987_a(ptgNativeExpressAd.getAdFilterAdapter(), this.f1690_a);
            this.f1690_a.f2277_t.m1038_h(!zM987_a ? 1 : 0);
            _om.m1056_a().m1057_a(this.f1691_b.m512_b(), "inAppBidSuc", this.f1690_a, null);
            if (!zM987_a) {
                if (ptgNativeExpressAd.getAdFilterAdapter() != null && ((_nb) ptgNativeExpressAd.getAdFilterAdapter()).m1002_a() != null) {
                    _om.m1056_a().m1057_a(this.f1691_b.f513_G, "inAppFilter", this.f1690_a, ((_nb) ptgNativeExpressAd.getAdFilterAdapter()).m1002_a().m1078_a().toString());
                }
                onError(new AdErrorImpl(10001, "the ad prohibits display", (Object) null));
                return;
            }
            if (!this.f1693_d.mo1141_x()) {
                _om.m1056_a().m1057_a(this.f1691_b.m510_a(), "bidSel", this.f1690_a, null);
            }
            _je _jeVar = new _je(ptgNativeExpressAd, this.f1693_d, this.f1690_a);
            _jeVar.setExpressInteractionListener(C1690_q.f2356_a);
            this.f1692_c.onNativeExpressAdLoad(_jeVar);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._kt$_c */
    public class C1628_c implements PtgAdNative.RewardVideoAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _ok f1695_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _ci f1696_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ PtgAdNative.RewardVideoAdListener f1697_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ AdSlot f1698_d;

        public C1628_c(_ok _okVar, _ci _ciVar, PtgAdNative.RewardVideoAdListener rewardVideoAdListener, AdSlot adSlot) {
            this.f1695_a = _okVar;
            this.f1696_b = _ciVar;
            this.f1697_c = rewardVideoAdListener;
            this.f1698_d = adSlot;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            this.f1695_a.m1051_a(adError);
            this.f1695_a.f2277_t.m1034_f(0);
            if (adError.getErrorCode() != 10001) {
                _om.m1056_a().m1057_a(this.f1696_b.m517_g(), "inAppErr", this.f1695_a, null);
            }
            this.f1697_c.onError(adError);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.RewardVideoAdListener
        public final void onRewardVideoAdLoad(PtgRewardVideoAd ptgRewardVideoAd) {
            this.f1695_a.m1052_a(this.f1698_d);
            _kt.m865_a(_kt.this, ptgRewardVideoAd.getAdFilterAdapter(), this.f1695_a);
            _pa.f2348_e.m1096_a(this.f1698_d, ptgRewardVideoAd);
            this.f1695_a.f2277_t.m1026_b(this.f1696_b.f534_h);
            this.f1695_a.f2277_t.m1022_a(this.f1696_b.f535_i);
            this.f1695_a.m1054_c();
            boolean zM987_a = C1669_n.m987_a(ptgRewardVideoAd.getAdFilterAdapter(), this.f1695_a);
            this.f1695_a.f2277_t.m1038_h(!zM987_a ? 1 : 0);
            _om.m1056_a().m1057_a(this.f1696_b.m512_b(), "inAppBidSuc", this.f1695_a, null);
            if (zM987_a) {
                if (!this.f1698_d.mo1141_x()) {
                    _om.m1056_a().m1057_a(this.f1696_b.m510_a(), "bidSel", this.f1695_a, null);
                }
                this.f1697_c.onRewardVideoAdLoad(new _jr(ptgRewardVideoAd, this.f1698_d, this.f1695_a));
                return;
            }
            if (ptgRewardVideoAd.getAdFilterAdapter() != null && ((_nb) ptgRewardVideoAd.getAdFilterAdapter()).m1002_a() != null) {
                _om.m1056_a().m1057_a(this.f1696_b.f513_G, "inAppFilter", this.f1695_a, ((_nb) ptgRewardVideoAd.getAdFilterAdapter()).m1002_a().m1078_a().toString());
            }
            onError(new AdErrorImpl(10001, "the ad prohibits display", (Object) null));
        }
    }

    /* JADX INFO: renamed from: cj.mobile._kt$_d */
    public class C1629_d implements PtgAdNative.NativeExpressAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _ok f1700_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _ci f1701_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ PtgAdNative.NativeExpressAdListener f1702_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ AdSlot f1703_d;

        public C1629_d(_ok _okVar, _ci _ciVar, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, AdSlot adSlot) {
            this.f1700_a = _okVar;
            this.f1701_b = _ciVar;
            this.f1702_c = nativeExpressAdListener;
            this.f1703_d = adSlot;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            this.f1700_a.m1051_a(adError);
            this.f1700_a.f2277_t.m1034_f(0);
            if (adError.getErrorCode() != 10001) {
                _om.m1056_a().m1057_a(this.f1701_b.m517_g(), "inAppErr", this.f1700_a, null);
            }
            this.f1702_c.onError(adError);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
        public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
            this.f1700_a.m1052_a(this.f1703_d);
            _kt.m865_a(_kt.this, ptgNativeExpressAd.getAdFilterAdapter(), this.f1700_a);
            _pa.f2348_e.m1096_a(this.f1703_d, ptgNativeExpressAd);
            this.f1700_a.f2277_t.m1026_b(this.f1701_b.f534_h);
            this.f1700_a.f2277_t.m1022_a(this.f1701_b.f535_i);
            this.f1700_a.m1054_c();
            boolean zM987_a = C1669_n.m987_a(ptgNativeExpressAd.getAdFilterAdapter(), this.f1700_a);
            this.f1700_a.f2277_t.m1038_h(!zM987_a ? 1 : 0);
            _om.m1056_a().m1057_a(this.f1701_b.m512_b(), "inAppBidSuc", this.f1700_a, null);
            if (!zM987_a) {
                if (ptgNativeExpressAd.getAdFilterAdapter() != null && ((_nb) ptgNativeExpressAd.getAdFilterAdapter()).m1002_a() != null) {
                    _om.m1056_a().m1057_a(this.f1701_b.f513_G, "inAppFilter", this.f1700_a, ((_nb) ptgNativeExpressAd.getAdFilterAdapter()).m1002_a().m1078_a().toString());
                }
                onError(new AdErrorImpl(10001, "the ad prohibits display", (Object) null));
                return;
            }
            if (!this.f1703_d.mo1141_x()) {
                _om.m1056_a().m1057_a(this.f1701_b.m510_a(), "bidSel", this.f1700_a, null);
            }
            _je _jeVar = new _je(ptgNativeExpressAd, this.f1703_d, this.f1700_a);
            _jeVar.setExpressInteractionListener(C1690_q.f2356_a);
            this.f1702_c.onNativeExpressAdLoad(_jeVar);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._kt$_e */
    public class C1630_e implements PtgAdNative.InteractionExpressAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _ok f1705_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _ci f1706_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ PtgAdNative.InteractionExpressAdListener f1707_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ AdSlot f1708_d;

        public C1630_e(_ok _okVar, _ci _ciVar, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener, AdSlot adSlot) {
            this.f1705_a = _okVar;
            this.f1706_b = _ciVar;
            this.f1707_c = interactionExpressAdListener;
            this.f1708_d = adSlot;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            this.f1705_a.m1051_a(adError);
            this.f1705_a.f2277_t.m1034_f(0);
            if (adError.getErrorCode() != 10001) {
                _om.m1056_a().m1057_a(this.f1706_b.m517_g(), "inAppErr", this.f1705_a, null);
            }
            this.f1707_c.onError(adError);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.InteractionExpressAdListener
        public final void onInteractionAdLoad(PtgInteractionAd ptgInteractionAd) {
            this.f1705_a.m1052_a(this.f1708_d);
            _kt.m865_a(_kt.this, ptgInteractionAd.getAdFilterAdapter(), this.f1705_a);
            _pa.f2348_e.m1096_a(this.f1708_d, ptgInteractionAd);
            this.f1705_a.f2277_t.m1026_b(this.f1706_b.f534_h);
            this.f1705_a.f2277_t.m1022_a(this.f1706_b.f535_i);
            this.f1705_a.m1054_c();
            boolean zM987_a = C1669_n.m987_a(ptgInteractionAd.getAdFilterAdapter(), this.f1705_a);
            this.f1705_a.f2277_t.m1038_h(!zM987_a ? 1 : 0);
            _om.m1056_a().m1057_a(this.f1706_b.m512_b(), "inAppBidSuc", this.f1705_a, null);
            if (!zM987_a) {
                if (ptgInteractionAd.getAdFilterAdapter() != null && ((_nb) ptgInteractionAd.getAdFilterAdapter()).m1002_a() != null) {
                    _om.m1056_a().m1057_a(this.f1706_b.f513_G, "inAppFilter", this.f1705_a, ((_nb) ptgInteractionAd.getAdFilterAdapter()).m1002_a().m1078_a().toString());
                }
                onError(new AdErrorImpl(10001, "the ad prohibits display", (Object) null));
                return;
            }
            if (!this.f1708_d.mo1141_x()) {
                _om.m1056_a().m1057_a(this.f1706_b.m510_a(), "bidSel", this.f1705_a, null);
            }
            _jd _jdVar = new _jd(ptgInteractionAd, this.f1708_d, this.f1705_a);
            _jdVar.setAdInteractionListener(C1690_q.f2357_b);
            this.f1707_c.onInteractionAdLoad(_jdVar);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._kt$_f */
    public class C1631_f implements PtgAdNative.NativeExpressAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _ok f1710_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _ci f1711_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ PtgAdNative.NativeExpressAdListener f1712_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ AdSlot f1713_d;

        public C1631_f(_ok _okVar, _ci _ciVar, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, AdSlot adSlot) {
            this.f1710_a = _okVar;
            this.f1711_b = _ciVar;
            this.f1712_c = nativeExpressAdListener;
            this.f1713_d = adSlot;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            this.f1710_a.m1051_a(adError);
            this.f1710_a.f2277_t.m1034_f(0);
            if (adError.getErrorCode() != 10001) {
                _om.m1056_a().m1057_a(this.f1711_b.m517_g(), "inAppErr", this.f1710_a, null);
            }
            this.f1712_c.onError(adError);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
        public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
            this.f1710_a.m1052_a(this.f1713_d);
            _kt.m865_a(_kt.this, ptgNativeExpressAd.getAdFilterAdapter(), this.f1710_a);
            _pa.f2348_e.m1096_a(this.f1713_d, ptgNativeExpressAd);
            this.f1710_a.f2277_t.m1026_b(this.f1711_b.f534_h);
            this.f1710_a.f2277_t.m1022_a(this.f1711_b.f535_i);
            this.f1710_a.m1054_c();
            boolean zM987_a = C1669_n.m987_a(ptgNativeExpressAd.getAdFilterAdapter(), this.f1710_a);
            this.f1710_a.f2277_t.m1038_h(!zM987_a ? 1 : 0);
            _om.m1056_a().m1057_a(this.f1711_b.m512_b(), "inAppBidSuc", this.f1710_a, null);
            if (!zM987_a) {
                if (ptgNativeExpressAd.getAdFilterAdapter() != null && ((_nb) ptgNativeExpressAd.getAdFilterAdapter()).m1002_a() != null) {
                    _om.m1056_a().m1057_a(this.f1711_b.f513_G, "inAppFilter", this.f1710_a, ((_nb) ptgNativeExpressAd.getAdFilterAdapter()).m1002_a().m1078_a().toString());
                }
                onError(new AdErrorImpl(10001, "the ad prohibits display", (Object) null));
                return;
            }
            if (!this.f1713_d.mo1141_x()) {
                _om.m1056_a().m1057_a(this.f1711_b.m510_a(), "bidSel", this.f1710_a, null);
            }
            _je _jeVar = new _je(ptgNativeExpressAd, this.f1713_d, this.f1710_a);
            _jeVar.setExpressInteractionListener(C1690_q.f2356_a);
            this.f1712_c.onNativeExpressAdLoad(_jeVar);
        }
    }

    public _kt(C1948_b c1948_b) {
        this.f1684_a = c1948_b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: _a */
    public static void m865_a(_kt _ktVar, InterfaceC1646_m interfaceC1646_m, _ok _okVar) {
        _ktVar.getClass();
        if (interfaceC1646_m != null) {
            T t = ((_im) interfaceC1646_m).f2100_a;
            Map<String, String> map = t != 0 ? ((C1522_f) t).f911_t : null;
            synchronized (_okVar.f2276_s) {
                if (map != null) {
                    try {
                        _okVar.f2276_s.clear();
                        _okVar.f2276_s.putAll(map);
                    } finally {
                    }
                }
            }
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getBiddingToken(AdSlot adSlot, int i) {
        return "";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getName() {
        PtgAdNative ptgAdNative = this.f1684_a;
        return ptgAdNative == null ? "null" : ptgAdNative.getName();
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void init(Context context) {
        PtgAdNative ptgAdNative = this.f1684_a;
        if (ptgAdNative == null) {
            return;
        }
        ptgAdNative.init(context);
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadBannerExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (this.f1684_a == null) {
            _c4.m488_a(10013, "可用SDK为空，请确认分发策略配置，以及是否引用该模块", null, nativeExpressAdListener);
            return;
        }
        ActionTrackManager.m1198_a().m1201_b();
        _ci _ciVarMo1127_i = adSlot.mo1127_i();
        if (_ciVarMo1127_i == null) {
            _c4.m488_a(10019, "内部错误，无分发策略", null, nativeExpressAdListener);
            return;
        }
        adSlot.setCodeID(_ciVarMo1127_i.m515_e());
        adSlot.mo1106_a(5);
        _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), adSlot);
        C1629_d c1629_d = new C1629_d(_okVar, _ciVarMo1127_i, nativeExpressAdListener, adSlot);
        try {
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(adSlot.mo1128_j());
            _okVar.f2277_t.m1040_i(PtgAdSdk.getConfig().getMediaId());
            _okVar.f2277_t.m1045_n(adSlot.getUserID());
            _okVar.f2277_t.m1044_m(adSlot.getPtgSlotID());
            _okVar.f2277_t.m1033_e(_ciVarMo1127_i.m515_e());
            _okVar.f2277_t.m1035_f(_ciVarMo1127_i.f529_c);
            _okVar.f2277_t.m1028_c(_ciVarMo1127_i.f525_S);
            _okVar.f2277_t.m1030_d(_ciVarMo1127_i.f531_e);
            m866_a(nativeExpressAdListener, adSlot, _okVar);
            _om.m1056_a().m1057_a(_ciVarMo1127_i.m513_c(), "inAppBid", _okVar, null);
            adSlot.mo1111_a(_okVar);
            this.f1684_a.loadBannerExpressAd(context, adSlot, c1629_d);
        } catch (Exception e) {
            c1629_d.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadDrawExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (this.f1684_a == null) {
            _c4.m488_a(10013, "可用SDK为空，请确认分发策略配置，以及是否引用该模块", null, nativeExpressAdListener);
            return;
        }
        ActionTrackManager.m1198_a().m1201_b();
        _ci _ciVarMo1127_i = adSlot.mo1127_i();
        if (_ciVarMo1127_i == null) {
            _c4.m488_a(10019, "内部错误，无分发策略", null, nativeExpressAdListener);
            return;
        }
        adSlot.setCodeID(_ciVarMo1127_i.m515_e());
        adSlot.mo1106_a(101);
        _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), adSlot);
        C1631_f c1631_f = new C1631_f(_okVar, _ciVarMo1127_i, nativeExpressAdListener, adSlot);
        try {
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(adSlot.mo1128_j());
            _okVar.f2277_t.m1040_i(PtgAdSdk.getConfig().getMediaId());
            _okVar.f2277_t.m1045_n(adSlot.getUserID());
            _okVar.f2277_t.m1044_m(adSlot.getPtgSlotID());
            _okVar.f2277_t.m1033_e(_ciVarMo1127_i.m515_e());
            _okVar.f2277_t.m1035_f(_ciVarMo1127_i.f529_c);
            _okVar.f2277_t.m1028_c(_ciVarMo1127_i.f525_S);
            _okVar.f2277_t.m1030_d(_ciVarMo1127_i.f531_e);
            m866_a(nativeExpressAdListener, adSlot, _okVar);
            _om.m1056_a().m1057_a(_ciVarMo1127_i.m513_c(), "inAppBid", _okVar, null);
            adSlot.mo1111_a(_okVar);
            this.f1684_a.loadDrawExpressAd(context, adSlot, c1631_f);
        } catch (Exception e) {
            c1631_f.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadInteractionExpressAd(Context context, AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        if (this.f1684_a == null) {
            interactionExpressAdListener.onError(new AdErrorImpl(10013, "可用SDK为空，请确认分发策略配置，以及是否引用该模块", (Object) null));
            return;
        }
        ActionTrackManager.m1198_a().m1201_b();
        _ci _ciVarMo1127_i = adSlot.mo1127_i();
        if (_ciVarMo1127_i == null) {
            interactionExpressAdListener.onError(new AdErrorImpl(10019, "内部错误，无分发策略", (Object) null));
            return;
        }
        adSlot.setCodeID(_ciVarMo1127_i.m515_e());
        adSlot.mo1106_a(7);
        _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), adSlot);
        C1630_e c1630_e = new C1630_e(_okVar, _ciVarMo1127_i, interactionExpressAdListener, adSlot);
        try {
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(adSlot.mo1128_j());
            _okVar.f2277_t.m1040_i(PtgAdSdk.getConfig().getMediaId());
            _okVar.f2277_t.m1045_n(adSlot.getUserID());
            _okVar.f2277_t.m1044_m(adSlot.getPtgSlotID());
            _okVar.f2277_t.m1033_e(_ciVarMo1127_i.m515_e());
            _okVar.f2277_t.m1035_f(_ciVarMo1127_i.f529_c);
            _okVar.f2277_t.m1028_c(_ciVarMo1127_i.f525_S);
            _okVar.f2277_t.m1030_d(_ciVarMo1127_i.f531_e);
            m866_a(interactionExpressAdListener, adSlot, _okVar);
            _om.m1056_a().m1057_a(_ciVarMo1127_i.m513_c(), "inAppBid", _okVar, null);
            adSlot.mo1111_a(_okVar);
            this.f1684_a.loadInteractionExpressAd(context, adSlot, c1630_e);
        } catch (Exception e) {
            c1630_e.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadNativeExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (this.f1684_a == null) {
            _c4.m488_a(10013, "可用SDK为空，请确认分发策略配置，以及是否引用该模块", null, nativeExpressAdListener);
            return;
        }
        ActionTrackManager.m1198_a().m1201_b();
        _ci _ciVarMo1127_i = adSlot.mo1127_i();
        if (_ciVarMo1127_i == null) {
            _c4.m488_a(10019, "内部错误，无分发策略", null, nativeExpressAdListener);
            return;
        }
        adSlot.setCodeID(_ciVarMo1127_i.m515_e());
        adSlot.mo1106_a(8);
        _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), adSlot);
        C1627_b c1627_b = new C1627_b(_okVar, _ciVarMo1127_i, nativeExpressAdListener, adSlot);
        try {
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(adSlot.mo1128_j());
            _okVar.f2277_t.m1040_i(PtgAdSdk.getConfig().getMediaId());
            _okVar.f2277_t.m1045_n(adSlot.getUserID());
            _okVar.f2277_t.m1044_m(adSlot.getPtgSlotID());
            _oj _ojVar = _okVar.f2277_t;
            boolean zIsSelfRender = adSlot.isSelfRender();
            _ojVar.getClass();
            try {
                synchronized (_ojVar.f2256_a) {
                    _ojVar.f2256_a.put("selfRender", zIsSelfRender);
                }
            } catch (Exception e) {
                Error error = _ojVar.f2257_b;
                if (error != null) {
                    error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
                }
            }
            _okVar.f2277_t.m1033_e(_ciVarMo1127_i.m515_e());
            _okVar.f2277_t.m1035_f(_ciVarMo1127_i.f529_c);
            _okVar.f2277_t.m1028_c(_ciVarMo1127_i.f525_S);
            _okVar.f2277_t.m1030_d(_ciVarMo1127_i.f531_e);
            m866_a(nativeExpressAdListener, adSlot, _okVar);
            _om.m1056_a().m1057_a(_ciVarMo1127_i.m513_c(), "inAppBid", _okVar, null);
            adSlot.mo1111_a(_okVar);
            this.f1684_a.loadNativeExpressAd(context, adSlot, c1627_b);
        } catch (Exception e2) {
            c1627_b.onError(new AdErrorImpl(10019, e2.getMessage(), (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadRewardVideoAd(Context context, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        if (this.f1684_a == null) {
            rewardVideoAdListener.onError(new AdErrorImpl(10013, "可用SDK为空，请确认分发策略配置，以及是否引用该模块", (Object) null));
            return;
        }
        ActionTrackManager.m1198_a().m1201_b();
        _ci _ciVarMo1127_i = adSlot.mo1127_i();
        if (_ciVarMo1127_i == null) {
            rewardVideoAdListener.onError(new AdErrorImpl(10019, "内部错误，无分发策略", (Object) null));
            return;
        }
        adSlot.setCodeID(_ciVarMo1127_i.m515_e());
        adSlot.mo1106_a(100);
        _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), adSlot);
        C1628_c c1628_c = new C1628_c(_okVar, _ciVarMo1127_i, rewardVideoAdListener, adSlot);
        try {
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(adSlot.mo1128_j());
            _okVar.f2277_t.m1040_i(PtgAdSdk.getConfig().getMediaId());
            _okVar.f2277_t.m1045_n(adSlot.getUserID());
            _okVar.f2277_t.m1044_m(adSlot.getPtgSlotID());
            _okVar.f2277_t.m1033_e(_ciVarMo1127_i.m515_e());
            _okVar.f2277_t.m1035_f(_ciVarMo1127_i.f529_c);
            _okVar.f2277_t.m1028_c(_ciVarMo1127_i.f525_S);
            _okVar.f2277_t.m1030_d(_ciVarMo1127_i.f531_e);
            m866_a(rewardVideoAdListener, adSlot, _okVar);
            _om.m1056_a().m1057_a(_ciVarMo1127_i.m513_c(), "inAppBid", _okVar, null);
            adSlot.mo1111_a(_okVar);
            this.f1684_a.loadRewardVideoAd(context, adSlot, c1628_c);
        } catch (Exception e) {
            c1628_c.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadSplashAd(Context context, AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener) {
        if (this.f1684_a == null) {
            splashAdListener.onError(new AdErrorImpl(10013, "可用SDK为空，请确认分发策略配置，以及是否引用该模块", (Object) null));
            return;
        }
        ActionTrackManager.m1198_a().m1201_b();
        _ci _ciVarMo1127_i = adSlot.mo1127_i();
        if (_ciVarMo1127_i == null) {
            splashAdListener.onError(new AdErrorImpl(10019, "内部错误，无分发策略", (Object) null));
            return;
        }
        adSlot.setCodeID(_ciVarMo1127_i.m515_e());
        adSlot.mo1106_a(6);
        _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), adSlot);
        C1626_a c1626_a = new C1626_a(_okVar, _ciVarMo1127_i, splashAdListener, adSlot);
        try {
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(adSlot.mo1128_j());
            _okVar.f2277_t.m1040_i(PtgAdSdk.getConfig().getMediaId());
            _okVar.f2277_t.m1045_n(adSlot.getUserID());
            _okVar.f2277_t.m1044_m(adSlot.getPtgSlotID());
            _okVar.f2277_t.m1033_e(_ciVarMo1127_i.m515_e());
            _okVar.f2277_t.m1035_f(_ciVarMo1127_i.f529_c);
            _okVar.f2277_t.m1028_c(_ciVarMo1127_i.f525_S);
            _okVar.f2277_t.m1030_d(_ciVarMo1127_i.f531_e);
            m866_a(splashAdListener, adSlot, _okVar);
            _om.m1056_a().m1057_a(_ciVarMo1127_i.m513_c(), "inAppBid", _okVar, null);
            adSlot.mo1111_a(_okVar);
            this.f1684_a.loadSplashAd(context, adSlot, c1626_a);
        } catch (Exception e) {
            c1626_a.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m866_a(Object obj, AdSlot adSlot, _ok _okVar) {
        if (obj instanceof _bg) {
            _bg _bgVar = (_bg) obj;
            _bgVar.f362_b = adSlot;
            _bgVar.f364_d = _okVar;
        }
    }
}
