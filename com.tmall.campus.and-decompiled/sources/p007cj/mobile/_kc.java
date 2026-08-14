package p007cj.mobile;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryAdapter;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.p012fw.activity.PtgRewardVideoLandscapeActivity;
import p007cj.mobile.p012fw.activity.PtgRewardVideoPortraitActivity;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _kc implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1691_r f1602_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _kd f1603_b;

    /* JADX INFO: renamed from: cj.mobile._kc$_a */
    public class C1620_a implements _ef {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ C1522_f f1604_a;

        public C1620_a(C1522_f c1522_f) {
            this.f1604_a = c1522_f;
        }

        @Override // p007cj.mobile._ef
        /* JADX INFO: renamed from: _a */
        public final void mo610_a(long j) {
            C1522_f c1522_f = this.f1604_a;
            c1522_f.f904_m = (int) j;
            _kc.this.m837_a(c1522_f);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._kc$_b */
    public class C1621_b implements PtgRewardVideoAd {

        /* JADX INFO: renamed from: _a */
        public InterfaceC1646_m f1606_a;

        /* JADX INFO: renamed from: _b */
        public String f1607_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ C1522_f f1608_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ String f1609_d;

        /* JADX INFO: renamed from: cj.mobile._kc$_b$_a */
        public class _a implements PtgRewardVideoAd.RewardAdInteractionListener {

            /* JADX INFO: renamed from: _a */
            public boolean f1611_a = false;

            /* JADX INFO: renamed from: _b */
            public final /* synthetic */ PtgRewardVideoAd.RewardAdInteractionListener f1612_b;

            public _a(PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
                this.f1612_b = rewardAdInteractionListener;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onAdClose() {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onAdClose();
                }
                _kc.this.f1603_b.f1616_c.f1621_c = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onAdShow() {
                C1621_b c1621_b = C1621_b.this;
                C1522_f c1522_f = c1621_b.f1608_c;
                if (c1522_f != null) {
                    c1522_f.f869_A = true;
                }
                _kc.this.f1603_b.f1614_a.mo1126_h();
                C1621_b c1621_b2 = C1621_b.this;
                if (c1621_b2.f1608_c.f908_q != null && _kc.this.f1603_b.f1614_a.mo1137_t() != null) {
                    _oj _ojVar = _kc.this.f1603_b.f1614_a.mo1137_t().f2277_t;
                    String str = C1621_b.this.f1608_c.f908_q.f1736_d;
                    _ojVar.getClass();
                    try {
                        synchronized (_ojVar.f2256_a) {
                            _ojVar.f2256_a.put("enBidPrice", str);
                        }
                    } catch (Exception unused) {
                    }
                }
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onAdShow();
                }
                if (!this.f1611_a) {
                    this.f1611_a = true;
                    _om _omVarM1056_a = _om.m1056_a();
                    C1621_b c1621_b3 = C1621_b.this;
                    C1522_f c1522_f2 = c1621_b3.f1608_c;
                    AdSlot adSlot = _kc.this.f1603_b.f1614_a;
                    _lt _ltVar = _omVarM1056_a.f2282_b;
                    if (_ltVar != null) {
                        _ltVar.m905_a(c1522_f2);
                    } else {
                        _lt _ltVar2 = new _lt();
                        _omVarM1056_a.f2282_b = _ltVar2;
                        _ltVar2.m905_a(c1522_f2);
                    }
                }
                _kc.this.f1603_b.f1616_c.f1621_c = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onAdVideoBarClick() {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onAdVideoBarClick();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onRenderError(AdError adError) {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onRenderError(adError);
                }
                _kc.this.f1603_b.f1616_c.f1621_c = null;
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onRewardVerify(boolean z, Bundle bundle) {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onRewardVerify(z, bundle);
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onSkippedVideo() {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onSkippedVideo();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onVideoComplete() {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onVideoComplete();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onVideoError(int i, String str) {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onVideoError(i, str);
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onVideoPause() {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onVideoPause();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onVideoProgressUpdate(long j, long j2) {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onVideoProgressUpdate(j, j2);
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onVideoResume() {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onVideoResume();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
            public final void onVideoStart() {
                PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.f1612_b;
                if (rewardAdInteractionListener != null) {
                    rewardAdInteractionListener.onVideoStart();
                }
            }
        }

        public C1621_b(C1522_f c1522_f, String str) {
            this.f1608_c = c1522_f;
            this.f1609_d = str;
            this.f1606_a = new _im(c1522_f, _kc.this.f1603_b.f1614_a);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void destroy() {
            _m1.m922_a().m929_b(this.f1609_d);
            _ke _keVar = _kc.this.f1603_b.f1616_c;
            if (_keVar.f1619_a != null) {
                _keVar.f1619_a = null;
            }
            _keVar.f1621_c = null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final InterfaceC1646_m getAdFilterAdapter() {
            return this.f1606_a;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getAdId() {
            _ok _okVarMo1137_t;
            if (TextUtils.isEmpty(this.f1607_b) && (_okVarMo1137_t = _kc.this.f1603_b.f1614_a.mo1137_t()) != null) {
                this.f1607_b = _okVarMo1137_t.f2265_h;
            }
            return this.f1607_b;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
        public final NativeAdvertData getAdvertData() {
            return _i8.m777_a(100, false, this.f1608_c);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final String getConsumer() {
            return PtgApiProvider.providerName;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final long getEcpm() {
            if (this.f1608_c != null) {
                return r0.f904_m;
            }
            return 0L;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final int getInteractionType() {
            return 0;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
        public final Map<String, Object> getMediaExtraInfo() {
            return null;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isReady() {
            C1522_f c1522_f = this.f1608_c;
            return c1522_f != null && c1522_f.m655_s();
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final boolean isResourceLoaded() {
            C1522_f c1522_f = this.f1608_c;
            return c1522_f != null && c1522_f.f878_J;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
            if (this.f1608_c != null) {
                _ke _keVar = _kc.this.f1603_b.f1616_c;
                if (_keVar.f1620_b) {
                    return;
                }
                _keVar.f1620_b = true;
                _om _omVarM1056_a = _om.m1056_a();
                C1522_f c1522_f = this.f1608_c;
                _lt _ltVar = _omVarM1056_a.f2282_b;
                if (_ltVar != null) {
                    _ltVar.m906_a(c1522_f, adBidLossReason);
                    return;
                }
                _lt _ltVar2 = new _lt();
                _omVarM1056_a.f2282_b = _ltVar2;
                _ltVar2.m906_a(c1522_f, adBidLossReason);
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void notifyBidWin(double d, double d2) {
            if (this.f1608_c != null) {
                _ke _keVar = _kc.this.f1603_b.f1616_c;
                if (_keVar.f1620_b) {
                    return;
                }
                _keVar.f1620_b = true;
                _om _omVarM1056_a = _om.m1056_a();
                C1522_f c1522_f = this.f1608_c;
                AdSlot adSlot = _kc.this.f1603_b.f1614_a;
                _lt _ltVar = _omVarM1056_a.f2282_b;
                if (_ltVar != null) {
                    _ltVar.m910_b(c1522_f);
                    return;
                }
                _lt _ltVar2 = new _lt();
                _omVarM1056_a.f2282_b = _ltVar2;
                _ltVar2.m910_b(c1522_f);
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
        public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
            if (interfaceC1646_m != null) {
                this.f1606_a = interfaceC1646_m;
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
        public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
            _m1 _m1VarM922_a = _m1.m922_a();
            String str = this.f1609_d;
            synchronized (_m1VarM922_a.f1857_d) {
                try {
                    List arrayList = (List) _m1VarM922_a.f1857_d.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        _m1VarM922_a.f1857_d.put(str, arrayList);
                    }
                    if (!arrayList.contains(ptgAppDownloadListener)) {
                        arrayList.add(ptgAppDownloadListener);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
        public final void setRewardAdInteractionListener(PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
            _m1 _m1VarM922_a = _m1.m922_a();
            String str = this.f1609_d;
            _a _aVar = new _a(rewardAdInteractionListener);
            if (str == null) {
                _m1VarM922_a.getClass();
                return;
            }
            synchronized (_m1VarM922_a.f1856_c) {
                try {
                    List arrayList = (List) _m1VarM922_a.f1856_c.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        _m1VarM922_a.f1856_c.put(str, arrayList);
                    }
                    if (!arrayList.contains(_aVar)) {
                        arrayList.add(_aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
        public final void showRewardVideoAd(Activity activity) {
            if (!this.f1608_c.m655_s()) {
                _m1 _m1VarM922_a = _m1.m922_a();
                String str = this.f1609_d;
                AdErrorImpl adErrorImpl = new AdErrorImpl();
                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                adErrorImpl.f2473_d = 10016;
                adErrorImpl.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_5;
                adErrorImpl.f2470_a = 10016;
                adErrorImpl.f2471_b = PtgErrorCode.SDK_RENDER_ERROR_5;
                _m1VarM922_a.m927_a(str, adErrorImpl);
                return;
            }
            C1522_f c1522_f = this.f1608_c;
            AdSlot adSlot = _kc.this.f1603_b.f1614_a;
            int i = PtgRewardVideoPortraitActivity.f2742_M;
            if (activity == null || c1522_f == null || adSlot == null) {
                return;
            }
            _f0 _f0Var = c1522_f.f873_E;
            int i2 = _f0Var != null ? _f0Var.f918_a : 0;
            _m1 _m1VarM922_a2 = _m1.m922_a();
            synchronized (_m1VarM922_a2.f1854_a) {
                _m1VarM922_a2.f1854_a.put(String.valueOf(c1522_f.hashCode()), c1522_f);
            }
            synchronized (_m1VarM922_a2.f1854_a) {
                _m1VarM922_a2.f1855_b.put(String.valueOf(c1522_f.hashCode()), adSlot);
            }
            Intent intent = i2 == 0 ? new Intent(activity, (Class<?>) PtgRewardVideoPortraitActivity.class) : new Intent(activity, (Class<?>) PtgRewardVideoLandscapeActivity.class);
            intent.putExtra("VIDEO_ADVERT_ID", String.valueOf(c1522_f.hashCode()));
            activity.startActivity(intent);
        }
    }

    public _kc(_kd _kdVar, C1691_r c1691_r) {
        this.f1603_b = _kdVar;
        this.f1602_a = c1691_r;
    }

    /* JADX INFO: renamed from: _a */
    public final void m837_a(C1522_f c1522_f) {
        try {
            this.f1603_b.f1614_a.mo1118_c(c1522_f.f904_m);
            try {
                c1522_f.f915_x = C1973_a.m1213_a(String.valueOf(c1522_f.f904_m), _oa.m1014_a());
            } catch (Exception unused) {
                c1522_f.f915_x = "";
            }
            _ci _ciVarMo1127_i = this.f1603_b.f1614_a.mo1127_i();
            if (_ciVarMo1127_i != null) {
                _ciVarMo1127_i.f526_T = c1522_f.f903_l;
            }
            C1621_b c1621_b = new C1621_b(c1522_f, String.valueOf(c1522_f.hashCode()));
            PtgAdNative.RewardVideoAdListener rewardVideoAdListener = this.f1603_b.f1616_c.f1619_a;
            if (rewardVideoAdListener != null) {
                rewardVideoAdListener.onRewardVideoAdLoad(c1621_b);
            }
        } catch (Exception unused2) {
            PtgAdNative.RewardVideoAdListener rewardVideoAdListener2 = this.f1603_b.f1616_c.f1619_a;
            if (rewardVideoAdListener2 != null) {
                rewardVideoAdListener2.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
            }
            this.f1603_b.f1616_c.f1621_c = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<C1522_f> list;
        C1691_r c1691_r = this.f1602_a;
        List<C1522_f> list2 = (c1691_r == null || (list = c1691_r.f2358_a) == null || list.isEmpty()) ? null : this.f1602_a.f2358_a;
        if (list2 == null) {
            PtgAdNative.RewardVideoAdListener rewardVideoAdListener = this.f1603_b.f1616_c.f1619_a;
            if (rewardVideoAdListener != null) {
                rewardVideoAdListener.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
                return;
            }
            return;
        }
        C1522_f c1522_f = list2.get(0);
        if (!_a9.m387_a()) {
            m837_a(c1522_f);
            return;
        }
        try {
            this.f1603_b.f1616_c.f1621_c = new ArbitraryAdapter();
            _kd _kdVar = this.f1603_b;
            _kdVar.f1616_c.f1621_c.setSts(_kdVar.f1614_a.mo1135_q());
            _kd _kdVar2 = this.f1603_b;
            _kdVar2.f1616_c.f1621_c.setKey(_kdVar2.f1614_a.mo1120_d());
            this.f1603_b.f1616_c.f1621_c.setReqId(c1522_f.f914_w);
            ArbitraryAdapter arbitraryAdapter = this.f1603_b.f1616_c.f1621_c;
            C1634_l c1634_l = c1522_f.f908_q;
            arbitraryAdapter.setAdLoaded(c1634_l != null ? c1634_l.f1733_a : 0L, c1522_f.f904_m, c1634_l != null ? c1634_l.f1735_c : 0L, c1634_l != null ? c1634_l.f1734_b : 0L);
            this.f1603_b.f1616_c.f1621_c.setAdLoadCallback(new C1620_a(c1522_f));
        } catch (Exception unused) {
            PtgAdNative.RewardVideoAdListener rewardVideoAdListener2 = this.f1603_b.f1615_b;
            if (rewardVideoAdListener2 != null) {
                rewardVideoAdListener2.onError(new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
            }
        }
    }
}
