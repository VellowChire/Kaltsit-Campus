package com.anythink.network.toutiao;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingListenerExt;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATCustomLoadListenerExt;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.p212d.p214b.C5255e;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes2.dex */
public class TTATInitManager extends ATInitMediation {
    public static final String TAG = "TTATInitManager";

    /* JADX INFO: renamed from: o */
    private static volatile TTATInitManager f20060o;

    /* JADX INFO: renamed from: c */
    private boolean f20063c;

    /* JADX INFO: renamed from: e */
    private List<MediationInitCallback> f20065e;

    /* JADX INFO: renamed from: h */
    TTCustomController f20068h;

    /* JADX INFO: renamed from: i */
    MediationConfig.Builder f20069i;

    /* JADX INFO: renamed from: j */
    Map<String, Map<String, TTATBiddingInfo>> f20070j;

    /* JADX INFO: renamed from: b */
    private Map<String, WeakReference> f20062b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    private final Object f20066f = new Object();

    /* JADX INFO: renamed from: g */
    private final long f20067g = 100;

    /* JADX INFO: renamed from: l */
    private boolean f20072l = false;

    /* JADX INFO: renamed from: m */
    int f20073m = 1;

    /* JADX INFO: renamed from: n */
    String f20074n = C5255e.a.f18114h;

    /* JADX INFO: renamed from: a */
    private boolean f20061a = true;

    /* JADX INFO: renamed from: d */
    private AtomicBoolean f20064d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k */
    private Boolean f20071k = null;

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATInitManager$a */
    public class RunnableC5524a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f20075a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f20076b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int[] f20077c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f20078d;

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATInitManager$a$a */
        public class a implements TTAdSdk.Callback {

            /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATInitManager$a$a$a, reason: collision with other inner class name */
            public class RunnableC25907a implements Runnable {
                public RunnableC25907a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    TTATInitManager.this.f20063c = true;
                    TTATInitManager.this.m16865a(true, (String) null, (String) null);
                }
            }

