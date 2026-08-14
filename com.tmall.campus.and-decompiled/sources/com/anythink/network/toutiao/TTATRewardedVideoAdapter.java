package com.anythink.network.toutiao;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.network.toutiao.TTATConst;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TTATRewardedVideoAdapter extends CustomRewardVideoAdapter {

    /* JADX INFO: renamed from: c */
    private TTRewardVideoAd f20145c;

    /* JADX INFO: renamed from: d */
    boolean f20146d;

    /* JADX INFO: renamed from: e */
    private Map<String, Object> f20147e;

    /* JADX INFO: renamed from: a */
    private final String f20143a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    String f20144b = "";

    /* JADX INFO: renamed from: f */
    String f20148f = "";

    /* JADX INFO: renamed from: g */
    boolean f20149g = false;

    /* JADX INFO: renamed from: h */
    TTAdNative.RewardVideoAdListener f20150h = new C5539a();

    /* JADX INFO: renamed from: i */
    TTRewardVideoAd.RewardAdInteractionListener f20151i = new C5540b();

    /* JADX INFO: renamed from: j */
    private boolean f20152j = false;

    /* JADX INFO: renamed from: k */
    TTAppDownloadListener f20153k = new C5543e();

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATRewardedVideoAdapter$a */
    public class C5539a implements TTAdNative.RewardVideoAdListener {
        public C5539a() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
        public void onError(int i, String str) {
            TTATRewardedVideoAdapter.this.notifyATLoadFail(String.valueOf(i), str);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
        public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
            TTATRewardedVideoAdapter.this.f20145c = tTRewardVideoAd;
            if (tTRewardVideoAd != null) {
                Map<String, Object> mediaExtraInfo = tTRewardVideoAd.getMediaExtraInfo();
                TTATRewardedVideoAdapter.this.f20147e = TTATInitManager.getInstance().m16872a(mediaExtraInfo, TTATRewardedVideoAdapter.this.f20147e);
            }
            TTATInitManager tTATInitManager = TTATInitManager.getInstance();
            TTATRewardedVideoAdapter tTATRewardedVideoAdapter = TTATRewardedVideoAdapter.this;
            tTATInitManager.notifyAdDataLoad(tTATRewardedVideoAdapter.f20149g, tTATRewardedVideoAdapter.f20147e, tTRewardVideoAd, ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mLoadListener, TTATRewardedVideoAdapter.this.mBiddingListener, new BaseAd[0]);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
        public void onRewardVideoCached() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
        public void onRewardVideoCached(TTRewardVideoAd tTRewardVideoAd) {
            TTATRewardedVideoAdapter.this.f20145c = tTRewardVideoAd;
            TTATRewardedVideoAdapter tTATRewardedVideoAdapter = TTATRewardedVideoAdapter.this;
            if (tTATRewardedVideoAdapter.f20149g) {
                try {
                    TTATInitManager.getInstance().m16876a(TTATRewardedVideoAdapter.this.f20147e, TTATRewardedVideoAdapter.this.f20145c, TTATRewardedVideoAdapter.this.mBiddingListener);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            try {
                if (((ATBaseAdInternalAdapter) tTATRewardedVideoAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATRewardedVideoAdapter$b */
    public class C5540b implements TTRewardVideoAd.RewardAdInteractionListener {
        public C5540b() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdClose() {
            if (((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdShow() {
            TTATRewardedVideoAdapter.this.f20147e = TTATInitManager.getInstance().m16871a(TTATRewardedVideoAdapter.this.f20145c, TTATRewardedVideoAdapter.this.f20147e);
            if (((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdVideoBarClick() {
            if (((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onRewardArrived(boolean z, int i, Bundle bundle) {
            Log.i(TTATRewardedVideoAdapter.this.f20143a, "onRewardArrived(), rewardVerify: " + z);
            TTATRewardedVideoAdapter.this.m16987a(z, i, bundle, false);
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onRewardVerify(boolean z, int i, String str, int i2, String str2) {
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onSkippedVideo() {
            ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDismissType = 2;
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onVideoComplete() {
            if (((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onVideoError() {
            if (((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) TTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed("", "Callback VideoError");
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATRewardedVideoAdapter$c */
    public class RunnableC5541c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f20156a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f20157b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f20158c;

        public RunnableC5541c(Context context, Map map, Map map2) {
            this.f20156a = context;
            this.f20157b = map;
            this.f20158c = map2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(this.f20156a);
            TTATCustomAdSlotBuilder tTATCustomAdSlotBuilder = new TTATCustomAdSlotBuilder(TTATRewardedVideoAdapter.this.f20144b, this.f20157b, this.f20158c);
            try {
                tTATCustomAdSlotBuilder.setExpressViewAcceptedSize(TTATRewardedVideoAdapter.m16990b(this.f20156a, this.f20156a.getResources().getDisplayMetrics().widthPixels), TTATRewardedVideoAdapter.m16990b(this.f20156a, this.f20156a.getResources().getDisplayMetrics().heightPixels));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            Map map = this.f20158c;
            if (map != null) {
                try {
                    tTATCustomAdSlotBuilder.setSupportDeepLink(((Boolean) map.get(ATAdConst.KEY.AD_IS_SUPPORT_DEEP_LINK)).booleanValue());
                } catch (Exception unused) {
                }
                try {
                    int i = Integer.parseInt(this.f20158c.get(ATAdConst.KEY.AD_ORIENTATION).toString());
                    if (i == 1) {
                        tTATCustomAdSlotBuilder.setOrientation(1);
                    } else if (i == 2) {
                        tTATCustomAdSlotBuilder.setOrientation(2);
                    }
                } catch (Exception unused2) {
                }
            }
            if (!TextUtils.isEmpty(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mUserId)) {
                tTATCustomAdSlotBuilder.setUserID(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mUserId);
            }
            if (!TextUtils.isEmpty(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mUserData)) {
                if (((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mUserData.contains(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME)) {
                    TTATRewardedVideoAdapter tTATRewardedVideoAdapter = TTATRewardedVideoAdapter.this;
                    ((ATBaseAdInternalAdapter) tTATRewardedVideoAdapter).mUserData = ((ATBaseAdInternalAdapter) tTATRewardedVideoAdapter).mUserData.replace(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME, TTATRewardedVideoAdapter.this.f20144b);
                }
                tTATCustomAdSlotBuilder.setMediaExtra(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mUserData);
            }
            tTATCustomAdSlotBuilder.setAdCount(1);
            tTAdNativeCreateAdNative.loadRewardVideoAd(tTATCustomAdSlotBuilder.build(), TTATRewardedVideoAdapter.this.f20150h);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATRewardedVideoAdapter$d */
    public class C5542d implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f20160a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f20161b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f20162c;

        public C5542d(Context context, Map map, Map map2) {
            this.f20160a = context;
            this.f20161b = map;
            this.f20162c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            TTATRewardedVideoAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            try {
                TTATRewardedVideoAdapter.this.m16984a(this.f20160a, this.f20161b, this.f20162c);
            } catch (Throwable th) {
                TTATRewardedVideoAdapter.this.notifyATLoadFail("", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATRewardedVideoAdapter$e */
    public class C5543e implements TTAppDownloadListener {
        public C5543e() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j, long j2, String str, String str2) {
            if (TTATRewardedVideoAdapter.this.f20152j) {
                if (((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                    return;
                }
                ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener).onDownloadUpdate(j, j2, str, str2);
                return;
            }
            TTATRewardedVideoAdapter.this.f20152j = true;
            if (((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener).onDownloadStart(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j, long j2, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener).onDownloadFail(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener).onDownloadFinish(j, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j, long j2, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener).onDownloadPause(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATRewardedVideoAdapter.this).mDownloadListener).onInstalled(str, str2);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return TTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        TTRewardVideoAd tTRewardVideoAd = this.f20145c;
        if (tTRewardVideoAd != null) {
            tTRewardVideoAd.setRewardAdInteractionListener(null);
            this.f20145c = null;
        }
        this.f20150h = null;
        this.f20151i = null;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(3, TTATInterstitialAdapter.class);
        map.put(4, TTATSplashAdapter.class);
        map.put(0, TTATAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f20147e;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return TTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f20144b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return TTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        TTRewardVideoAd tTRewardVideoAd = this.f20145c;
        return tTRewardVideoAd != null && tTRewardVideoAd.getMediationManager().isReady();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (m16989a(map, map2)) {
            TTATInitManager.getInstance().initSDK(context, map, new C5542d(context, map, map2));
        } else {
            notifyATLoadFail("", "app_id or slot_id is empty!");
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        TTRewardVideoAd tTRewardVideoAd;
        if (activity == null || (tTRewardVideoAd = this.f20145c) == null) {
            return;
        }
        tTRewardVideoAd.setRewardAdInteractionListener(this.f20151i);
        this.f20145c.setDownloadListener(this.f20153k);
        this.f20145c.showRewardVideoAd(activity);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f20149g = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m16990b(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16984a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        runOnNetworkRequestThread(new RunnableC5541c(context.getApplicationContext(), map, map2));
    }

    /* JADX INFO: renamed from: a */
    private boolean m16989a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        this.f20144b = ATInitMediation.getStringFromMap(map, "slot_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.f20144b)) {
            return false;
        }
        this.f20148f = ATInitMediation.getStringFromMap(map, "payload");
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m16983a(int i, Bundle bundle) {
        try {
            if (this.f20147e == null) {
                this.f20147e = new HashMap();
            }
            HashMap map = new HashMap(4);
            map.put(TTATConst.REWARD_EXTRA.REWARD_EXTRA_KEY_REWARD_TYPE, Integer.valueOf(i));
            if (bundle != null) {
                Object obj = bundle.get("transId");
                if (obj != null) {
                    this.f20147e.put("transId", obj.toString());
                    this.f20147e.put("third_trans_id", obj.toString());
                }
                map.put(TTATConst.REWARD_EXTRA.REWARD_EXTRA_KEY_BUNDLE, bundle);
                map.put(ATAdConst.REWARD_EXTRA.REWARD_INFO_ERROR_CODE, Integer.valueOf(bundle.getInt("reward_extra_key_error_code")));
                map.put(ATAdConst.REWARD_EXTRA.REWARD_INFO_ERROR_MSG, bundle.getString("reward_extra_key_error_msg"));
            }
            this.f20147e.put(ATAdConst.REWARD_EXTRA.REWARD_INFO, map);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16987a(boolean z, int i, Bundle bundle, boolean z2) {
        m16983a(i, bundle);
        if (this.f20146d) {
            return;
        }
        this.f20146d = true;
        CustomRewardedVideoEventListener customRewardedVideoEventListener = this.mImpressionListener;
        if (customRewardedVideoEventListener != null) {
            if (z) {
                if (z2) {
                    customRewardedVideoEventListener.onAgainReward();
                    return;
                } else {
                    customRewardedVideoEventListener.onReward();
                    return;
                }
            }
            if (z2) {
                customRewardedVideoEventListener.onAgainRewardFailed();
            } else {
                customRewardedVideoEventListener.onRewardFailed();
            }
        }
    }
}
