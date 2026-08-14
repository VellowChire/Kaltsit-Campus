package com.anythink.network.toutiao;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TTATInterstitialAdapter extends CustomInterstitialAdapter {

    /* JADX INFO: renamed from: e */
    private TTFullScreenVideoAd f20086e;

    /* JADX INFO: renamed from: f */
    private Map<String, Object> f20087f;

    /* JADX INFO: renamed from: l */
    private WeakReference<Activity> f20093l;

    /* JADX INFO: renamed from: a */
    private final String f20082a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    String f20083b = "";

    /* JADX INFO: renamed from: c */
    int f20084c = 1;

    /* JADX INFO: renamed from: d */
    String f20085d = "";

    /* JADX INFO: renamed from: g */
    boolean f20088g = false;

    /* JADX INFO: renamed from: h */
    TTAdNative.FullScreenVideoAdListener f20089h = new C5525a();

    /* JADX INFO: renamed from: i */
    TTFullScreenVideoAd.FullScreenVideoAdInteractionListener f20090i = new C5526b();

    /* JADX INFO: renamed from: j */
    private boolean f20091j = false;

    /* JADX INFO: renamed from: k */
    TTAppDownloadListener f20092k = new C5529e();

    /* JADX INFO: renamed from: m */
    boolean f20094m = false;

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATInterstitialAdapter$a */
    public class C5525a implements TTAdNative.FullScreenVideoAdListener {
        public C5525a() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
        public void onError(int i, String str) {
            TTATInterstitialAdapter.this.notifyATLoadFail(String.valueOf(i), str);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
        public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
            TTATInterstitialAdapter.this.f20086e = tTFullScreenVideoAd;
            if (tTFullScreenVideoAd != null) {
                Map<String, Object> mediaExtraInfo = tTFullScreenVideoAd.getMediaExtraInfo();
                TTATInterstitialAdapter.this.f20087f = TTATInitManager.getInstance().m16872a(mediaExtraInfo, TTATInterstitialAdapter.this.f20087f);
            }
            TTATInitManager tTATInitManager = TTATInitManager.getInstance();
            TTATInterstitialAdapter tTATInterstitialAdapter = TTATInterstitialAdapter.this;
            tTATInitManager.notifyAdDataLoad(tTATInterstitialAdapter.f20088g, tTATInterstitialAdapter.f20087f, tTFullScreenVideoAd, ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mLoadListener, TTATInterstitialAdapter.this.mBiddingListener, new BaseAd[0]);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
        public void onFullScreenVideoCached() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
        public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
            TTATInterstitialAdapter.this.f20086e = tTFullScreenVideoAd;
            TTATInterstitialAdapter tTATInterstitialAdapter = TTATInterstitialAdapter.this;
            try {
                if (tTATInterstitialAdapter.f20088g) {
                    TTATInitManager.getInstance().m16876a(TTATInterstitialAdapter.this.f20087f, TTATInterstitialAdapter.this.f20086e, TTATInterstitialAdapter.this.mBiddingListener);
                } else if (((ATBaseAdInternalAdapter) tTATInterstitialAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATInterstitialAdapter$b */
    public class C5526b implements TTFullScreenVideoAd.FullScreenVideoAdInteractionListener {
        public C5526b() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onAdClose() {
            String unused = TTATInterstitialAdapter.this.f20082a;
            TTATInterstitialAdapter.this.m16888a();
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onAdShow() {
            String unused = TTATInterstitialAdapter.this.f20082a;
            TTATInterstitialAdapter.this.f20087f = TTATInitManager.getInstance().m16871a(TTATInterstitialAdapter.this.f20086e, TTATInterstitialAdapter.this.f20087f);
            if (((CustomInterstitialAdapter) TTATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) TTATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                ((CustomInterstitialAdapter) TTATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onAdVideoBarClick() {
            String unused = TTATInterstitialAdapter.this.f20082a;
            if (((CustomInterstitialAdapter) TTATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) TTATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onSkippedVideo() {
            ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDismissType = 2;
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onVideoComplete() {
            if (((CustomInterstitialAdapter) TTATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) TTATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATInterstitialAdapter$c */
    public class RunnableC5527c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f20097a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f20098b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f20099c;

        public RunnableC5527c(Context context, Map map, Map map2) {
            this.f20097a = context;
            this.f20098b = map;
            this.f20099c = map2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(this.f20097a);
            TTATCustomAdSlotBuilder tTATCustomAdSlotBuilder = new TTATCustomAdSlotBuilder(TTATInterstitialAdapter.this.f20083b, this.f20098b, this.f20099c);
            tTATCustomAdSlotBuilder.setAdCount(1);
            tTATCustomAdSlotBuilder.setOrientation(TTATInterstitialAdapter.this.f20084c);
            tTAdNativeCreateAdNative.loadFullScreenVideoAd(tTATCustomAdSlotBuilder.build(), TTATInterstitialAdapter.this.f20089h);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATInterstitialAdapter$d */
    public class C5528d implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f20101a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f20102b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f20103c;

        public C5528d(Context context, Map map, Map map2) {
            this.f20101a = context;
            this.f20102b = map;
            this.f20103c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            TTATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            try {
                TTATInterstitialAdapter.this.m16889a(this.f20101a, this.f20102b, this.f20103c);
            } catch (Throwable th) {
                TTATInterstitialAdapter.this.notifyATLoadFail("", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATInterstitialAdapter$e */
    public class C5529e implements TTAppDownloadListener {
        public C5529e() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j, long j2, String str, String str2) {
            if (TTATInterstitialAdapter.this.f20091j) {
                if (((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                    return;
                }
                ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener).onDownloadUpdate(j, j2, str, str2);
                return;
            }
            TTATInterstitialAdapter.this.f20091j = true;
            if (((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener).onDownloadStart(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j, long j2, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener).onDownloadFail(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener).onDownloadFinish(j, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j, long j2, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener).onDownloadPause(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATInterstitialAdapter.this).mDownloadListener).onInstalled(str, str2);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return TTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public String closeAd() {
        try {
            WeakReference<Activity> weakReference = this.f20093l;
            if (weakReference == null || weakReference.get() == null) {
                return "showingActivity is null";
            }
            this.f20093l.get().getClass();
            this.f20093l.get().finish();
            m16888a();
            return "";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        try {
            super.destory();
            TTFullScreenVideoAd tTFullScreenVideoAd = this.f20086e;
            if (tTFullScreenVideoAd != null) {
                tTFullScreenVideoAd.setFullScreenVideoAdInteractionListener(null);
                this.f20086e = null;
            }
            this.f20090i = null;
            this.f20089h = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, TTATAdapter.class);
        map.put(4, TTATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f20087f;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return TTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f20083b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return TTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.f20086e;
        return tTFullScreenVideoAd != null && tTFullScreenVideoAd.getMediationManager().isReady();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public boolean isSupportAdCarousel() {
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (m16892a(map, map2)) {
            TTATInitManager.getInstance().initSDK(context, map, new C5528d(context, map, map2));
        } else {
            notifyATLoadFail("", "app_id or slot_id is empty!");
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onCreate(Activity activity) {
        try {
            activity.getClass();
            TTFullScreenVideoAd tTFullScreenVideoAd = this.f20086e;
            if (tTFullScreenVideoAd != null) {
                String[] strArrSplit = tTFullScreenVideoAd.getClass().getName().split("\\.");
                if (strArrSplit.length >= 3) {
                    if (activity.getClass().getName().startsWith(strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2]) && this.f20093l == null) {
                        this.f20093l = new WeakReference<>(activity);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onDestroy(Activity activity) {
        try {
            activity.getClass();
            WeakReference<Activity> weakReference = this.f20093l;
            if (weakReference == null || weakReference.get() != activity) {
                return;
            }
            this.f20093l.clear();
            this.f20093l = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onPause(Activity activity) {
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onResume(Activity activity) {
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        try {
            this.f20094m = false;
            this.f20093l = null;
            TTFullScreenVideoAd tTFullScreenVideoAd = this.f20086e;
            if (tTFullScreenVideoAd == null || activity == null) {
                return;
            }
            tTFullScreenVideoAd.setFullScreenVideoAdInteractionListener(this.f20090i);
            this.f20086e.setDownloadListener(this.f20092k);
            this.f20086e.showFullScreenVideoAd(activity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f20088g = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16889a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f20094m = false;
        runOnNetworkRequestThread(new RunnableC5527c(context.getApplicationContext(), map, map2));
    }

    /* JADX INFO: renamed from: a */
    private boolean m16892a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        this.f20083b = ATInitMediation.getStringFromMap(map, "slot_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.f20083b)) {
            return false;
        }
        try {
            int intFromMap = ATInitMediation.getIntFromMap(map2, ATAdConst.KEY.AD_ORIENTATION, 1);
            if (intFromMap == 1) {
                this.f20084c = 1;
            } else if (intFromMap == 2) {
                this.f20084c = 2;
            }
        } catch (Exception unused) {
        }
        this.f20085d = ATInitMediation.getStringFromMap(map, "payload");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16888a() {
        if (this.f20094m) {
            return;
        }
        this.f20094m = true;
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdClose();
        }
    }
}
