package com.anythink.network.p221ks;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.rewardvideo.api.ATRewardRetryTaskManager;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.model.KSAdInfoData;
import com.mobile.auth.gatewayauth.Constant;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATRewardedVideoAdapter extends CustomRewardVideoAdapter {

    /* JADX INFO: renamed from: k */
    private static final String f19582k = "KSATRewardedVideoAdapter";

    /* JADX INFO: renamed from: a */
    long f19583a;

    /* JADX INFO: renamed from: b */
    int f19584b;

    /* JADX INFO: renamed from: d */
    boolean f19586d;

    /* JADX INFO: renamed from: e */
    String f19587e;

    /* JADX INFO: renamed from: f */
    double f19588f;

    /* JADX INFO: renamed from: g */
    KsRewardVideoAd f19589g;

    /* JADX INFO: renamed from: j */
    private Map<String, Object> f19592j;

    /* JADX INFO: renamed from: c */
    boolean f19585c = false;

    /* JADX INFO: renamed from: h */
    boolean f19590h = false;

    /* JADX INFO: renamed from: i */
    boolean f19591i = false;

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATRewardedVideoAdapter$a */
    public class C5424a implements KsRewardVideoAd.RewardAdInteractionListener {
        public C5424a() {
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onAdClicked() {
            if (((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onExtraRewardVerify(int i) {
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onPageDismiss() {
            KSATRewardedVideoAdapter kSATRewardedVideoAdapter = KSATRewardedVideoAdapter.this;
            if (kSATRewardedVideoAdapter.f19591i) {
                return;
            }
            kSATRewardedVideoAdapter.f19591i = true;
            if (((CustomRewardVideoAdapter) kSATRewardedVideoAdapter).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onRewardStepVerify(int i, int i2) {
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onRewardVerify(Map<String, Object> map) {
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onVideoPlayEnd() {
            if (((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onVideoPlayError(int i, int i2) {
            if (((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed(i + "", "");
            }
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onVideoPlayStart() {
            KSATRewardedVideoAdapter.this.m16442c();
            try {
                KSATInitManager.getInstance().m16376a(KSATRewardedVideoAdapter.this.getShowId(), new WeakReference(KSATRewardedVideoAdapter.this.f19589g));
            } catch (Throwable unused) {
            }
            if (((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onVideoSkipToEnd(long j) {
            ((ATBaseAdInternalAdapter) KSATRewardedVideoAdapter.this).mDismissType = 2;
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
        public void onRewardVerify() {
            KSATRewardedVideoAdapter.this.m16442c();
            if (((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) KSATRewardedVideoAdapter.this).mImpressionListener.onReward();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATRewardedVideoAdapter$b */
    public class C5425b implements MediationInitCallback {
        public C5425b() {
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            KSATRewardedVideoAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            KSATRewardedVideoAdapter.this.m16444d();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATRewardedVideoAdapter$c */
    public class C5426c implements KsLoadManager.RewardVideoAdListener {
        public C5426c() {
        }

        @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
        public void onError(int i, String str) {
            KSATRewardedVideoAdapter.this.notifyATLoadFail(i + "", str);
        }

        @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
        public void onRewardVideoAdLoad(List<KsRewardVideoAd> list) {
            double ecpm;
            KSATRewardedVideoAdapter.this.f19589g = (list == null || list.size() <= 0) ? null : list.get(0);
            KSATRewardedVideoAdapter kSATRewardedVideoAdapter = KSATRewardedVideoAdapter.this;
            if (kSATRewardedVideoAdapter.f19589g == null) {
                kSATRewardedVideoAdapter.notifyATLoadFail("", "KuaiShou: List<KsRewardVideoAd> is empty");
                return;
            }
            kSATRewardedVideoAdapter.m16440b();
            KSATRewardedVideoAdapter.this.f19592j = KSATInitManager.getInstance().m16373a(KSATRewardedVideoAdapter.this.f19589g.getMediaExtraInfo(), KSATRewardedVideoAdapter.this.f19592j);
            KSATRewardedVideoAdapter kSATRewardedVideoAdapter2 = KSATRewardedVideoAdapter.this;
            if (!kSATRewardedVideoAdapter2.f19590h) {
                if (((ATBaseAdInternalAdapter) kSATRewardedVideoAdapter2).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) KSATRewardedVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (kSATRewardedVideoAdapter2.mBiddingListener != null) {
                try {
                    ecpm = kSATRewardedVideoAdapter2.f19589g.getECPM();
                } catch (Throwable th) {
                    th.printStackTrace();
                    ecpm = 0.0d;
                }
                if (ecpm <= 0.0d) {
                    KSATRewardedVideoAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                KSATBiddingNotice kSATBiddingNotice = new KSATBiddingNotice(KSATRewardedVideoAdapter.this.f19589g);
                KSATRewardedVideoAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", kSATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
        public void onRewardVideoResult(List<KsRewardVideoAd> list) {
            if (((ATBaseAdInternalAdapter) KSATRewardedVideoAdapter.this).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) KSATRewardedVideoAdapter.this).mLoadListener.onAdDataLoaded();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATRewardedVideoAdapter$d */
    public class C5427d implements KsRewardVideoAd.KSAdRewardRetryTaskListener {
        public C5427d() {
        }

        @Override // com.kwad.sdk.api.KsRewardVideoAd.KSAdRewardRetryTaskListener
        public void onAdRewardRetryTaskNotify(KSAdInfoData kSAdInfoData) {
            try {
                ATRewardRetryTaskManager.getInstance().notifyATRewardRetryTask(KSATInfoReversion.convertFromKSAdInfoData(kSAdInfoData));
            } catch (Throwable unused) {
                String unused2 = KSATRewardedVideoAdapter.f19582k;
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return KSATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        KsRewardVideoAd ksRewardVideoAd = this.f19589g;
        if (ksRewardVideoAd != null) {
            ksRewardVideoAd.setRewardAdInteractionListener(null);
            this.f19589g = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19583a = ATInitMediation.getLongFromMap(map, "position_id");
        KSATInitManager.getInstance().m16375a(context, map, map2, aTBidRequestInfoListener, 1);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(3, KSATInterstitialAdapter.class);
        map.put(4, KSATSplashAdapter.class);
        map.put(0, KSATAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19592j;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return KSATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        try {
            return String.valueOf(this.f19583a);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return KSATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        KsRewardVideoAd ksRewardVideoAd = this.f19589g;
        return ksRewardVideoAd != null && ksRewardVideoAd.isAdEnable();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (m16438a(map, map2)) {
            KSATInitManager.getInstance().initSDK(context.getApplicationContext(), map, new C5425b());
        } else {
            notifyATLoadFail("", "kuaishou app_id or position_id is empty.");
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        KsRewardVideoAd ksRewardVideoAd = this.f19589g;
        if (ksRewardVideoAd == null || activity == null) {
            return;
        }
        try {
            ksRewardVideoAd.setRewardAdInteractionListener(new C5424a());
            KsVideoPlayConfig ksVideoPlayConfigBuild = new KsVideoPlayConfig.Builder().showLandscape(this.f19584b == 2).skipThirtySecond(this.f19585c).videoSoundEnable(this.f19586d).build();
            this.f19591i = false;
            this.f19589g.showRewardVideoAd(activity, ksVideoPlayConfigBuild);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19590h = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16440b() {
        KsRewardVideoAd ksRewardVideoAd = this.f19589g;
        if (ksRewardVideoAd != null) {
            try {
                ksRewardVideoAd.setRewardAdRetryTaskCallback(new C5427d());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m16442c() {
        Map<String, Object> mediaExtraInfo;
        Object obj;
        KsRewardVideoAd ksRewardVideoAd = this.f19589g;
        if (ksRewardVideoAd == null || (mediaExtraInfo = ksRewardVideoAd.getMediaExtraInfo()) == null || (obj = mediaExtraInfo.get(KSATConst.KS_LLS_ID)) == null) {
            return;
        }
        if (this.f19592j == null) {
            this.f19592j = new HashMap();
        }
        this.f19592j.put("third_trans_id", obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m16444d() {
        HashMap map = new HashMap();
        map.put("thirdUserId", this.mUserId);
        if (!TextUtils.isEmpty(this.mUserData) && this.mUserData.contains(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME)) {
            this.mUserData = this.mUserData.replace(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME, this.f19583a + "");
        }
        map.put("extraData", this.mUserData);
        KsScene.Builder builderRewardCallbackExtraData = new KsScene.Builder(this.f19583a).adNum(1).screenOrientation(this.f19584b == 2 ? 2 : 1).rewardCallbackExtraData(map);
        if (!TextUtils.isEmpty(this.f19587e)) {
            builderRewardCallbackExtraData.setBidResponseV2(this.f19587e);
        }
        KsAdSDK.getLoadManager().loadRewardVideoAd(builderRewardCallbackExtraData.build(), new C5426c());
    }

    /* JADX INFO: renamed from: a */
    private boolean m16438a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        String stringFromMap2 = ATInitMediation.getStringFromMap(map, "position_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(stringFromMap2)) {
            return false;
        }
        try {
            this.f19583a = Long.parseLong(stringFromMap2);
        } catch (NumberFormatException unused) {
        }
        if (map.containsKey(Constant.PROTOCOL_WEB_VIEW_ORIENTATION)) {
            this.f19584b = ATInitMediation.getIntFromMap(map, Constant.PROTOCOL_WEB_VIEW_ORIENTATION);
        }
        this.f19586d = true;
        if (map.containsKey("video_muted")) {
            this.f19586d = TextUtils.equals("0", ATInitMediation.getStringFromMap(map, "video_muted"));
        }
        if (ATSDKGlobalSetting.isGlobalMute != null) {
            this.f19586d = !r1.booleanValue();
        }
        if (map2.containsKey(KSATConst.REWARDEDVIDEO_SKIP_AFTER_THIRTY_SECOND)) {
            this.f19585c = ATInitMediation.getBooleanFromMap(map2, KSATConst.REWARDEDVIDEO_SKIP_AFTER_THIRTY_SECOND);
        }
        if (map.containsKey("anythink_gsp")) {
            this.f19588f = ATInitMediation.getDoubleFromMap(map, "anythink_gsp");
        }
        if (map.containsKey("payload")) {
            this.f19587e = KSATInitManager.getInstance().getPayloadInfo(ATInitMediation.getStringFromMap(map, "payload"), this.f19588f);
        }
        return true;
    }
}
