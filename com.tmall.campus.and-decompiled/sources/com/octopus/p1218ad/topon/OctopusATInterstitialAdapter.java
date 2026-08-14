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
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.octopus.p1218ad.InterstitialAd;
import com.octopus.p1218ad.InterstitialAdListener;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class OctopusATInterstitialAdapter extends CustomInterstitialAdapter {
    private boolean isClickBackClose;
    private InterstitialAd mInterstitialAd;
    private final String TAG = getClass().getSimpleName();
    private String mSlotId = "";
    private int floorPrice = 0;

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        Log.i(this.TAG, "onAd startBiddingRequest");
        loadCustomNetworkAd(context.getApplicationContext(), map, map2);
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(final Context context, Map<String, Object> map, Map<String, Object> map2) {
        Log.i(this.TAG, "onAd loadCustomNetworkAd");
        if (map.containsKey("slot_id")) {
            this.mSlotId = (String) map.get("slot_id");
        }
        try {
            String str = (String) map.get("floor_price");
            if (str != null && !str.isEmpty()) {
                this.floorPrice = Integer.parseInt(str);
            }
        } catch (Exception unused) {
            this.floorPrice = 0;
        }
        try {
            Object obj = map.get("click_back_close");
            if (obj != null) {
                this.isClickBackClose = ((Boolean) obj).booleanValue();
            }
        } catch (Exception unused2) {
            this.isClickBackClose = false;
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
        OctopusATInitManager.getInstance().initSDK(context.getApplicationContext(), map, new MediationInitCallback() { // from class: com.octopus.ad.topon.OctopusATInterstitialAdapter.1
            @Override // com.anythink.core.api.MediationInitCallback
            public void onSuccess() {
                OctopusATInterstitialAdapter.this.startLoad(context);
            }

            @Override // com.anythink.core.api.MediationInitCallback
            public void onFail(String str2) {
                if (((ATBaseAdInternalAdapter) OctopusATInterstitialAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) OctopusATInterstitialAdapter.this).mLoadListener.onAdLoadError("80000", str2);
                }
                ATBiddingListener aTBiddingListener2 = OctopusATInterstitialAdapter.this.mBiddingListener;
                if (aTBiddingListener2 != null) {
                    aTBiddingListener2.onC2SBiddingResultWithCache(ATBiddingResult.fail(str2), null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoad(Context context) {
        if (context == null) {
            return;
        }
        InterstitialAd interstitialAd = new InterstitialAd(context, this.mSlotId, new InterstitialAdListener() { // from class: com.octopus.ad.topon.OctopusATInterstitialAdapter.2
            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdFailedToLoad(int i) {
                Log.i(OctopusATInterstitialAdapter.this.TAG, "onAdFailedToLoad");
                if (((ATBaseAdInternalAdapter) OctopusATInterstitialAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) OctopusATInterstitialAdapter.this).mLoadListener.onAdLoadError(String.valueOf(i), "onAdFailedToLoad errorCode：" + i);
                }
                ATBiddingListener aTBiddingListener = OctopusATInterstitialAdapter.this.mBiddingListener;
                if (aTBiddingListener != null) {
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail(String.valueOf(i)), null);
                }
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdLoaded() {
                Log.i(OctopusATInterstitialAdapter.this.TAG, "onAdLoaded");
                if (((ATBaseAdInternalAdapter) OctopusATInterstitialAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) OctopusATInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
                OctopusATInterstitialAdapter octopusATInterstitialAdapter = OctopusATInterstitialAdapter.this;
                if (octopusATInterstitialAdapter.mBiddingListener != null) {
                    double price = octopusATInterstitialAdapter.mInterstitialAd.getPrice();
                    if (price < OctopusATInterstitialAdapter.this.floorPrice) {
                        Log.i(OctopusATInterstitialAdapter.this.TAG, "drop ecpm:" + price + " floor: " + OctopusATInterstitialAdapter.this.floorPrice);
                        OctopusATInterstitialAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail("floor price"), null);
                        OctopusATInterstitialAdapter.this.mInterstitialAd.sendLossNotice(OctopusATInterstitialAdapter.this.floorPrice, "1002", "CSJ");
                        return;
                    }
                    OctopusATInterstitialAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(price, UUID.randomUUID().toString(), new OctopusBiddingNotice(OctopusATInterstitialAdapter.this.mInterstitialAd), ATAdConst.CURRENCY.RMB_CENT), null);
                }
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdCacheLoaded(boolean z) {
                Log.i(OctopusATInterstitialAdapter.this.TAG, "onAdCacheLoaded");
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdShown() {
                Log.i(OctopusATInterstitialAdapter.this.TAG, "onAdShown");
                if (((CustomInterstitialAdapter) OctopusATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OctopusATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                }
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdClosed() {
                Log.i(OctopusATInterstitialAdapter.this.TAG, "onAdClosed");
                if (((CustomInterstitialAdapter) OctopusATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OctopusATInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
                }
            }

            @Override // com.octopus.p1218ad.InterstitialAdListener
            public void onAdClicked() {
                Log.i(OctopusATInterstitialAdapter.this.TAG, "onAdClicked");
                if (((CustomInterstitialAdapter) OctopusATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OctopusATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
                }
            }
        });
        this.mInterstitialAd = interstitialAd;
        interstitialAd.openAdInNativeBrowser(true);
        this.mInterstitialAd.setClickBackClose(this.isClickBackClose);
        this.mInterstitialAd.loadAd();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        InterstitialAd interstitialAd = this.mInterstitialAd;
        return interstitialAd != null && interstitialAd.isLoaded();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        InterstitialAd interstitialAd;
        if (activity == null || (interstitialAd = this.mInterstitialAd) == null || !interstitialAd.isLoaded()) {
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

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.destroy();
            this.mInterstitialAd = null;
        }
    }
}
