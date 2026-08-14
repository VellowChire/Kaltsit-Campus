package com.anythink.network.octopus;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener;
import com.octopus.p1218ad.RewardItem;
import com.octopus.p1218ad.RewardVideoAd;
import com.octopus.p1218ad.RewardVideoAdListener;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATRewardAdapter extends CustomRewardVideoAdapter {
    public static final String TAG = "ZyATRewardAdapter";

    /* JADX INFO: renamed from: a */
    private String f19912a;

    /* JADX INFO: renamed from: b */
    private boolean f19913b = false;

    /* JADX INFO: renamed from: c */
    private RewardVideoAd f19914c;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATRewardAdapter$a */
    public class C5494a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19915a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19916b;

        public C5494a(Context context, Map map) {
            this.f19915a = context;
            this.f19916b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            ZyATRewardAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            ZyATRewardAdapter.this.m16717a(this.f19915a, this.f19916b);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATRewardAdapter$b */
    public class C5495b implements RewardVideoAdListener {
        public C5495b() {
        }

        @Override // com.octopus.p1218ad.RewardVideoAdListener
        public void onRewardVideoAdClicked() {
            String str = ZyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.octopus.p1218ad.RewardVideoAdListener
        public void onRewardVideoAdClosed() {
            String str = ZyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.octopus.p1218ad.RewardVideoAdListener
        public void onRewardVideoAdComplete() {
            String str = ZyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        @Override // com.octopus.p1218ad.RewardVideoAdListener
        public void onRewardVideoAdFailedToLoad(int i) {
            String str = ZyATRewardAdapter.TAG;
            ZyATRewardAdapter.this.notifyATLoadFail(String.valueOf(i), "i:" + i);
        }

        @Override // com.octopus.p1218ad.RewardVideoAdListener
        public void onRewardVideoAdLoaded() {
            String str = ZyATRewardAdapter.TAG;
            if (ZyATRewardAdapter.this.f19914c == null) {
                ZyATRewardAdapter.this.notifyATLoadFail("", "mRewardVideoAd is null");
                return;
            }
            if (!ZyATRewardAdapter.this.f19913b) {
                if (((ATBaseAdInternalAdapter) ZyATRewardAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) ZyATRewardAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (ZyATRewardAdapter.this.mBiddingListener != null) {
                ZyATRewardAdapter.this.f19914c.getPrice();
                int price = ZyATRewardAdapter.this.f19914c.getPrice();
                if (price <= 0) {
                    ZyATRewardAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + price));
                    return;
                }
                ZyATBiddingNotice zyATBiddingNotice = new ZyATBiddingNotice(ZyATRewardAdapter.this.f19914c);
                ZyATRewardAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(price, System.currentTimeMillis() + "", zyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.octopus.p1218ad.RewardVideoAdListener
        public void onRewardVideoAdShown() {
            String str = ZyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // com.octopus.p1218ad.RewardVideoAdListener
        public void onRewardVideoCached(boolean z) {
            String str = ZyATRewardAdapter.TAG;
        }

        @Override // com.octopus.p1218ad.RewardVideoAdListener
        public void onRewarded(RewardItem rewardItem) {
            String str = ZyATRewardAdapter.TAG;
            Objects.toString(rewardItem);
            if (((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) ZyATRewardAdapter.this).mImpressionListener.onReward();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return ZyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        RewardVideoAd rewardVideoAd = this.f19914c;
        if (rewardVideoAd != null) {
            rewardVideoAd.destroy();
            this.f19914c = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return ZyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19912a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return ZyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        RewardVideoAd rewardVideoAd = this.f19914c;
        return rewardVideoAd != null && rewardVideoAd.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19912a = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap) || context == null) {
            notifyATLoadFail("", "octopus: unit_id or context is empty");
        } else {
            Context applicationContext = context.getApplicationContext();
            ZyATInitManager.getInstance().initSDK(applicationContext, map, new C5494a(applicationContext, map));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        try {
            Objects.toString(this.f19914c);
            RewardVideoAd rewardVideoAd = this.f19914c;
            if (rewardVideoAd == null || !rewardVideoAd.isValid()) {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = this.mImpressionListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdPlayFailed("", "rewardedAd is null or is not ready");
                }
            } else {
                this.f19914c.show(activity);
            }
        } catch (Throwable th) {
            CustomRewardedVideoEventListener customRewardedVideoEventListener2 = this.mImpressionListener;
            if (customRewardedVideoEventListener2 != null) {
                customRewardedVideoEventListener2.onRewardedVideoAdPlayFailed("", "rewardedAd show exception:" + th.getMessage());
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19913b = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16717a(Context context, Map<String, Object> map) {
        try {
            Thread.currentThread().getName();
            RewardVideoAd rewardVideoAd = new RewardVideoAd(context, this.f19912a, new C5495b());
            this.f19914c = rewardVideoAd;
            rewardVideoAd.openAdInNativeBrowser(true);
            this.f19914c.loadAd();
        } catch (Throwable th) {
            notifyATLoadFail("", "octopus startLoadAd exception:" + th.getMessage());
        }
    }
}
