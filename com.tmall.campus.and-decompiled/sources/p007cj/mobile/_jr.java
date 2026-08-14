package p007cj.mobile;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public final class _jr implements PtgRewardVideoAd {

    /* JADX INFO: renamed from: _a */
    public AdSlot f1537_a;

    /* JADX INFO: renamed from: _b */
    public PtgRewardVideoAd f1538_b;

    /* JADX INFO: renamed from: _c */
    public _ok f1539_c;

    /* JADX INFO: renamed from: cj.mobile._jr$_a */
    public class C1613_a implements PtgRewardVideoAd.RewardAdInteractionListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgRewardVideoAd.RewardAdInteractionListener f1540_a;

        public C1613_a(PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
            this.f1540_a = rewardAdInteractionListener;
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onAdClose() {
            this.f1540_a.onAdClose();
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onAdShow() {
            if (_jr.this.f1539_c.f2273_p) {
                _om.m1056_a().m1057_a(_jr.this.f1537_a.mo1127_i().m518_h(), "inAppImp", _jr.this.f1539_c, null);
                _jr.this.f1539_c.m1055_d();
                this.f1540_a.onAdShow();
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onAdVideoBarClick() {
            _jr _jrVar = _jr.this;
            _ok _okVar = _jrVar.f1539_c;
            if (_okVar != null) {
                _okVar.f2277_t.m1025_b(_jrVar.f1537_a.mo1138_u());
            }
            if (_jr.this.f1537_a.mo1124_f()) {
                _om.m1056_a().m1057_a(_jr.this.f1537_a.mo1127_i().m514_d(), "inAppClick", _jr.this.f1539_c, null);
            }
            if (!Boolean.parseBoolean(_jr.this.f1539_c.m1049_a())) {
                this.f1540_a.onAdVideoBarClick();
                return;
            }
            _ok _okVar2 = _jr.this.f1539_c;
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

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onRenderError(AdError adError) {
            AdSlot adSlot;
            _jr _jrVar = _jr.this;
            if (_jrVar.f1539_c != null && (adSlot = _jrVar.f1537_a) != null && adSlot.mo1127_i() != null) {
                _jr.this.f1539_c.m1051_a(adError);
                _om.m1056_a().m1057_a(_jr.this.f1537_a.mo1127_i().m517_g(), "inAppErr", _jr.this.f1539_c, null);
            }
            this.f1540_a.onRenderError(adError);
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onRewardVerify(boolean z, Bundle bundle) {
            AdSlot adSlot;
            _jr _jrVar = _jr.this;
            _ok _okVar = _jrVar.f1539_c;
            if (_okVar != null && _okVar.f2277_t != null && (adSlot = _jrVar.f1537_a) != null && adSlot.mo1127_i() != null && bundle != null) {
                _jr.this.f1539_c.f2277_t.m1023_a(Integer.valueOf(bundle.getInt("reward_type")), "reward_type");
                _om.m1056_a().m1057_a(_jr.this.f1537_a.mo1127_i().f514_H, "reward", _jr.this.f1539_c, null);
            }
            this.f1540_a.onRewardVerify(z, bundle);
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onSkippedVideo() {
            this.f1540_a.onSkippedVideo();
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onVideoComplete() {
            this.f1540_a.onVideoComplete();
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onVideoError(int i, String str) {
            AdSlot adSlot;
            _jr _jrVar = _jr.this;
            if (_jrVar.f1539_c != null && (adSlot = _jrVar.f1537_a) != null && adSlot.mo1127_i() != null) {
                _ok _okVar = _jr.this.f1539_c;
                AdErrorImpl adErrorImpl = new AdErrorImpl();
                adErrorImpl.f2470_a = i;
                adErrorImpl.f2471_b = str;
                _okVar.m1051_a(adErrorImpl);
                _om.m1056_a().m1057_a(_jr.this.f1537_a.mo1127_i().m517_g(), "inAppErr", _jr.this.f1539_c, null);
            }
            this.f1540_a.onVideoError(i, str);
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onVideoPause() {
            this.f1540_a.onVideoPause();
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onVideoProgressUpdate(long j, long j2) {
            this.f1540_a.onVideoProgressUpdate(j, j2);
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onVideoResume() {
            this.f1540_a.onVideoResume();
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
        public final void onVideoStart() {
            this.f1540_a.onVideoStart();
        }
    }

    public _jr(PtgRewardVideoAd ptgRewardVideoAd, AdSlot adSlot, _ok _okVar) {
        this.f1538_b = ptgRewardVideoAd;
        this.f1537_a = adSlot;
        this.f1539_c = _okVar;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void destroy() {
        this.f1538_b.destroy();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final InterfaceC1646_m getAdFilterAdapter() {
        return this.f1538_b.getAdFilterAdapter();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getAdId() {
        return this.f1538_b.getAdId();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
    public final NativeAdvertData getAdvertData() {
        return this.f1538_b.getAdvertData();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getConsumer() {
        return this.f1538_b.getConsumer();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final long getEcpm() {
        PtgRewardVideoAd ptgRewardVideoAd = this.f1538_b;
        if (ptgRewardVideoAd != null) {
            return ptgRewardVideoAd.getEcpm();
        }
        return 0L;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final int getInteractionType() {
        return this.f1538_b.getInteractionType();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
    public final Map<String, Object> getMediaExtraInfo() {
        return this.f1538_b.getMediaExtraInfo();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isReady() {
        return this.f1538_b.isReady();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isResourceLoaded() {
        return this.f1538_b.isResourceLoaded();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
        _ci _ciVarMo1127_i;
        AdSlot adSlot = this.f1537_a;
        if (adSlot != null && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f1537_a);
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(this.f1537_a.mo1128_j());
            _oj _ojVar = _okVar.f2277_t;
            if (_ojVar != null) {
                _ojVar.m1035_f(_ciVarMo1127_i.f529_c);
                _ojVar.m1033_e(_ciVarMo1127_i.m515_e());
                _ojVar.m1026_b(_ciVarMo1127_i.f534_h);
                _ojVar.m1022_a(_ciVarMo1127_i.f535_i);
                _ojVar.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _ojVar.m1045_n(this.f1537_a.getUserID());
                _ojVar.m1044_m(this.f1537_a.getPtgSlotID());
                _ojVar.m1028_c(_ciVarMo1127_i.f525_S);
                _ojVar.m1030_d(_ciVarMo1127_i.f531_e);
                if (adBidLossReason != null) {
                    _ojVar.m1031_d(adBidLossReason.getReason());
                }
            }
            _om.m1056_a().m1057_a(_ciVarMo1127_i.f515_I, "inAppBidLoss", _okVar, null);
        }
        PtgRewardVideoAd ptgRewardVideoAd = this.f1538_b;
        if (ptgRewardVideoAd != null) {
            ptgRewardVideoAd.notifyBidLoss(adBidLossReason);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidWin(double d, double d2) {
        _ci _ciVarMo1127_i;
        AdSlot adSlot = this.f1537_a;
        if (adSlot != null && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f1537_a);
            _okVar.f2272_o = _ciVarMo1127_i.f528_b;
            _okVar.m1050_a(this.f1537_a.mo1128_j());
            _oj _ojVar = _okVar.f2277_t;
            if (_ojVar != null) {
                _ojVar.m1035_f(_ciVarMo1127_i.f529_c);
                _ojVar.m1033_e(_ciVarMo1127_i.m515_e());
                _ojVar.m1026_b(_ciVarMo1127_i.f534_h);
                _ojVar.m1022_a(_ciVarMo1127_i.f535_i);
                _ojVar.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _ojVar.m1045_n(this.f1537_a.getUserID());
                _ojVar.m1044_m(this.f1537_a.getPtgSlotID());
                _ojVar.m1028_c(_ciVarMo1127_i.f525_S);
                _ojVar.m1030_d(_ciVarMo1127_i.f531_e);
                _ojVar.m1020_a(d);
                _ojVar.m1024_b(d2);
            }
            _om.m1056_a().m1057_a(_ciVarMo1127_i.f516_J, "inAppBidWin", _okVar, null);
        }
        PtgRewardVideoAd ptgRewardVideoAd = this.f1538_b;
        if (ptgRewardVideoAd != null) {
            ptgRewardVideoAd.notifyBidWin(d, d2);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
        this.f1538_b.setAdFilterAdapter(interfaceC1646_m);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
    public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
        this.f1538_b.setDownloadListener(ptgAppDownloadListener);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
    public final void setRewardAdInteractionListener(PtgRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.f1538_b.setRewardAdInteractionListener(new C1613_a(rewardAdInteractionListener));
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd
    public final void showRewardVideoAd(Activity activity) {
        this.f1538_b.showRewardVideoAd(activity);
    }
}
