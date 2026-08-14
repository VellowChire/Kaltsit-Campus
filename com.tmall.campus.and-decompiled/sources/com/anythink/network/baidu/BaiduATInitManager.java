package com.anythink.network.baidu;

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
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.baidu.mobads.sdk.api.BDAdConfig;
import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.FullScreenVideoAd;
import com.baidu.mobads.sdk.api.MobadsPermissionSettings;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.RewardVideoAd;
import com.baidu.mobads.sdk.api.SplashAd;
import com.varbto.utils.api.UtilConst;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATInitManager extends ATInitMediation {

    /* JADX INFO: renamed from: h */
    private static final String f19098h = "BaiduATInitManager";

    /* JADX INFO: renamed from: i */
    private static volatile BaiduATInitManager f19099i = null;

    /* JADX INFO: renamed from: j */
    protected static final String f19100j = "AT_BAIDU_C2S_";

    /* JADX INFO: renamed from: a */
    Map<String, Map<String, BaiduATBiddingInfo>> f19101a;

    /* JADX INFO: renamed from: c */
    private BDAdConfig.Builder f19103c;

    /* JADX INFO: renamed from: e */
    private String f19105e;

    /* JADX INFO: renamed from: f */
    private boolean f19106f;

    /* JADX INFO: renamed from: b */
    boolean f19102b = false;

    /* JADX INFO: renamed from: d */
    int f19104d = 0;

    /* JADX INFO: renamed from: g */
    private final Object f19107g = new Object();

    public interface InitCallback {
        void onError(Throwable th);

        void onSuccess();
    }

    private BaiduATInitManager() {
    }

    public static BaiduATInitManager getInstance() {
        if (f19099i == null) {
            synchronized (BaiduATInitManager.class) {
                try {
                    if (f19099i == null) {
                        f19099i = new BaiduATInitManager();
                    }
                } finally {
                }
            }
        }
        return f19099i;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m15988a(String str, Object obj, double d, Object obj2) {
        String str2;
        try {
            if (this.f19101a == null) {
                this.f19101a = new ConcurrentHashMap(3);
            }
            Map<String, BaiduATBiddingInfo> concurrentHashMap = this.f19101a.get(str);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>(2);
                this.f19101a.put(str, concurrentHashMap);
            }
            str2 = f19100j + UUID.randomUUID().toString();
            concurrentHashMap.put(str2, new BaiduATBiddingInfo(obj, d, obj2));
        } catch (Throwable th) {
            throw th;
        }
        return str2;
    }

    /* JADX INFO: renamed from: b */
    public synchronized BaiduATBiddingInfo m15993b(String str, String str2) {
        Map<String, BaiduATBiddingInfo> map;
        Map<String, Map<String, BaiduATBiddingInfo>> map2 = this.f19101a;
        if (map2 == null || (map = map2.get(str)) == null) {
            return null;
        }
        return map.remove(str2);
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "9.450.1.1";
    }

    public String getApp_id() {
        return this.f19105e;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "Baidu";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.baidu.mobads.sdk.api.BDAdConfig";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return BaiduATConst.getNetworkVersion();
    }

    public void initSDK(Context context, Map<String, Object> map) {
        initSDK(context, map, null);
    }

    public void setBDAdConfigBuilder(BDAdConfig.Builder builder) {
        this.f19103c = builder;
    }

    public void setBaiduATCustomController(BaiduATCustomController baiduATCustomController) {
        if (baiduATCustomController != null) {
            MobadsPermissionSettings.setPermissionReadDeviceID(baiduATCustomController.getPermissionReadDeviceID());
            MobadsPermissionSettings.setPermissionLocation(baiduATCustomController.getPermissionLocation());
            MobadsPermissionSettings.setPermissionStorage(baiduATCustomController.getPermissionStorage());
            MobadsPermissionSettings.setPermissionAppList(baiduATCustomController.getPermissionAppList());
            MobadsPermissionSettings.setPermissionOAID(baiduATCustomController.getPermissionOAID());
            MobadsPermissionSettings.setPermissionDeviceInfo(baiduATCustomController.getPermissionDeviceInfo());
            MobadsPermissionSettings.setPermissionAppUpdate(baiduATCustomController.getPermissionAppUpdate());
            MobadsPermissionSettings.setPermissionRunningApp(baiduATCustomController.getPermissionRunningApp());
            this.f19102b = true;
        }
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        initSDK(context, map, false, mediationInitCallback);
    }

    public void initSDK(Context context, Map<String, Object> map, boolean z, MediationInitCallback mediationInitCallback) {
        try {
            this.f19104d = ATSDK.getPersionalizedAdStatus();
        } catch (Throwable unused) {
        }
        MobadsPermissionSettings.setLimitPersonalAds(this.f19104d == 2);
        if (!this.f19102b) {
            MobadsPermissionSettings.setPermissionReadDeviceID(true);
            MobadsPermissionSettings.setPermissionOAID(true);
            MobadsPermissionSettings.setPermissionAppList(true);
            MobadsPermissionSettings.setPermissionStorage(true);
            MobadsPermissionSettings.setPermissionLocation(true);
        }
        if (ATSDK.isNetworkLogDebug()) {
            Log.i("BaiduATInitManager", "MobadsPermissionSettings.getLimitPersonalAdsStatus():" + MobadsPermissionSettings.getLimitPersonalAdsStatus());
        }
        if (this.f19106f) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        synchronized (this.f19107g) {
            try {
                if (this.f19106f) {
                    if (mediationInitCallback != null) {
                        mediationInitCallback.onSuccess();
                    }
                    return;
                }
                this.f19105e = (String) map.get("app_id");
                try {
                    String string = "";
                    Object obj = map.get(ATAdConst.KEY.WECHAT_APPID);
                    if (obj != null) {
                        string = obj.toString();
                    }
                    if (this.f19103c == null) {
                        this.f19103c = new BDAdConfig.Builder();
                    }
                    this.f19103c.setAppsid(this.f19105e);
                    if (!TextUtils.isEmpty(string)) {
                        this.f19103c.setWXAppid(string);
                    }
                    this.f19103c.build(context).init();
                    this.f19106f = true;
                    if (mediationInitCallback != null) {
                        mediationInitCallback.onSuccess();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    if (mediationInitCallback != null) {
                        mediationInitCallback.onFail(th.getMessage());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15987b(String str, RequestParameters.Builder builder, Map<String, Object> map) {
        try {
            Object obj = map.get(BaiduATConst.REQUEST_PARAMS_CUST_EXT);
            if (obj != null && (obj instanceof Map)) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    try {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if ((key instanceof String) && (value instanceof String)) {
                            if (ATSDK.isNetworkLogDebug()) {
                                Log.i(f19098h, "placementId=" + str + ", addCustExt: " + key + " - " + value);
                            }
                            builder.addCustExt((String) key, (String) value);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Object obj2 = map.get(BaiduATConst.REQUEST_PARAMS_EXT);
            if (obj2 == null || !(obj2 instanceof Map)) {
                return;
            }
            for (Map.Entry entry2 : ((Map) obj2).entrySet()) {
                try {
                    Object key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if ((key2 instanceof String) && (value2 instanceof String)) {
                        if (ATSDK.isNetworkLogDebug()) {
                            Log.i(f19098h, "placementId=" + str + ", addExtra: " + key2 + " - " + value2);
                        }
                        builder.addExtra((String) key2, (String) value2);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m15991a(String str, String str2) {
        Map<String, BaiduATBiddingInfo> map;
        Map<String, Map<String, BaiduATBiddingInfo>> map2 = this.f19101a;
        if (map2 != null && (map = map2.get(str)) != null) {
            map.remove(str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15990a(String str, RequestParameters.Builder builder, Map<String, Object> map, Map<String, Object> map2) {
        m15987b(str, builder, map2);
        m15986a(str, builder, map);
    }

    /* JADX INFO: renamed from: a */
    private void m15986a(String str, RequestParameters.Builder builder, Map<String, Object> map) {
        int intFromMap = ATInitMediation.getIntFromMap(map, "bd_a", -1);
        int intFromMap2 = ATInitMediation.getIntFromMap(map, "bd_b", -1);
        int intFromMap3 = ATInitMediation.getIntFromMap(map, "bd_c", -1);
        int intFromMap4 = ATInitMediation.getIntFromMap(map, "bd_s", -1);
        if (intFromMap != -1) {
            builder.addCustExt("A", String.valueOf(intFromMap));
        }
        if (intFromMap2 != -1) {
            builder.addCustExt(UtilConst.CRASH_CAT_B, String.valueOf(intFromMap2));
        }
        if (intFromMap3 != -1) {
            builder.addCustExt(UtilConst.CRASH_CAT_C, String.valueOf(intFromMap3));
        }
        if (intFromMap4 != -1) {
            builder.addCustExt("S", String.valueOf(intFromMap4));
        }
        map.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m15992a(boolean z, Object obj, ATCustomLoadListener aTCustomLoadListener, ATBiddingListener aTBiddingListener) {
        String eCPMLevel;
        double d;
        try {
            if (z) {
                if (obj instanceof RewardVideoAd) {
                    eCPMLevel = ((RewardVideoAd) obj).getECPMLevel();
                } else if (obj instanceof FullScreenVideoAd) {
                    eCPMLevel = ((FullScreenVideoAd) obj).getECPMLevel();
                } else if (obj instanceof ExpressInterstitialAd) {
                    eCPMLevel = ((ExpressInterstitialAd) obj).getECPMLevel();
                } else {
                    eCPMLevel = obj instanceof SplashAd ? ((SplashAd) obj).getECPMLevel() : "";
                }
                if (TextUtils.isEmpty(eCPMLevel)) {
                    eCPMLevel = "0";
                }
                try {
                    d = Double.parseDouble(eCPMLevel);
                } catch (Throwable th) {
                    th.printStackTrace();
                    d = 0.0d;
                }
                if (aTBiddingListener instanceof ATBiddingListenerExt) {
                    ((ATBiddingListenerExt) aTBiddingListener).onC2SBiddingResultWithData(ATBiddingResult.success(d, System.currentTimeMillis() + "", new BaiduATBiddingNotice(obj), ATAdConst.CURRENCY.RMB_CENT), null);
                    return;
                }
                return;
            }
            if (aTCustomLoadListener instanceof ATCustomLoadListenerExt) {
                ((ATCustomLoadListenerExt) aTCustomLoadListener).onAdDataLoadedWithAds(new BaseAd[0]);
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m15989a(Object obj, Map<String, Object> map) {
        if (obj != null) {
            if (map == null) {
                try {
                    map = new HashMap();
                } catch (Throwable unused) {
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("request_id", obj.toString());
            map.put("nw_extra_info", jSONObject);
        }
        return map;
    }
}
