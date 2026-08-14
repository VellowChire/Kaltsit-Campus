package com.anythink.network.p221ks;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.mobile.auth.gatewayauth.Constant;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATInterstitialAdapter extends CustomInterstitialAdapter {
    public static String TAG = "KSATInterstitialAdapter";

    /* JADX INFO: renamed from: a */
    long f19551a;

    /* JADX INFO: renamed from: b */
    int f19552b;

    /* JADX INFO: renamed from: c */
    boolean f19553c;

    /* JADX INFO: renamed from: e */
    String f19555e;

    /* JADX INFO: renamed from: f */
    KsFullScreenVideoAd f19556f;

    /* JADX INFO: renamed from: g */
    KsInterstitialAd f19557g;

    /* JADX INFO: renamed from: i */
    double f19559i;

    /* JADX INFO: renamed from: j */
    private Map<String, Object> f19560j;

    /* JADX INFO: renamed from: k */
    private WeakReference<Activity> f19561k;

    /* JADX INFO: renamed from: d */
    int f19554d = 1;

    /* JADX INFO: renamed from: h */
    boolean f19558h = false;

    /* JADX INFO: renamed from: l */
    boolean f19562l = false;

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATInterstitialAdapter$a */
    public class C5416a implements MediationInitCallback {
        public C5416a() {
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            KSATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            KSATInterstitialAdapter.this.m16389b();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATInterstitialAdapter$b */
    public class C5417b implements KsLoadManager.InterstitialAdListener {
        public C5417b() {
        }

        @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
        public void onError(int i, String str) {
            KSATInterstitialAdapter.this.notifyATLoadFail(i + "", str);
        }

        @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
        public void onInterstitialAdLoad(List<KsInterstitialAd> list) {
            double ecpm;
            KSATInterstitialAdapter.this.f19557g = (list == null || list.size() <= 0) ? null : list.get(0);
            KSATInterstitialAdapter kSATInterstitialAdapter = KSATInterstitialAdapter.this;
            KsInterstitialAd ksInterstitialAd = kSATInterstitialAdapter.f19557g;
            if (ksInterstitialAd == null) {
                kSATInterstitialAdapter.notifyATLoadFail("", "KuaiShou: List<KsInterstitialAd> is empty.");
                return;
            }
            kSATInterstitialAdapter.m16385a(ksInterstitialAd.getMediaExtraInfo());
            KSATInterstitialAdapter kSATInterstitialAdapter2 = KSATInterstitialAdapter.this;
            if (!kSATInterstitialAdapter2.f19558h) {
                if (((ATBaseAdInternalAdapter) kSATInterstitialAdapter2).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) KSATInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (kSATInterstitialAdapter2.mBiddingListener == null) {
                kSATInterstitialAdapter2.notifyATLoadFail("", "KuaiShou: KsInterstitialAd had been destroyed.");
                return;
            }
            try {
                ecpm = kSATInterstitialAdapter2.f19557g.getECPM();
            } catch (Throwable th) {
                th.printStackTrace();
                ecpm = 0.0d;
            }
            if (ecpm <= 0.0d) {
                KSATInterstitialAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                return;
            }
            KSATBiddingNotice kSATBiddingNotice = new KSATBiddingNotice(KSATInterstitialAdapter.this.f19557g);
            KSATInterstitialAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", kSATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
        }

        @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
        public void onRequestResult(int i) {
            if (((ATBaseAdInternalAdapter) KSATInterstitialAdapter.this).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) KSATInterstitialAdapter.this).mLoadListener.onAdDataLoaded();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATInterstitialAdapter$c */
    public class C5418c implements KsLoadManager.FullScreenVideoAdListener {
        public C5418c() {
        }

        @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
        public void onError(int i, String str) {
            KSATInterstitialAdapter.this.notifyATLoadFail(i + "", str);
        }

        @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
        public void onFullScreenVideoAdLoad(List<KsFullScreenVideoAd> list) {
            double ecpm;
            KSATInterstitialAdapter.this.f19556f = (list == null || list.size() <= 0) ? null : list.get(0);
            KSATInterstitialAdapter kSATInterstitialAdapter = KSATInterstitialAdapter.this;
            KsFullScreenVideoAd ksFullScreenVideoAd = kSATInterstitialAdapter.f19556f;
            if (ksFullScreenVideoAd == null) {
                kSATInterstitialAdapter.notifyATLoadFail("", "KuaiShou: List<KsFullScreenVideoAd> is empty.");
                return;
            }
            kSATInterstitialAdapter.m16385a(ksFullScreenVideoAd.getMediaExtraInfo());
            KSATInterstitialAdapter kSATInterstitialAdapter2 = KSATInterstitialAdapter.this;
            if (!kSATInterstitialAdapter2.f19558h) {
                if (((ATBaseAdInternalAdapter) kSATInterstitialAdapter2).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) KSATInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (kSATInterstitialAdapter2.mBiddingListener == null) {
                kSATInterstitialAdapter2.notifyATLoadFail("", "KuaiShou: KsFullScreenVideoAd had been destroyed.");
                return;
            }
            try {
                ecpm = kSATInterstitialAdapter2.f19556f.getECPM();
            } catch (Throwable th) {
                th.printStackTrace();
                ecpm = 0.0d;
            }
            if (ecpm <= 0.0d) {
                KSATInterstitialAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                return;
            }
            KSATBiddingNotice kSATBiddingNotice = new KSATBiddingNotice(KSATInterstitialAdapter.this.f19556f);
            KSATInterstitialAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", kSATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
        }

        @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
        public void onFullScreenVideoResult(List<KsFullScreenVideoAd> list) {
            if (((ATBaseAdInternalAdapter) KSATInterstitialAdapter.this).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) KSATInterstitialAdapter.this).mLoadListener.onAdDataLoaded();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATInterstitialAdapter$d */
    public class C5419d implements KsFullScreenVideoAd.FullScreenVideoAdInteractionListener {
        public C5419d() {
        }

        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onAdClicked() {
            String str = KSATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onPageDismiss() {
            String str = KSATInterstitialAdapter.TAG;
            KSATInterstitialAdapter.this.m16382a();
        }

        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onSkippedVideo() {
            ((ATBaseAdInternalAdapter) KSATInterstitialAdapter.this).mDismissType = 2;
        }

        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onVideoPlayEnd() {
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
            }
        }

        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onVideoPlayError(int i, int i2) {
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError(i + "", i2 + "");
            }
        }

        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onVideoPlayStart() {
            String str = KSATInterstitialAdapter.TAG;
            try {
                KSATInitManager.getInstance().m16376a(KSATInterstitialAdapter.this.getShowId(), new WeakReference(KSATInterstitialAdapter.this.f19556f));
            } catch (Throwable unused) {
            }
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATInterstitialAdapter$e */
    public class C5420e implements KsInterstitialAd.AdInteractionListener {
        public C5420e() {
        }

        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
        public void onAdClicked() {
            String str = KSATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
        public void onAdClosed() {
        }

        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
        public void onAdShow() {
            String str = KSATInterstitialAdapter.TAG;
            try {
                KSATInitManager.getInstance().m16376a(KSATInterstitialAdapter.this.getShowId(), new WeakReference(KSATInterstitialAdapter.this.f19557g));
            } catch (Throwable unused) {
            }
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
        }

        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
        public void onPageDismiss() {
            String str = KSATInterstitialAdapter.TAG;
            KSATInterstitialAdapter.this.m16382a();
        }

        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
        public void onSkippedAd() {
            ((ATBaseAdInternalAdapter) KSATInterstitialAdapter.this).mDismissType = 2;
        }

        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
        public void onVideoPlayEnd() {
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
            }
        }

        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
        public void onVideoPlayError(int i, int i2) {
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError(i + "", i2 + "");
            }
        }

        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
        public void onVideoPlayStart() {
            if (((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) KSATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return KSATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public String closeAd() {
        try {
            if (this.f19554d == 1) {
                WeakReference<Activity> weakReference = this.f19561k;
                if (weakReference == null || weakReference.get() == null) {
                    return "showingActivity is null";
                }
                this.f19561k.get().getClass();
                this.f19561k.get().finish();
                m16382a();
                return "";
            }
            KsInterstitialAd ksInterstitialAd = this.f19557g;
            if (ksInterstitialAd == null) {
                return "mKsInterstitialAd is null";
            }
            Object objM16381a = m16381a(ksInterstitialAd);
            if (objM16381a == null) {
                return "dialog object is not find";
            }
            if (!(objM16381a instanceof AlertDialog)) {
                return "find object is not dialog";
            }
            Method method = objM16381a.getClass().getMethod("dismiss", new Class[0]);
            method.setAccessible(true);
            method.invoke(objM16381a, new Object[0]);
            m16382a();
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return th.getMessage();
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        try {
            super.destory();
            KsFullScreenVideoAd ksFullScreenVideoAd = this.f19556f;
            if (ksFullScreenVideoAd != null) {
                ksFullScreenVideoAd.setFullScreenVideoAdInteractionListener(null);
                this.f19556f = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19551a = ATInitMediation.getLongFromMap(map, "position_id");
        KSATInitManager.getInstance().m16375a(context, map, map2, aTBidRequestInfoListener, 3);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, KSATAdapter.class);
        map.put(4, KSATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19560j;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return KSATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        try {
            return String.valueOf(this.f19551a);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return KSATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        if (this.f19554d == 0) {
            return this.f19557g != null;
        }
        KsFullScreenVideoAd ksFullScreenVideoAd = this.f19556f;
        return ksFullScreenVideoAd != null && ksFullScreenVideoAd.isAdEnable();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public boolean isSupportAdCarousel() {
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (m16386a(map, map2)) {
            KSATInitManager.getInstance().initSDK(context, map, new C5416a());
        } else {
            notifyATLoadFail("", "kuaishou app_id or position_id is empty.");
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onCreate(Activity activity) {
        KsFullScreenVideoAd ksFullScreenVideoAd;
        try {
            activity.getClass();
            if (this.f19554d != 1 || (ksFullScreenVideoAd = this.f19556f) == null) {
                return;
            }
            String[] strArrSplit = ksFullScreenVideoAd.getClass().getName().split("\\.");
            if (strArrSplit.length >= 2) {
                if (activity.getClass().getName().startsWith(strArrSplit[0] + "." + strArrSplit[1]) && this.f19561k == null) {
                    this.f19561k = new WeakReference<>(activity);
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
            WeakReference<Activity> weakReference = this.f19561k;
            if (weakReference == null || weakReference.get() != activity) {
                return;
            }
            this.f19561k.clear();
            this.f19561k = null;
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
        this.f19562l = false;
        KsVideoPlayConfig ksVideoPlayConfigBuild = new KsVideoPlayConfig.Builder().showLandscape(this.f19552b == 2).skipThirtySecond(false).videoSoundEnable(this.f19553c).build();
        this.f19561k = null;
        KsFullScreenVideoAd ksFullScreenVideoAd = this.f19556f;
        if (ksFullScreenVideoAd != null && activity != null) {
            ksFullScreenVideoAd.setFullScreenVideoAdInteractionListener(new C5419d());
            this.f19556f.showFullScreenVideoAd(activity, ksVideoPlayConfigBuild);
        }
        KsInterstitialAd ksInterstitialAd = this.f19557g;
        if (ksInterstitialAd == null || activity == null) {
            return;
        }
        ksInterstitialAd.setAdInteractionListener(new C5420e());
        this.f19557g.showInterstitialAd(activity, ksVideoPlayConfigBuild);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19558h = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16389b() {
        this.f19562l = false;
        KsScene.Builder builderScreenOrientation = new KsScene.Builder(this.f19551a).adNum(1).screenOrientation(this.f19552b == 2 ? 2 : 1);
        if (!TextUtils.isEmpty(this.f19555e)) {
            builderScreenOrientation.setBidResponseV2(this.f19555e);
        }
        KsScene ksSceneBuild = builderScreenOrientation.build();
        if (this.f19554d == 0) {
            KsAdSDK.getLoadManager().loadInterstitialAd(ksSceneBuild, new C5417b());
        } else {
            KsAdSDK.getLoadManager().loadFullScreenVideoAd(ksSceneBuild, new C5418c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16385a(Map<String, Object> map) {
        if (map != null) {
            this.f19560j = KSATInitManager.getInstance().m16373a(map, this.f19560j);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16386a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        String stringFromMap2 = ATInitMediation.getStringFromMap(map, "position_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(stringFromMap2)) {
            return false;
        }
        try {
            this.f19551a = Long.parseLong(stringFromMap2);
        } catch (NumberFormatException unused) {
        }
        this.f19553c = true;
        if (map.containsKey("video_muted")) {
            this.f19553c = TextUtils.equals("0", ATInitMediation.getStringFromMap(map, "video_muted"));
        }
        if (ATSDKGlobalSetting.isGlobalMute != null) {
            this.f19553c = !r0.booleanValue();
        }
        if (map.containsKey(Constant.PROTOCOL_WEB_VIEW_ORIENTATION)) {
            this.f19552b = ATInitMediation.getIntFromMap(map, Constant.PROTOCOL_WEB_VIEW_ORIENTATION);
        }
        if (map.containsKey("is_video")) {
            this.f19554d = ATInitMediation.getIntFromMap(map, "is_video", 1);
        }
        if (map.containsKey("anythink_gsp")) {
            this.f19559i = ATInitMediation.getDoubleFromMap(map, "anythink_gsp");
        }
        if (map.containsKey("payload")) {
            this.f19555e = KSATInitManager.getInstance().getPayloadInfo(ATInitMediation.getStringFromMap(map, "payload"), this.f19559i);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16382a() {
        if (this.f19562l) {
            return;
        }
        this.f19562l = true;
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdClose();
        }
    }

    /* JADX INFO: renamed from: a */
    private Object m16381a(KsInterstitialAd ksInterstitialAd) {
        try {
            ksInterstitialAd.getClass();
            Class<?> cls = ksInterstitialAd.getClass();
            for (Field field : cls.getDeclaredFields()) {
                field.setAccessible(true);
                Field declaredField = cls.getDeclaredField(field.getName());
                declaredField.setAccessible(true);
                Object obj = declaredField.get(ksInterstitialAd);
                if (obj != null) {
                    if (obj instanceof AlertDialog) {
                        return obj;
                    }
                    if (obj instanceof KsInterstitialAd) {
                        return m16381a((KsInterstitialAd) obj);
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
