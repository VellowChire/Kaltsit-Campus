package com.anythink.network.lingye;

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
import java.util.Map;
import java.util.Objects;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATRewardAdapter extends CustomRewardVideoAdapter {
    public static final String TAG = "LyATRewardAdapter";

    /* JADX INFO: renamed from: a */
    private String f19678a;

    /* JADX INFO: renamed from: b */
    private boolean f19679b = false;

    /* JADX INFO: renamed from: c */
    private CJRewardVideo f19680c;

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATRewardAdapter$a */
    public class C5443a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19681a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19682b;

        public C5443a(Context context, Map map) {
            this.f19681a = context;
            this.f19682b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            LyATRewardAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            LyATRewardAdapter.this.m16524a(this.f19681a, this.f19682b);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATRewardAdapter$b */
    public class C5444b implements CJRewardListener {
        public C5444b() {
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onClick() {
            String str = LyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onClose() {
            String str = LyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onError(String str, String str2) {
            String str3 = LyATRewardAdapter.TAG;
            LyATRewardAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onLoad() {
            String str = LyATRewardAdapter.TAG;
            if (LyATRewardAdapter.this.f19680c == null) {
                LyATRewardAdapter.this.notifyATLoadFail("", "mRewardVideoAd is null");
                return;
            }
            if (!LyATRewardAdapter.this.f19679b) {
                if (((ATBaseAdInternalAdapter) LyATRewardAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LyATRewardAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (LyATRewardAdapter.this.mBiddingListener != null) {
                LyATRewardAdapter.this.f19680c.getEcpm();
                int ecpm = LyATRewardAdapter.this.f19680c.getEcpm();
                if (ecpm <= 0) {
                    LyATRewardAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                LyATBiddingNotice lyATBiddingNotice = new LyATBiddingNotice(LyATRewardAdapter.this.f19680c);
                LyATRewardAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", lyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onReward(String str) {
            String str2 = LyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener.onReward();
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onShow() {
            String str = LyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onVideoEnd() {
            String str = LyATRewardAdapter.TAG;
            if (((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) LyATRewardAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onVideoStart() {
            String str = LyATRewardAdapter.TAG;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return LyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        CJRewardVideo cJRewardVideo = this.f19680c;
        if (cJRewardVideo != null) {
            cJRewardVideo.destroy();
            this.f19680c = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return LyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19678a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return LyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        CJRewardVideo cJRewardVideo = this.f19680c;
        return cJRewardVideo != null && cJRewardVideo.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19678a = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap) || context == null) {
            notifyATLoadFail("", "lingye: unit_id or context is empty");
        } else {
            Context applicationContext = context.getApplicationContext();
            LyATInitManager.getInstance().initSDK(applicationContext, map, new C5443a(applicationContext, map));
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        try {
            Objects.toString(this.f19680c);
            CJRewardVideo cJRewardVideo = this.f19680c;
            if (cJRewardVideo == null || !cJRewardVideo.isValid()) {
                CustomRewardedVideoEventListener customRewardedVideoEventListener = this.mImpressionListener;
                if (customRewardedVideoEventListener != null) {
                    customRewardedVideoEventListener.onRewardedVideoAdPlayFailed("", "rewardedAd is null or is not ready");
                }
            } else {
                this.f19680c.showAd(activity);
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
        this.f19679b = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16524a(Context context, Map<String, Object> map) {
        try {
            Thread.currentThread().getName();
            CJRewardVideo cJRewardVideo = new CJRewardVideo();
            this.f19680c = cJRewardVideo;
            cJRewardVideo.setMainActivity(context).setIsPreLoad(false).setUserId(getUserId()).setExtend(this.mUserData).setListener(new C5444b());
            this.f19680c.loadAd(this.f19678a);
        } catch (Throwable th) {
            notifyATLoadFail("", "lingye startLoadAd exception:" + th.getMessage());
        }
    }
}
