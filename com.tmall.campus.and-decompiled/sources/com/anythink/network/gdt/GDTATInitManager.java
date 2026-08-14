package com.anythink.network.gdt;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfo;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.network.gdt.GDTATConst;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialAD;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoAD;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.managers.GDTAdSdk;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.ubixnow.ooooo.o0O0o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATInitManager extends ATInitMediation {
    public static final String TAG = "GDTATInitManager";

    /* JADX INFO: renamed from: k */
    private static volatile GDTATInitManager f19360k;

    /* JADX INFO: renamed from: d */
    private String f19364d;

    /* JADX INFO: renamed from: f */
    private boolean f19366f;

    /* JADX INFO: renamed from: i */
    private List<MediationInitCallback> f19369i;

    /* JADX INFO: renamed from: a */
    private Map<String, WeakReference> f19361a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private Map<String, RewardVideoAD> f19362b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private Map<String, UnifiedInterstitialAD> f19363c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private final Object f19365e = new Object();

    /* JADX INFO: renamed from: h */
    private final Object f19368h = new Object();

    /* JADX INFO: renamed from: j */
    int f19370j = 0;

    /* JADX INFO: renamed from: g */
    private AtomicBoolean f19367g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInitManager$a */
    public class C5385a implements GDTAdSdk.OnStartListener {

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInitManager$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                GDTATInitManager.this.f19366f = true;
                GDTATInitManager.this.m16221a(true, null, null);
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInitManager$a$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Exception f19373a;

            public b(Exception exc) {
                this.f19373a = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                GDTATInitManager.this.m16221a(false, "", "GDT initSDK failed." + this.f19373a.getMessage());
            }
        }

        public C5385a() {
        }

        @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
        public void onStartFailed(Exception exc) {
            GDTATInitManager.this.runOnThreadPool(new b(exc));
        }

        @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
        public void onStartSuccess() {
            GDTATInitManager.this.runOnThreadPool(new a());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInitManager$b */
    public class C5386b implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f19375a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19376b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ATBidRequestInfoListener f19377c;

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInitManager$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                GDTBidRequestInfo gDTBidRequestInfo;
                synchronized (GDTATInitManager.this.f19365e) {
                    C5386b c5386b = C5386b.this;
                    gDTBidRequestInfo = new GDTBidRequestInfo(c5386b.f19375a, c5386b.f19376b);
                }
                if (gDTBidRequestInfo.isValid()) {
                    ATBidRequestInfoListener aTBidRequestInfoListener = C5386b.this.f19377c;
                    if (aTBidRequestInfoListener != null) {
                        aTBidRequestInfoListener.onSuccess(gDTBidRequestInfo);
                        return;
                    }
                    return;
                }
                ATBidRequestInfoListener aTBidRequestInfoListener2 = C5386b.this.f19377c;
                if (aTBidRequestInfoListener2 != null) {
                    aTBidRequestInfoListener2.onFailed(ATBidRequestInfo.BIDTOKEN_EMPTY_ERROR_TYPE);
                }
            }
        }

        public C5386b(Map map, Map map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
            this.f19375a = map;
            this.f19376b = map2;
            this.f19377c = aTBidRequestInfoListener;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            ATBidRequestInfoListener aTBidRequestInfoListener = this.f19377c;
            if (aTBidRequestInfoListener != null) {
                aTBidRequestInfoListener.onFailed(ATBidRequestInfo.INIT_ERROR_TYPE);
            }
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            GDTATInitManager.this.runOnThreadPool(new a());
        }
    }

    private GDTATInitManager() {
    }

    public static GDTATInitManager getInstance() {
        if (f19360k == null) {
            synchronized (GDTATInitManager.class) {
                try {
                    if (f19360k == null) {
                        f19360k = new GDTATInitManager();
                    }
                } finally {
                }
            }
        }
        return f19360k;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getActivityStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.qq.e.ads.ADActivity");
        arrayList.add("com.qq.e.ads.PortraitADActivity");
        arrayList.add("com.qq.e.ads.LandscapeADActivity");
        arrayList.add("com.qq.e.ads.RewardvideoPortraitADActivity");
        arrayList.add("com.qq.e.ads.RewardvideoLandscapeADActivity");
        return arrayList;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "4.690.1560.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "Tencent";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.qq.e.ads.ADActivity";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return GDTATConst.getNetworkVersion();
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getServiceStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.qq.e.comm.DownloadService");
        return arrayList;
    }

    public synchronized void initSDK(Context context, Map<String, Object> map) {
        initSDK(context, map, null);
    }

    public boolean isPlayMute(int i) {
        Boolean bool = ATSDKGlobalSetting.isGlobalMute;
        return bool != null ? bool.booleanValue() : i == 1;
    }

    public void setExtraUserData(Map<String, Object> map) {
        try {
            HashMap map2 = new HashMap();
            Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(8);
            if (boolIsShakeEnabled != null) {
                map2.put("sensor_ts", boolIsShakeEnabled.booleanValue() ? "1" : "0");
            }
            if (map != null) {
                Object obj = map.get("lng");
                if (obj instanceof String) {
                    map2.put("lng", (String) obj);
                }
                Object obj2 = map.get("lat");
                if (obj2 instanceof String) {
                    map2.put("lat", (String) obj2);
                }
                Object obj3 = map.get(GDTATConst.EXTRA_DATA.LOC_TIME);
                if (obj3 instanceof String) {
                    map2.put(GDTATConst.EXTRA_DATA.LOC_TIME, (String) obj3);
                }
                Object obj4 = map.get(GDTATConst.EXTRA_DATA.WXOPENID);
                if (obj4 instanceof String) {
                    map2.put(GDTATConst.EXTRA_DATA.WXOPENID, (String) obj4);
                }
            }
            Log.i(TAG, "GlobalSetting.setExtraUserData():" + map2);
            if (map2.isEmpty()) {
                return;
            }
            GlobalSetting.setExtraUserData(map2);
        } catch (Exception unused) {
        }
    }

    public void setGDTATCustomController(GDTATCustomController gDTATCustomController) {
        if (gDTATCustomController != null) {
            GlobalSetting.setAgreePrivacyStrategy(gDTATCustomController.getAgreePrivacyStrategy());
            try {
                HashMap map = new HashMap();
                map.put(o0O0o.o00Oo, Boolean.valueOf(gDTATCustomController.isCanUseMacAddress()));
                map.put("android_id", Boolean.valueOf(gDTATCustomController.isCanUseAndroidId()));
                map.put("device_id", Boolean.valueOf(gDTATCustomController.isCanUseDeviceId()));
                GlobalSetting.setAgreeReadPrivacyInfo(map);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16233b() {
        this.f19363c.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m16235c() {
        this.f19362b.clear();
    }

    @Override // com.anythink.core.api.ATInitMediation
    public synchronized void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        try {
            this.f19370j = ATSDK.getPersionalizedAdStatus();
        } catch (Throwable unused) {
        }
        try {
            if (this.f19370j == 2) {
                GlobalSetting.setPersonalizedState(1);
            } else {
                GlobalSetting.setPersonalizedState(0);
            }
            if (ATSDK.isNetworkLogDebug()) {
                Log.i(TAG, "GlobalSetting.getPersonalizedState():" + GlobalSetting.getPersonalizedState());
            }
            m16228a();
            if (this.f19366f) {
                if (mediationInitCallback != null) {
                    mediationInitCallback.onSuccess();
                }
                return;
            }
            synchronized (this.f19368h) {
                try {
                    if (this.f19367g.get()) {
                        if (mediationInitCallback != null) {
                            this.f19369i.add(mediationInitCallback);
                        }
                        return;
                    }
                    if (this.f19369i == null) {
                        this.f19369i = new ArrayList();
                    }
                    this.f19367g.set(true);
                    String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
                    if (mediationInitCallback != null) {
                        this.f19369i.add(mediationInitCallback);
                    }
                    if (map.containsKey(ATInitMediation.KEY_LOCAL)) {
                        this.f19364d = stringFromMap;
                    } else {
                        String str = this.f19364d;
                        if (str != null && !TextUtils.equals(str, stringFromMap)) {
                            checkToSaveInitData(getNetworkName(), map, this.f19364d);
                            this.f19364d = null;
                        }
                    }
                    GDTAdSdk.initWithoutStart(context.getApplicationContext(), stringFromMap);
                    GDTAdSdk.start(new C5385a());
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m16234b(Map map, Map<String, Object> map2) {
        try {
            map.put("meSrc", "299");
            Object obj = map2.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.MEDIATION_WF_ID);
            map.put("thrmei", obj != null ? obj.toString() : "");
        } catch (Exception unused) {
        }
        if (ATInitMediation.getIntFromMap(map2, "load_params_switch", 1) == 2) {
            map.toString();
            return true;
        }
        Object obj2 = map2.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.STACK_INFO);
        map.put("staIn", obj2 != null ? obj2.toString() : "");
        map.toString();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m16232a(String str, WeakReference weakReference) {
        try {
            this.f19361a.put(str, weakReference);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16231a(String str, RewardVideoAD rewardVideoAD) {
        this.f19362b.clear();
        this.f19362b.put(str, rewardVideoAD);
    }

    /* JADX INFO: renamed from: a */
    public void m16230a(String str, UnifiedInterstitialAD unifiedInterstitialAD) {
        this.f19363c.clear();
        this.f19363c.put(str, unifiedInterstitialAD);
    }

    /* JADX INFO: renamed from: a */
    public void m16228a() {
        try {
            for (Map.Entry<String, WeakReference> entry : this.f19361a.entrySet()) {
                if (entry.getValue().get() == null) {
                    this.f19361a.remove(entry.getKey());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16221a(boolean z, String str, String str2) {
        synchronized (this.f19368h) {
            try {
                int size = this.f19369i.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.f19369i.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str + " | " + str2);
                        }
                    }
                }
                this.f19369i.clear();
                this.f19367g.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m16225a(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public void m16229a(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        getInstance().initSDK(context, map, new C5386b(map, map2, aTBidRequestInfoListener));
    }

    /* JADX INFO: renamed from: a */
    public LoadAdParams m16226a(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        if (!m16234b(map2, map)) {
            return null;
        }
        LoadAdParams loadAdParams = new LoadAdParams();
        loadAdParams.setDevExtra(map2);
        return loadAdParams;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m16227a(Map<String, Object> map, Map<String, Object> map2) {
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
            } catch (Throwable unused) {
            }
        }
        return map2;
    }
}
