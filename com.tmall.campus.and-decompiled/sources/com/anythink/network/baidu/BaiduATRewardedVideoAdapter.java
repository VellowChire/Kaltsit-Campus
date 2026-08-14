package com.anythink.network.baidu;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.RewardVideoAd;
import com.baidu.mobads.sdk.api.RewardVideoRewardInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATRewardedVideoAdapter extends CustomRewardVideoAdapter {

    /* JADX INFO: renamed from: j */
    private static final String f19166j = "BaiduATRewardedVideoAdapter";

    /* JADX INFO: renamed from: a */
    RewardVideoAd f19167a;

    /* JADX INFO: renamed from: b */
    private String f19168b = "";

    /* JADX INFO: renamed from: c */
    private String f19169c = "";

    /* JADX INFO: renamed from: d */
    private double f19170d = 0.0d;

    /* JADX INFO: renamed from: e */
    boolean f19171e = false;

    /* JADX INFO: renamed from: f */
    boolean f19172f = false;

    /* JADX INFO: renamed from: g */
    boolean f19173g = false;

    /* JADX INFO: renamed from: h */
    private Map<String, Object> f19174h;

    /* JADX INFO: renamed from: i */
    private Map<String, Object> f19175i;

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATRewardedVideoAdapter$a */
    public class C5352a implements RewardVideoAd.RewardVideoAdListener {
        public C5352a() {
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdClick() {
            if (((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdClose(float f) {
            if (((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdFailed(String str) {
            String unused = BaiduATRewardedVideoAdapter.f19166j;
            BaiduATRewardedVideoAdapter.this.notifyATLoadFail("", str, new BaiduATBiddingNotice(BaiduATRewardedVideoAdapter.this.f19167a), ATAdConst.CURRENCY.RMB_CENT);
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdLoaded() {
            BaiduATRewardedVideoAdapter.this.m16055c();
            BaiduATRewardedVideoAdapter baiduATRewardedVideoAdapter = BaiduATRewardedVideoAdapter.this;
            if (baiduATRewardedVideoAdapter.f19173g) {
                baiduATRewardedVideoAdapter.f19172f = true;
            }
            BaiduATInitManager baiduATInitManager = BaiduATInitManager.getInstance();
            BaiduATRewardedVideoAdapter baiduATRewardedVideoAdapter2 = BaiduATRewardedVideoAdapter.this;
            baiduATInitManager.m15992a(baiduATRewardedVideoAdapter2.f19171e, baiduATRewardedVideoAdapter2.f19167a, ((ATBaseAdInternalAdapter) baiduATRewardedVideoAdapter2).mLoadListener, BaiduATRewardedVideoAdapter.this.mBiddingListener);
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdShow() {
            if (((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdSkip(float f) {
            ((ATBaseAdInternalAdapter) BaiduATRewardedVideoAdapter.this).mDismissType = 2;
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener
        public void onRewardVerify(boolean z, Map<String, Object> map) {
            BaiduATRewardedVideoAdapter.this.m16058d();
            String unused = BaiduATRewardedVideoAdapter.f19166j;
            Objects.toString(map);
            if (map != null) {
                if (BaiduATRewardedVideoAdapter.this.f19174h == null) {
                    BaiduATRewardedVideoAdapter.this.f19174h = new HashMap();
                }
                BaiduATRewardedVideoAdapter.this.f19174h.put(ATAdConst.REWARD_EXTRA.REWARD_INFO, map);
            }
            if (((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener != null) {
                if (z) {
                    ((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener.onReward();
                } else {
                    ((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener.onRewardFailed();
                }
            }
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onVideoDownloadFailed() {
            BaiduATRewardedVideoAdapter.this.notifyATLoadFail("", "BaiduRewardedVideo: onVideoDownloadFailed");
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onVideoDownloadSuccess() {
            BaiduATRewardedVideoAdapter.this.m16054b();
        }

        @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void playCompletion() {
            if (((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BaiduATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATRewardedVideoAdapter$b */
    public class C5353b implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19177a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19178b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19179c;

        public C5353b(Context context, Map map, Map map2) {
            this.f19177a = context;
            this.f19178b = map;
            this.f19179c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            if (((ATBaseAdInternalAdapter) BaiduATRewardedVideoAdapter.this).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) BaiduATRewardedVideoAdapter.this).mLoadListener.onAdLoadError("", str);
            }
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            try {
                BaiduATRewardedVideoAdapter.this.m16050a(this.f19177a, this.f19178b, this.f19179c);
            } catch (Throwable th) {
                th.printStackTrace();
                if (((ATBaseAdInternalAdapter) BaiduATRewardedVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) BaiduATRewardedVideoAdapter.this).mLoadListener.onAdLoadError("", "Baidu: init error, " + th.getMessage());
                }
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return BaiduATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        this.f19167a = null;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(4, BaiduATSplashAdapter.class);
        map.put(3, BaiduATInterstitialAdapter.class);
        map.put(0, BaiduATAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19174h;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return BaiduATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19168b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return BaiduATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        RewardVideoAd rewardVideoAd = this.f19167a;
        if (rewardVideoAd == null) {
            return false;
        }
        if (this.f19173g && this.f19172f) {
            return true;
        }
        return rewardVideoAd.isReady();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        m16052a(map);
        if (TextUtils.isEmpty(this.f19169c) || TextUtils.isEmpty(this.f19168b)) {
            notifyATLoadFail("", " app_id ,ad_place_id is empty.");
        } else {
            Context applicationContext = context.getApplicationContext();
            BaiduATInitManager.getInstance().initSDK(applicationContext, map, new C5353b(applicationContext, map, map2));
        }
    }

    public void setDismissType(int i) {
        this.mDismissType = i;
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        this.f19172f = false;
        try {
            Map<String, Object> map = this.f19175i;
            if (map != null) {
                Object obj = map.get(BaiduATConst.BD_REWARD_INFO);
                Objects.toString(obj);
                if (obj instanceof RewardVideoRewardInfo) {
                    this.f19167a.setRewardInfo((RewardVideoRewardInfo) obj);
                }
            }
            this.f19167a.show(activity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19171e = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16054b() {
        double d;
        m16058d();
        if (!this.f19171e) {
            ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
            if (aTCustomLoadListener != null) {
                aTCustomLoadListener.onAdCacheLoaded(new BaseAd[0]);
                return;
            }
            return;
        }
        if (this.mBiddingListener != null) {
            RewardVideoAd rewardVideoAd = this.f19167a;
            if (rewardVideoAd == null) {
                notifyATLoadFail("", "Baidu: RewardVideoAd had been destroyed.");
                return;
            }
            String pecpm = rewardVideoAd.getPECPM();
            if (this.f19174h == null) {
                this.f19174h = new HashMap();
            }
            this.f19174h.put(BaiduATConst.EN_P_KEY, pecpm);
            String eCPMLevel = this.f19167a.getECPMLevel();
            if (TextUtils.isEmpty(eCPMLevel)) {
                eCPMLevel = "0";
            }
            try {
                d = Double.parseDouble(eCPMLevel);
            } catch (Throwable th) {
                th.printStackTrace();
                d = 0.0d;
            }
            if (d <= 0.0d) {
                notifyATLoadFail("", "Price is less than or equal to 0. Price: " + d);
                return;
            }
            ATBiddingResult aTBiddingResultSuccess = ATBiddingResult.success(d, System.currentTimeMillis() + "", new BaiduATBiddingNotice(this.f19167a), ATAdConst.CURRENCY.RMB_CENT);
            aTBiddingResultSuccess.setExtra(pecpm);
            this.mBiddingListener.onC2SBiddingResultWithCache(aTBiddingResultSuccess, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m16055c() {
        RewardVideoAd rewardVideoAd = this.f19167a;
        if (rewardVideoAd != null) {
            this.f19174h = BaiduATInitManager.getInstance().m15989a(rewardVideoAd.getAdDataForKey("request_id"), this.f19174h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m16058d() {
        Object adDataForKey;
        RewardVideoAd rewardVideoAd = this.f19167a;
        if (rewardVideoAd == null || (adDataForKey = rewardVideoAd.getAdDataForKey("request_id")) == null) {
            return;
        }
        if (this.f19174h == null) {
            this.f19174h = new HashMap();
        }
        this.f19174h.put("third_trans_id", adDataForKey.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16050a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19175i = map2;
        this.f19167a = new RewardVideoAd(context.getApplicationContext(), this.f19168b, new C5352a());
        if (this.f19171e && this.f19170d > 0.0d) {
            if (ATSDK.isNetworkLogDebug()) {
                Log.i("BaiduATRewardedVideo", "setBidFloor:" + ((int) this.f19170d));
            }
            this.f19167a.setBidFloor((int) this.f19170d);
        }
        if (!TextUtils.isEmpty(this.mUserId)) {
            this.f19167a.setUserId(this.mUserId);
        }
        if (!TextUtils.isEmpty(this.mUserData)) {
            if (this.mUserData.contains(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME)) {
                this.mUserData = this.mUserData.replace(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME, this.f19168b);
            }
            this.f19167a.setExtraInfo(this.mUserData);
        }
        RequestParameters.Builder builder = new RequestParameters.Builder();
        BaiduATInitManager.getInstance().m15990a(this.f19168b, builder, map, map2);
        this.f19167a.setRequestParameters(builder.build());
        this.f19167a.setAppSid(BaiduATInitManager.getInstance().getApp_id());
        this.f19167a.load();
    }

    /* JADX INFO: renamed from: a */
    private void m16052a(Map<String, Object> map) {
        this.f19169c = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19168b = ATInitMediation.getStringFromMap(map, "ad_place_id");
        this.f19170d = ATInitMediation.getDoubleFromMap(map, "bid_floor");
        this.f19173g = ATInitMediation.getIntFromMap(map, "ad_s_reqf_mode") == 2;
    }
}
