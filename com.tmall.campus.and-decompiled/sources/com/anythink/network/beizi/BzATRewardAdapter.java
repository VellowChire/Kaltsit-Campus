package com.anythink.network.beizi;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener;
import com.beizi.fusion.RewardedVideoAd;
import com.beizi.fusion.RewardedVideoAdListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BzATRewardAdapter extends CustomRewardVideoAdapter {
    public static final String TAG = "BzATRewardAdapter";

    /* JADX INFO: renamed from: a */
    private String f19300a;

    /* JADX INFO: renamed from: b */
    private int f19301b = 1;

    /* JADX INFO: renamed from: c */
    private boolean f19302c = false;

    /* JADX INFO: renamed from: d */
    private RewardedVideoAd f19303d;

    /* JADX INFO: renamed from: e */
    private Map<String, Object> f19304e;

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATRewardAdapter$a */
    public class C5373a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19305a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19306b;

        public C5373a(Context context, Map map) {
            this.f19305a = context;
            this.f19306b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            BzATRewardAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            BzATRewardAdapter.this.m16167a(this.f19305a, (Map<String, Object>) this.f19306b);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATRewardAdapter$b */
    public class C5374b implements RewardedVideoAdListener {
        public C5374b() {
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewarded() {
            String str = BzATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener.onReward();
            }
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewardedVideoAdClosed() {
            String str = BzATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewardedVideoAdFailedToLoad(int i) {
            String str = BzATRewardAdapter.TAG;
            BzATRewardAdapter.this.notifyATLoadFail(String.valueOf(i), "i:" + i);
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewardedVideoAdLoaded() {
            String str = BzATRewardAdapter.TAG;
            Objects.toString(BzATRewardAdapter.this.f19303d);
            if (BzATRewardAdapter.this.f19303d == null) {
                BzATRewardAdapter.this.notifyATLoadFail("", "rewardVideoAd is null");
                return;
            }
            BzATRewardAdapter.this.f19304e = BzATInitManager.getInstance().m16138a(BzATRewardAdapter.this.f19303d.getCustomExtraJsonData(), BzATRewardAdapter.this.f19304e);
            if (!BzATRewardAdapter.this.f19302c) {
                if (((ATBaseAdInternalAdapter) BzATRewardAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) BzATRewardAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (BzATRewardAdapter.this.mBiddingListener != null) {
                BzATRewardAdapter.this.f19303d.getECPM();
                int ecpm = BzATRewardAdapter.this.f19303d.getECPM();
                if (ecpm <= 0) {
                    BzATRewardAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                BzATBiddingNotice bzATBiddingNotice = new BzATBiddingNotice(BzATRewardAdapter.this.f19303d);
                BzATRewardAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", bzATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewardedVideoAdShown() {
            String str = BzATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewardedVideoCacheSuccess() {
            String str = BzATRewardAdapter.TAG;
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewardedVideoClick() {
            String str = BzATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewardedVideoComplete() {
            String str = BzATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        @Override // com.beizi.fusion.RewardedVideoAdListener
        public void onRewardedVideoPlayError() {
            String str = BzATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) BzATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed("", "no message");
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return BzATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        RewardedVideoAd rewardedVideoAd = this.f19303d;
        if (rewardedVideoAd != null) {
            rewardedVideoAd.destroy();
            this.f19303d = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(4, BzATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19304e;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return BzATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19300a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return BzATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        RewardedVideoAd rewardedVideoAd = this.f19303d;
        return rewardedVideoAd != null && rewardedVideoAd.isLoaded();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19300a = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19301b = ATInitMediation.getIntFromMap(map, "template_type", 1);
        if (TextUtils.isEmpty(this.f19300a) || context == null) {
            notifyATLoadFail("", "beizi: unit_id or context is empty");
        } else {
            Context applicationContext = context.getApplicationContext();
            BzATInitManager.getInstance().initSDK(applicationContext, map, new C5373a(applicationContext, map));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        try {
            Objects.toString(this.f19303d);
            RewardedVideoAd rewardedVideoAd = this.f19303d;
            if (rewardedVideoAd == null || !rewardedVideoAd.isLoaded()) {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = this.mImpressionListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdPlayFailed("", "mRewardVideoAd is null or is not ready");
                }
            } else {
                this.f19303d.showAd(activity);
            }
        } catch (Throwable th) {
            CustomRewardedVideoEventListener customRewardedVideoEventListener2 = this.mImpressionListener;
            if (customRewardedVideoEventListener2 != null) {
                customRewardedVideoEventListener2.onRewardedVideoAdPlayFailed("", "mRewardVideoAd show exception:" + th.getMessage());
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19302c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16167a(Context context, Map<String, Object> map) {
        try {
            Thread.currentThread().getName();
            RewardedVideoAd rewardedVideoAd = new RewardedVideoAd(context, this.f19300a, new C5374b(), 10000L, this.f19301b);
            this.f19303d = rewardedVideoAd;
            rewardedVideoAd.loadAd();
        } catch (Throwable th) {
            notifyATLoadFail("", "beizi startLoadAd exception:" + th.getMessage());
        }
    }
}
