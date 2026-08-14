package com.anythink.network.toutiao;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashEventListener;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CSJAdError;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TTATSplashAdapter extends CustomSplashAdapter implements CSJSplashAd.SplashAdListener {

    /* JADX INFO: renamed from: e */
    CSJSplashAd f20169e;

    /* JADX INFO: renamed from: f */
    View f20170f;

    /* JADX INFO: renamed from: g */
    private Map<String, Object> f20171g;

    /* JADX INFO: renamed from: a */
    private final String f20165a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    String f20166b = "";

    /* JADX INFO: renamed from: c */
    String f20167c = "";

    /* JADX INFO: renamed from: d */
    String f20168d = "";

    /* JADX INFO: renamed from: h */
    String f20172h = "";

    /* JADX INFO: renamed from: i */
    boolean f20173i = false;

    /* JADX INFO: renamed from: j */
    private boolean f20174j = false;

    /* JADX INFO: renamed from: k */
    TTAppDownloadListener f20175k = new C5546c();

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATSplashAdapter$a */
    public class C5544a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f20176a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f20177b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f20178c;

        public C5544a(Context context, Map map, Map map2) {
            this.f20176a = context;
            this.f20177b = map;
            this.f20178c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            TTATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            try {
                TTATSplashAdapter.this.m17019a(this.f20176a, this.f20177b, this.f20178c);
            } catch (Throwable th) {
                TTATSplashAdapter.this.notifyATLoadFail("", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATSplashAdapter$b */
    public class RunnableC5545b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSlot.Builder f20180a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TTAdNative f20181b;

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATSplashAdapter$b$a */
        public class a implements TTAdNative.CSJSplashAdListener {
            public a() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashLoadFail(CSJAdError cSJAdError) {
                TTATSplashAdapter.this.notifyATLoadFail(cSJAdError.getCode() + "", cSJAdError.getMsg());
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashLoadSuccess(CSJSplashAd cSJSplashAd) {
                if (cSJSplashAd != null) {
                    Map<String, Object> mediaExtraInfo = cSJSplashAd.getMediaExtraInfo();
                    TTATSplashAdapter.this.f20171g = TTATInitManager.getInstance().m16872a(mediaExtraInfo, TTATSplashAdapter.this.f20171g);
                }
                if (((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashRenderFail(CSJSplashAd cSJSplashAd, CSJAdError cSJAdError) {
                TTATSplashAdapter.this.notifyATLoadFail(cSJAdError.getCode() + "", cSJAdError.getMsg());
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashRenderSuccess(CSJSplashAd cSJSplashAd) {
                TTATSplashAdapter.this.f20169e = cSJSplashAd;
                try {
                    Map<String, Object> mediaExtraInfo = cSJSplashAd.getMediaExtraInfo();
                    if (mediaExtraInfo != null) {
                        if (TTATSplashAdapter.this.f20171g == null) {
                            TTATSplashAdapter.this.f20171g = new HashMap(3);
                        }
                        TTATSplashAdapter.this.f20171g.putAll(mediaExtraInfo);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                TTATSplashAdapter tTATSplashAdapter = TTATSplashAdapter.this;
                if (!tTATSplashAdapter.f20173i) {
                    if (((ATBaseAdInternalAdapter) tTATSplashAdapter).mLoadListener != null) {
                        ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    }
                } else {
                    try {
                        TTATInitManager tTATInitManager = TTATInitManager.getInstance();
                        Map<String, Object> map = TTATSplashAdapter.this.f20171g;
                        TTATSplashAdapter tTATSplashAdapter2 = TTATSplashAdapter.this;
                        tTATInitManager.m16876a(map, tTATSplashAdapter2.f20169e, tTATSplashAdapter2.mBiddingListener);
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        public RunnableC5545b(AdSlot.Builder builder, TTAdNative tTAdNative) {
            this.f20180a = builder;
            this.f20181b = tTAdNative;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20181b.loadSplashAd(this.f20180a.build(), new a(), ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mFetchAdTimeout);
            } catch (Exception e) {
                TTATSplashAdapter.this.notifyATLoadFail("", e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATSplashAdapter$c */
    public class C5546c implements TTAppDownloadListener {
        public C5546c() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j, long j2, String str, String str2) {
            if (TTATSplashAdapter.this.f20174j) {
                if (((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                    return;
                }
                ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener).onDownloadUpdate(j, j2, str, str2);
                return;
            }
            TTATSplashAdapter.this.f20174j = true;
            if (((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener).onDownloadStart(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j, long j2, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener).onDownloadFail(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener).onDownloadFinish(j, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j, long j2, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener).onDownloadPause(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATSplashAdapter.this).mDownloadListener).onInstalled(str, str2);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return TTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, TTATAdapter.class);
        map.put(3, TTATInterstitialAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f20171g;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return TTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f20167c;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return TTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        CSJSplashAd cSJSplashAd = this.f20169e;
        return cSJSplashAd != null && cSJSplashAd.getMediationManager().isReady();
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public boolean isSupportCustomSkipView() {
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (m17023a(map, map2)) {
            TTATInitManager.getInstance().initSDK(context, map, new C5544a(context, map, map2));
        } else {
            notifyATLoadFail("", "app_id or slot_id is empty!");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
    public void onSplashAdClick(CSJSplashAd cSJSplashAd) {
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
    public void onSplashAdClose(CSJSplashAd cSJSplashAd, int i) {
        if (i == 1) {
            this.mDismissType = 2;
        } else if (i == 2) {
            this.mDismissType = 3;
        } else if (i == 3) {
            this.mDismissType = 4;
        }
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdDismiss();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
    public void onSplashAdShow(CSJSplashAd cSJSplashAd) {
        this.f20171g = TTATInitManager.getInstance().m16871a(this.f20169e, this.f20171g);
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdShow();
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        if (this.f20169e != null) {
            if (isCustomSkipView()) {
                this.f20169e.hideSkipButton();
            }
            this.f20169e.setDownloadListener(this.f20175k);
            this.f20169e.setSplashAdListener(this);
            View splashView = this.f20169e.getSplashView();
            if (splashView == null) {
                m17021a("SplashAd.getSplashView return null");
                return;
            }
            try {
                viewGroup.addView(splashView, new ViewGroup.LayoutParams(-1, -1));
            } catch (Throwable th) {
                m17021a("SplashAd.getSplashView show fail with exception:" + th.getMessage());
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f20173i = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m17019a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        TTAdManager adManager = TTAdSdk.getAdManager();
        Context applicationContext = context.getApplicationContext();
        TTAdNative tTAdNativeCreateAdNative = adManager.createAdNative(applicationContext);
        TTATCustomAdSlotBuilder tTATCustomAdSlotBuilder = new TTATCustomAdSlotBuilder(this.f20167c, map, map2);
        int i = 0;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        int i2 = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString()) : 0;
        try {
            if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                i = Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (i2 <= 0) {
            i2 = applicationContext.getResources().getDisplayMetrics().widthPixels;
        }
        if (i <= 0) {
            i = applicationContext.getResources().getDisplayMetrics().heightPixels;
        }
        tTATCustomAdSlotBuilder.setImageAcceptedSize(i2, i);
        tTATCustomAdSlotBuilder.setExpressViewAcceptedSize(m17016a(applicationContext, i2), m17016a(applicationContext, i));
        runOnNetworkRequestThread(new RunnableC5545b(tTATCustomAdSlotBuilder, tTAdNativeCreateAdNative));
    }

    /* JADX INFO: renamed from: a */
    private static int m17016a(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    private void m17021a(String str) {
        this.mDismissType = 99;
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", str));
            this.mImpressionListener.onSplashAdDismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m17023a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        this.f20167c = ATInitMediation.getStringFromMap(map, "slot_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.f20167c)) {
            return false;
        }
        this.f20172h = ATInitMediation.getStringFromMap(map, "payload");
        this.f20168d = ATInitMediation.getStringFromMap(map, "personalized_template", "0");
        return true;
    }
}
