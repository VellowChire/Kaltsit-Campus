package com.octopus.p1218ad.topon;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.octopus.p1218ad.InterstitialAd;
import com.octopus.p1218ad.InterstitialAdListener;
import com.octopus.p1218ad.RewardItem;
import com.octopus.p1218ad.RewardVideoAd;
import com.octopus.p1218ad.RewardVideoAdListener;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class OctopusATRewardVideoAdapter extends CustomRewardVideoAdapter {
    private InterstitialAd mInterstitialAd;
    private RewardVideoAd mRewardVideoAd;
    private final String TAG = getClass().getSimpleName();
    private final int TYPE_INTER = 2;
    private final int TYPE_REWARD = 3;
    private String mSlotId = "";
    private int floorPrice = 0;
    private int mType = 3;

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        Log.i(this.TAG, "onAd startBiddingRequest");
        loadCustomNetworkAd(context.getApplicationContext(), map, map2);
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(final Context context, Map<String, Object> map, final Map<String, Object> map2) {
        Log.i(this.TAG, "onAd loadCustomNetworkAd");
        if (map.containsKey("slot_id")) {
            this.mSlotId = (String) map.get("slot_id");
        }
        try {
            String str = (String) map.get("floor_price");
            if (!TextUtils.isEmpty(str)) {
                this.floorPrice = Integer.parseInt(str);
            }
            String str2 = (String) map.get("type");
            if (!TextUtils.isEmpty(str2)) {
                this.mType = Integer.parseInt(str2);
            }
        } catch (Exception unused) {
            this.floorPrice = 0;
            this.mType = 3;
        }
        if (TextUtils.isEmpty(this.mSlotId)) {
            ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
            if (aTCustomLoadListener != null) {
                aTCustomLoadListener.onAdLoadError("80000", "SlotId is empty!");
            }
            ATBiddingListener aTBiddingListener = this.mBiddingListener;
            if (aTBiddingListener != null) {
                aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail("SlotId is empty!"), null);
                return;
            }
            return;
        }
        OctopusATInitManager.getInstance().initSDK(context.getApplicationContext(), map, new MediationInitCallback() { // from class: com.octopus.ad.topon.OctopusATRewardVideoAdapter.1
            @Override // com.anythink.core.api.MediationInitCallback
            public void onSuccess() {
                if (OctopusATRewardVideoAdapter.this.mType == 3) {
                    OctopusATRewardVideoAdapter.this.startLoad(context, map2);
                } else if (OctopusATRewardVideoAdapter.this.mType == 2) {
                    OctopusATRewardVideoAdapter.this.startLoadInter(context);
                } else {
                    ((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener.onAdLoadError("80000", "type not support");
                }
            }

            @Override // com.anythink.core.api.MediationInitCallback
            public void onFail(String str3) {
                if (((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener.onAdLoadError("80000", str3);
                }
                ATBiddingListener aTBiddingListener2 = OctopusATRewardVideoAdapter.this.mBiddingListener;
                if (aTBiddingListener2 != null) {
                    aTBiddingListener2.onC2SBiddingResultWithCache(ATBiddingResult.fail(str3), null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoad(Context context, Map<String, Object> map) {
        if (context == null) {
            return;
        }
        this.mRewardVideoAd = new RewardVideoAd(context, this.mSlotId, new RewardVideoAdListener() { // from class: com.octopus.ad.topon.OctopusATRewardVideoAdapter.2
            @Override // com.octopus.p1218ad.RewardVideoAdListener
            public void onRewarded(RewardItem rewardItem) {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onRewarded");
                if (((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onReward();
                }
            }

            @Override // com.octopus.p1218ad.RewardVideoAdListener
            public void onRewardVideoAdFailedToLoad(int i) {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onRewardVideoAdFailedToLoad:" + i);
                if (((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener.onAdLoadError(String.valueOf(i), "onRewardVideoAdFailedToLoad errorCode：" + i);
                }
                ATBiddingListener aTBiddingListener = OctopusATRewardVideoAdapter.this.mBiddingListener;
                if (aTBiddingListener != null) {
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail(String.valueOf(i)), null);
                }
            }

            @Override // com.octopus.p1218ad.RewardVideoAdListener
            public void onRewardVideoAdLoaded() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onRewardVideoAdLoaded");
                if (((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
                OctopusATRewardVideoAdapter octopusATRewardVideoAdapter = OctopusATRewardVideoAdapter.this;
                if (octopusATRewardVideoAdapter.mBiddingListener != null) {
                    double price = octopusATRewardVideoAdapter.mRewardVideoAd.getPrice();
                    if (price < OctopusATRewardVideoAdapter.this.floorPrice) {
                        Log.i(OctopusATRewardVideoAdapter.this.TAG, "drop ecpm:" + price + " floor: " + OctopusATRewardVideoAdapter.this.floorPrice);
                        OctopusATRewardVideoAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail("floor price"), null);
                        OctopusATRewardVideoAdapter.this.mRewardVideoAd.sendLossNotice(OctopusATRewardVideoAdapter.this.floorPrice, "1002", "CSJ");
                        return;
                    }
                    OctopusATRewardVideoAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(price, UUID.randomUUID().toString(), new OctopusBiddingNotice(OctopusATRewardVideoAdapter.this.mRewardVideoAd), ATAdConst.CURRENCY.RMB_CENT), null);
                }
            }

            @Override // com.octopus.p1218ad.RewardVideoAdListener
            public void onRewardVideoCached(boolean z) {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onRewardVideoCached");
            }

            @Override // com.octopus.p1218ad.RewardVideoAdListener
            public void onRewardVideoAdShown() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onRewardVideoAdShown");
                if (((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
                }
            }

            @Override // com.octopus.p1218ad.RewardVideoAdListener
            public void onRewardVideoAdClosed() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onRewardVideoAdClosed");
                if (((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
                }
            }

            @Override // com.octopus.p1218ad.RewardVideoAdListener
            public void onRewardVideoAdClicked() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onRewardVideoAdClicked");
                if (((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
                }
            }

            @Override // com.octopus.p1218ad.RewardVideoAdListener
            public void onRewardVideoAdComplete() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onRewardVideoAdComplete");
                if (((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
                }
            }
        });
        if (map != null && map.containsKey("user_id")) {
            this.mRewardVideoAd.setUserId(String.valueOf(map.get("user_id")));
        }
        if (map != null && map.containsKey(ATAdConst.KEY.USER_CUSTOM_DATA)) {
            this.mRewardVideoAd.setExtraData(String.valueOf(map.get(ATAdConst.KEY.USER_CUSTOM_DATA)));
        }
        this.mRewardVideoAd.openAdInNativeBrowser(true);
        this.mRewardVideoAd.loadAd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoadInter(Context context) {
        if (context == null) {
            return;
        }
        InterstitialAd interstitialAd = new InterstitialAd(context, this.mSlotId, new InterstitialAdListener() { // from class: com.octopus.ad.topon.OctopusATRewardVideoAdapter.3
            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdFailedToLoad(int i) {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onAdFailedToLoad");
                if (((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener.onAdLoadError(String.valueOf(i), "onAdFailedToLoad errorCode：" + i);
                }
                ATBiddingListener aTBiddingListener = OctopusATRewardVideoAdapter.this.mBiddingListener;
                if (aTBiddingListener != null) {
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail(String.valueOf(i)), null);
                }
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdLoaded() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onAdLoaded");
                if (((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) OctopusATRewardVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
                OctopusATRewardVideoAdapter octopusATRewardVideoAdapter = OctopusATRewardVideoAdapter.this;
                if (octopusATRewardVideoAdapter.mBiddingListener != null) {
                    double price = octopusATRewardVideoAdapter.mInterstitialAd.getPrice();
                    if (price < OctopusATRewardVideoAdapter.this.floorPrice) {
                        Log.i(OctopusATRewardVideoAdapter.this.TAG, "drop ecpm:" + price + " floor: " + OctopusATRewardVideoAdapter.this.floorPrice);
                        OctopusATRewardVideoAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail("floor price"), null);
                        OctopusATRewardVideoAdapter.this.mInterstitialAd.sendLossNotice(OctopusATRewardVideoAdapter.this.floorPrice, "1002", "CSJ");
                        return;
                    }
                    OctopusATRewardVideoAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(price, UUID.randomUUID().toString(), new OctopusBiddingNotice(OctopusATRewardVideoAdapter.this.mInterstitialAd), ATAdConst.CURRENCY.RMB_CENT), null);
                }
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdCacheLoaded(boolean z) {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onAdCacheLoaded");
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdShown() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onAdShown");
                if (((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
                }
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdClosed() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onAdClosed");
                if (((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onReward();
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
                }
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdClicked() {
                Log.i(OctopusATRewardVideoAdapter.this.TAG, "onAdClicked");
                if (((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OctopusATRewardVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
                }
            }
        });
        this.mInterstitialAd = interstitialAd;
        interstitialAd.openAdInNativeBrowser(true);
        this.mInterstitialAd.loadAd();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        int i = this.mType;
        if (i == 3) {
            RewardVideoAd rewardVideoAd = this.mRewardVideoAd;
            return rewardVideoAd != null && rewardVideoAd.isLoaded();
        }
        if (i != 2) {
            return false;
        }
        InterstitialAd interstitialAd = this.mInterstitialAd;
        return interstitialAd != null && interstitialAd.isLoaded();
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        InterstitialAd interstitialAd;
        RewardVideoAd rewardVideoAd;
        int i = this.mType;
        if (i == 3) {
            if (activity == null || (rewardVideoAd = this.mRewardVideoAd) == null || !rewardVideoAd.isLoaded()) {
                return;
            }
            this.mRewardVideoAd.show(activity);
            return;
        }
        if (i != 2 || activity == null || (interstitialAd = this.mInterstitialAd) == null || !interstitialAd.isLoaded()) {
            return;
        }
        this.mInterstitialAd.show(activity);
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return OctopusATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.mSlotId;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return OctopusATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        RewardVideoAd rewardVideoAd = this.mRewardVideoAd;
        if (rewardVideoAd != null) {
            rewardVideoAd.destroy();
            this.mRewardVideoAd = null;
        }
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.destroy();
            this.mInterstitialAd = null;
        }
    }
}
