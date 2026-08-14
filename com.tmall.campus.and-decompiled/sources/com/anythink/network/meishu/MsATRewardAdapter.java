package com.anythink.network.meishu;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.p1175ad.reward.RewardAdEventListener;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoAd;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.meishu.sdk.core.utils.ResultBean;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class MsATRewardAdapter extends CustomRewardVideoAdapter {
    public static final String TAG = "MsATRewardAdapter";

    /* JADX INFO: renamed from: a */
    private RewardVideoLoader f19756a;

    /* JADX INFO: renamed from: b */
    private RewardVideoAd f19757b;

    /* JADX INFO: renamed from: c */
    private String f19758c;

    /* JADX INFO: renamed from: d */
    private int f19759d = 0;

    /* JADX INFO: renamed from: e */
    boolean f19760e = false;

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATRewardAdapter$a */
    public class C5463a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19761a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19762b;

        public C5463a(Context context, Map map) {
            this.f19761a = context;
            this.f19762b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            MsATRewardAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            MsATRewardAdapter.this.m16590a(this.f19761a, (Map<String, Object>) this.f19762b);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATRewardAdapter$b */
    public class C5464b implements RewardAdEventListener {
        public C5464b() {
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdError(AdErrorInfo adErrorInfo) {
            String str = MsATRewardAdapter.TAG;
            Objects.toString(adErrorInfo);
            MsATRewardAdapter.this.notifyATLoadFail(String.valueOf(adErrorInfo.getCode()), adErrorInfo.getMessage());
        }

        @Override // com.meishu.sdk.core.p1175ad.reward.RewardAdEventListener
        public void onReward(Map<String, Object> map) {
            String str = MsATRewardAdapter.TAG;
            Objects.toString(map);
            if (((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
            if (((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener.onReward();
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.reward.RewardAdEventListener
        public void onVideoCached(RewardVideoAd rewardVideoAd) {
            String str = MsATRewardAdapter.TAG;
            Objects.toString(rewardVideoAd);
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdReady(RewardVideoAd rewardVideoAd) {
            ResultBean data;
            String str = MsATRewardAdapter.TAG;
            Objects.toString(rewardVideoAd);
            if (rewardVideoAd == null) {
                MsATRewardAdapter.this.notifyATLoadFail("", "ms: onAdReady rewardVideoAd is empty");
                return;
            }
            MsATRewardAdapter.this.f19757b = rewardVideoAd;
            MsATRewardAdapter msATRewardAdapter = MsATRewardAdapter.this;
            if (!msATRewardAdapter.f19760e) {
                if (((ATBaseAdInternalAdapter) msATRewardAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) MsATRewardAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (msATRewardAdapter.mBiddingListener != null) {
                try {
                    data = msATRewardAdapter.f19757b.getData();
                } catch (Exception unused) {
                }
                double d = data != null ? Double.parseDouble(data.getEcpm()) : 0.0d;
                if (d <= 0.0d) {
                    MsATRewardAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + d));
                    return;
                }
                MsATBiddingNotice msATBiddingNotice = new MsATBiddingNotice(MsATRewardAdapter.this.f19757b);
                MsATRewardAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", msATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATRewardAdapter$c */
    public class C5465c implements InteractionListener {
        public C5465c() {
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClicked() {
            String str = MsATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClosed() {
            String str = MsATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdExposure() {
            String str = MsATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) MsATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return MsATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        RewardVideoLoader rewardVideoLoader = this.f19756a;
        if (rewardVideoLoader != null) {
            rewardVideoLoader.destroy();
            this.f19756a = null;
        }
        RewardVideoAd rewardVideoAd = this.f19757b;
        if (rewardVideoAd != null) {
            rewardVideoAd.setInteractionListener(null);
            this.f19757b.destroy();
            this.f19757b = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(4, MsATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return MsATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19758c;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return MsATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        RewardVideoAd rewardVideoAd = this.f19757b;
        return rewardVideoAd != null && rewardVideoAd.isAdValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19758c = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19759d = ATInitMediation.getIntFromMap(map, "video_muted", 0);
        Boolean bool = ATSDKGlobalSetting.isGlobalMute;
        if (bool != null) {
            this.f19759d = bool.booleanValue() ? 1 : 0;
        }
        if (TextUtils.isEmpty(this.f19758c) || context == null) {
            notifyATLoadFail("", "ms: unit_id or context is empty");
        } else if (!this.f19760e) {
            notifyATLoadFail("", "ms request must be bidding");
        } else {
            Context applicationContext = context.getApplicationContext();
            MsATInitManager.getInstance().initSDK(applicationContext, map, new C5463a(applicationContext, map));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        try {
            Objects.toString(this.f19757b);
            RewardVideoAd rewardVideoAd = this.f19757b;
            if (rewardVideoAd == null || !rewardVideoAd.isAdValid()) {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = this.mImpressionListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdPlayFailed("", "rewardedAd is null or is not ready");
                }
            } else {
                this.f19757b.setInteractionListener(new C5465c());
                this.f19757b.showAd(activity);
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
        this.f19760e = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16590a(Context context, Map<String, Object> map) {
        try {
            Thread.currentThread().getName();
            MsAdSlot.Builder channel = new MsAdSlot.Builder().setPid(this.f19758c).setChannel(MsATInitManager.CHANNEL);
            boolean z = true;
            if (this.f19759d != 1) {
                z = false;
            }
            RewardVideoLoader rewardVideoLoader = new RewardVideoLoader(context, channel.setVideoMute(z).build(), new C5464b());
            this.f19756a = rewardVideoLoader;
            rewardVideoLoader.loadAd();
        } catch (Throwable th) {
            notifyATLoadFail("", "ms startLoadAd exception:" + th.getMessage());
        }
    }
}