            public a() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
            public void fail(int i, String str) {
                TTATInitManager.this.m16865a(false, i + "", str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
            public void success() {
                TTATInitManager.this.runOnThreadPool(new RunnableC25907a());
            }
        }

        public RunnableC5524a(String str, String str2, int[] iArr, Context context) {
            this.f20075a = str;
            this.f20076b = str2;
            this.f20077c = iArr;
            this.f20078d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TTAdConfig.Builder builderSupportMultiProcess = new TTAdConfig.Builder().appId(this.f20075a).appName(this.f20076b).titleBarTheme(1).directDownloadNetworkType(this.f20077c).supportMultiProcess(false);
                if (TTATInitManager.this.f20071k != null) {
                    builderSupportMultiProcess.useMediation(TTATInitManager.this.f20071k.booleanValue());
                } else {
                    builderSupportMultiProcess.useMediation(true);
                }
                if (ATSDK.isNetworkLogDebug()) {
                    builderSupportMultiProcess.debug(true);
                }
                String strM16867b = TTATInitManager.this.m16867b();
                if (!TextUtils.isEmpty(strM16867b)) {
                    builderSupportMultiProcess.data(strM16867b);
                }
                TTCustomController tTCustomController = TTATInitManager.this.f20068h;
                if (tTCustomController != null) {
                    builderSupportMultiProcess.customController(tTCustomController);
                }
                MediationConfig.Builder builder = TTATInitManager.this.f20069i;
                if (builder != null) {
                    builderSupportMultiProcess.setMediationConfig(builder.build());
                }
                TTAdSdk.init(this.f20078d, builderSupportMultiProcess.build());
                TTAdSdk.start(new a());
            } catch (Throwable th) {
                TTATInitManager.this.m16865a(false, "", th.getMessage());
            }
        }
    }

    private TTATInitManager() {
    }

    /* JADX INFO: renamed from: c */
    private void m16870c() {
        try {
            if (this.f20063c || this.f20072l) {
                return;
            }
            this.f20072l = true;
            HashMap map = new HashMap();
            if (TTAdSdk.isSdkReady()) {
                map.put("init_by_our", Boolean.FALSE);
            } else {
                map.put("init_by_our", Boolean.TRUE);
            }
            sendNetworkEvent(15, 10002, map);
        } catch (Throwable unused) {
        }
    }

    public static TTATInitManager getInstance() {
        if (f20060o == null) {
            synchronized (TTATInitManager.class) {
                try {
                    if (f20060o == null) {
                        f20060o = new TTATInitManager();
                    }
                } finally {
                }
            }
        }
        return f20060o;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "7.6.1.1.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "CSJ";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.bytedance.sdk.openadsdk.TTAdSdk";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return TTATConst.getNetworkVersion();
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getPermissionStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getProviderStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.bytedance.sdk.openadsdk.TTFileProvider");
        return arrayList;
    }

    public void initSDK(Context context, Map<String, Object> map) {
        initSDK(context, map, null);
    }

    public boolean isMediationCSJ() {
        return true;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public boolean needCheckAdapterVersion() {
        return false;
    }

    public synchronized void notifyAdDataLoad(boolean z, Map<String, Object> map, TTClientBidding tTClientBidding, ATCustomLoadListener aTCustomLoadListener, ATBiddingListener aTBiddingListener, BaseAd... baseAdArr) {
        map.size();
        try {
            if (z) {
                if (baseAdArr == null || baseAdArr.length == 0) {
                    m16869b(map, null, tTClientBidding, aTBiddingListener);
                } else {
                    m16869b(map, baseAdArr[0], tTClientBidding, aTBiddingListener);
                }
            } else if (aTCustomLoadListener instanceof ATCustomLoadListenerExt) {
                ((ATCustomLoadListenerExt) aTCustomLoadListener).onAdDataLoadedWithAds(baseAdArr);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void setIsOpenDirectDownload(boolean z) {
        this.f20061a = z;
    }

    public void setMediationConfigBuilder(MediationConfig.Builder builder) {
        this.f20069i = builder;
    }

    public void setTtCustomController(TTCustomController tTCustomController) {
        this.f20068h = tTCustomController;
    }

    public void setUseMediation(boolean z) {
        this.f20071k = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public String m16867b() {
        try {
            this.f20073m = ATSDK.getPersionalizedAdStatus();
        } catch (Throwable unused) {
        }
        try {
            JSONArray jSONArray = new JSONArray();
            String str = "1";
            String str2 = this.f20073m == 2 ? "0" : "1";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "personal_ads_type");
            jSONObject.put("value", str2);
            jSONArray.put(jSONObject);
            Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(15);
            if (boolIsShakeEnabled == null) {
                str = BiddingConst.ADN_ID.OTHER;
            } else if (!boolIsShakeEnabled.booleanValue()) {
                str = "0";
            }
            if (!str.equals(BiddingConst.ADN_ID.OTHER)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", "is_shake_ads");
                jSONObject2.put("value", str);
                jSONArray.put(jSONObject2);
            }
            String string = jSONArray.toString();
            if (ATSDK.isNetworkLogDebug()) {
                Log.i(TAG, "TTPrivateData:" + string);
            }
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        m16873a();
        if (TTAdSdk.isSdkReady() || this.f20063c) {
            String strM16867b = m16867b();
            if (!TextUtils.isEmpty(strM16867b)) {
                TTAdSdk.updateAdConfig(new TTAdConfig.Builder().data(strM16867b).build());
            }
            if (TTAdSdk.isSdkReady()) {
                m16870c();
            }
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        synchronized (this.f20066f) {
            try {
                if (this.f20064d.get()) {
                    if (mediationInitCallback != null) {
                        this.f20065e.add(mediationInitCallback);
                    }
                    return;
                }
                if (this.f20065e == null) {
                    this.f20065e = new ArrayList();
                }
                this.f20064d.set(true);
                m16870c();
                String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
                if (mediationInitCallback != null) {
                    this.f20065e.add(mediationInitCallback);
                }
                runOnMainThread(new RunnableC5524a(stringFromMap, context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString(), this.f20061a ? new int[]{1, 2, 3, 4, 5} : new int[]{2}, context.getApplicationContext()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16874a(String str, WeakReference weakReference) {
        try {
            this.f20062b.put(str, weakReference);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16873a() {
        try {
            for (Map.Entry<String, WeakReference> entry : this.f20062b.entrySet()) {
                if (entry.getValue().get() == null) {
                    this.f20062b.remove(entry.getKey());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16865a(boolean z, String str, String str2) {
        synchronized (this.f20066f) {
            try {
                int size = this.f20065e.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.f20065e.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str + " | " + str2);
                        }
                    }
                }
                this.f20065e.clear();
                this.f20064d.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m16876a(Map<String, Object> map, TTClientBidding tTClientBidding, ATBiddingListener aTBiddingListener) {
        m16875a(map, (BaseAd) null, tTClientBidding, aTBiddingListener);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m16875a(Map<String, Object> map, BaseAd baseAd, TTClientBidding tTClientBidding, ATBiddingListener aTBiddingListener) {
        double d;
        if (aTBiddingListener != null) {
            try {
                if (map.containsKey(this.f20074n)) {
                    try {
                        d = Double.parseDouble(String.valueOf(map.get(this.f20074n)));
                    } catch (Throwable th) {
                        th.printStackTrace();
                        d = 0.0d;
                    }
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", new TTATBiddingNotify(tTClientBidding), ATAdConst.CURRENCY.RMB_CENT), baseAd);
                } else {
                    d = 0.0d;
                    aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", new TTATBiddingNotify(tTClientBidding), ATAdConst.CURRENCY.RMB_CENT), baseAd);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m16869b(Map<String, Object> map, BaseAd baseAd, TTClientBidding tTClientBidding, ATBiddingListener aTBiddingListener) {
        double d;
        if (aTBiddingListener instanceof ATBiddingListenerExt) {
            if (map == null || !map.containsKey(this.f20074n)) {
                d = 0.0d;
            } else {
                try {
                    d = Double.parseDouble(String.valueOf(map.get(this.f20074n)));
                } catch (Throwable th) {
                    th.printStackTrace();
                    d = 0.0d;
                }
            }
            ((ATBiddingListenerExt) aTBiddingListener).onC2SBiddingResultWithData(ATBiddingResult.success(d, System.currentTimeMillis() + "", new TTATBiddingNotify(tTClientBidding), ATAdConst.CURRENCY.RMB_CENT), baseAd);
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m16872a(Map<String, Object> map, Map<String, Object> map2) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.putAll(map);
                    Object obj = map.get("request_id");
                    if (obj != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("request_id", obj.toString());
                        map2.put("nw_extra_info", jSONObject);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m16871a(Object obj, Map<String, Object> map) {
        Map<String, Object> mediaExtraInfo;
        try {
            if (obj instanceof CSJSplashAd) {
                mediaExtraInfo = ((CSJSplashAd) obj).getMediaExtraInfo();
            } else if (obj instanceof TTFullScreenVideoAd) {
                mediaExtraInfo = ((TTFullScreenVideoAd) obj).getMediaExtraInfo();
            } else if (obj instanceof TTRewardVideoAd) {
                mediaExtraInfo = ((TTRewardVideoAd) obj).getMediaExtraInfo();
            } else if (obj instanceof TTNativeExpressAd) {
                mediaExtraInfo = ((TTNativeExpressAd) obj).getMediaExtraInfo();
            } else {
                mediaExtraInfo = obj instanceof TTFeedAd ? ((TTFeedAd) obj).getMediaExtraInfo() : null;
            }
            if (map == null) {
                map = new HashMap<>(8);
            }
            if (mediaExtraInfo != null) {
                map.putAll(mediaExtraInfo);
            }
            return map;
        } catch (Throwable unused) {
            return null;
        }
    }
}
