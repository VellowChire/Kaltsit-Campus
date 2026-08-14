package com.anythink.network.adx;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.ATUserDeviceInfo;
import com.anythink.core.api.MediationInitCallback;
import com.smartdigimkt.sdk.api.ISDMAdManager;
import com.smartdigimkt.sdk.api.IntegrationCheckListener;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMInitConfig;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.api.SDMSetting;
import com.smartdigimkt.sdk.api.SDMUserDeviceInfo;
import com.smartdigimkt.sdk.api.format.SDMAdHandler;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdxATInitManager extends ATInitMediation {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* JADX INFO: renamed from: e */
    private static String f19004e = "AdxATInitManager";

    /* JADX INFO: renamed from: f */
    private static volatile AdxATInitManager f19005f;

    /* JADX INFO: renamed from: a */
    private boolean f19006a;

    /* JADX INFO: renamed from: c */
    private List<MediationInitCallback> f19008c;

    /* JADX INFO: renamed from: b */
    private AtomicBoolean f19007b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private final Object f19009d = new Object();

    /* JADX INFO: renamed from: com.anythink.network.adx.AdxATInitManager$a */
    public class C5321a implements IntegrationCheckListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MediationInitCallback f19010a;

        public C5321a(MediationInitCallback mediationInitCallback) {
            this.f19010a = mediationInitCallback;
        }

        @Override // com.smartdigimkt.sdk.api.IntegrationCheckListener
        public void onValidationFail(String str) {
            MediationInitCallback mediationInitCallback = this.f19010a;
            if (mediationInitCallback != null) {
                mediationInitCallback.onFail(str);
            }
        }

        @Override // com.smartdigimkt.sdk.api.IntegrationCheckListener
        public void onValidationSucceed() {
            MediationInitCallback mediationInitCallback = this.f19010a;
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.adx.AdxATInitManager$b */
    public class C5322b implements SDMSDK.InitCallBack {
        public C5322b() {
        }

        @Override // com.smartdigimkt.sdk.api.SDMSDK.InitCallBack
        public void fail(String str) {
            String unused = AdxATInitManager.f19004e;
            AdxATInitManager.this.m15917a(false, str);
        }

        @Override // com.smartdigimkt.sdk.api.SDMSDK.InitCallBack
        public void success() {
            AdxATInitManager.this.f19006a = true;
            AdxATInitManager.this.m15917a(true, "");
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.adx.AdxATInitManager$c */
    public class C5323c implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f19013a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19014b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f19015c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ATBidRequestInfoListener f19016d;

        /* JADX INFO: renamed from: com.anythink.network.adx.AdxATInitManager$c$a */
        public class a implements ISDMAdManager.BidTokenCallBack {
            public a() {
            }

            @Override // com.smartdigimkt.sdk.api.ISDMAdManager.BidTokenCallBack
            public void onComplete(JSONObject jSONObject) {
                if (jSONObject == null) {
                    C5323c.this.f19016d.onFailed("Adx getBidTokenJSONObject fail");
                    return;
                }
                AdxBidRequestInfo adxBidRequestInfo = new AdxBidRequestInfo(jSONObject);
                C5323c c5323c = C5323c.this;
                adxBidRequestInfo.fillLocalExtra(c5323c.f19014b, c5323c.f19015c);
                C5323c.this.f19016d.onSuccess(adxBidRequestInfo);
            }
        }

        public C5323c(Map map, Map map2, boolean z, ATBidRequestInfoListener aTBidRequestInfoListener) {
            this.f19013a = map;
            this.f19014b = map2;
            this.f19015c = z;
            this.f19016d = aTBidRequestInfoListener;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            ATBidRequestInfoListener aTBidRequestInfoListener = this.f19016d;
            if (aTBidRequestInfoListener != null) {
                aTBidRequestInfoListener.onFailed(str);
            }
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            SDMSDK.getInstance().getSDMAdManager().getBidTokenJSONObject(this.f19013a, new a());
        }
    }

    /* JADX INFO: renamed from: b */
    private SDMUserDeviceInfo m15920b(Map<String, Object> map) {
        Object obj = map.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_USER_DEVICE_INFO);
        if (!(obj instanceof ATUserDeviceInfo)) {
            return null;
        }
        ATUserDeviceInfo aTUserDeviceInfo = (ATUserDeviceInfo) obj;
        SDMUserDeviceInfo sDMUserDeviceInfo = new SDMUserDeviceInfo();
        sDMUserDeviceInfo.setDevGaid(aTUserDeviceInfo.getDevGaid());
        sDMUserDeviceInfo.setDevImei(aTUserDeviceInfo.getDevImei());
        sDMUserDeviceInfo.setDevOaid(aTUserDeviceInfo.getDevOaid());
        sDMUserDeviceInfo.setDevUID2Token(aTUserDeviceInfo.getDevUID2Token());
        return sDMUserDeviceInfo;
    }

    public static AdxATInitManager getInstance() {
        if (f19005f == null) {
            synchronized (AdxATInitManager.class) {
                try {
                    if (f19005f == null) {
                        f19005f = new AdxATInitManager();
                    }
                } finally {
                }
            }
        }
        return f19005f;
    }

    /* JADX INFO: renamed from: c */
    public void m15922c(Map<String, Object> map) {
        SDMSetting setting = SDMSDK.getInstance().getSetting();
        Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(66);
        if (boolIsShakeEnabled != null) {
            if (boolIsShakeEnabled.booleanValue()) {
                setting.undeniedUploadDeviceInfo("sensor_deny");
            } else {
                setting.deniedUploadDeviceInfo("sensor_deny");
            }
        }
        setting.setPersonalizedAdStatus(ATSDK.getPersionalizedAdStatus());
        Object obj = map.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_EXCLUDE_PKG_LIST);
        if (obj == null || !(obj instanceof List)) {
            return;
        }
        try {
            setting.setExcludePkgList((List) obj);
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "6.5.68.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "Adx";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.smartdigimkt.sdk.api.SDMSDK";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return SDMSDK.getInstance().getSDKVersion();
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getResourceStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("sdm_myoffer_full_screen");
        arrayList.add("sdm_myoffer_splash_ad_layout_asseblem_vertical_port");
        return arrayList;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        if (ATInitMediation.getIntFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PRECHECK_MODE, 0) == 1) {
            m15915a(context, map);
            SDMSDK.getInstance().integrationChecking(context, map, new C5321a(mediationInitCallback));
            return;
        }
        m15922c(map);
        if (this.f19006a) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        synchronized (this.f19009d) {
            try {
                if (this.f19008c == null) {
                    this.f19008c = new ArrayList();
                }
                if (mediationInitCallback != null) {
                    this.f19008c.add(mediationInitCallback);
                }
                if (this.f19007b.get()) {
                    return;
                }
                this.f19007b.set(true);
                m15915a(context, map);
                SDMInitConfig.Builder builder = new SDMInitConfig.Builder(ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_APP_ID, ""), ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_APP_KEY, ""));
                String bundleName = getBundleName();
                if (!TextUtils.isEmpty(bundleName)) {
                    builder.setBundleName(bundleName);
                }
                String stringFromMap = ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_SYSTEM_DEV_FRAMEWORK_TYPE);
                if (!TextUtils.isEmpty(stringFromMap)) {
                    builder.setSystemDevFrameworkType(stringFromMap);
                }
                builder.setExtraMap(map);
                SDMSDK.getInstance().init(context, builder.build());
                SDMSDK.getInstance().start(new C5322b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void notifyWLInfo(int i, Map<String, Object> map, SDMAdHandler sDMAdHandler) {
        if (map == null || map.isEmpty() || sDMAdHandler == null) {
            return;
        }
        if (i == 1) {
            sDMAdHandler.notifyWin(new SDMWinInfo(0.0d, SDMAdConst.CURRENCY.USD, map));
        } else if (i == 2) {
            sDMAdHandler.notifyLoss(new SDMLossInfo(SDMLossInfo.LOSS_REASON.LOSS_TO_NORMAL, 0.0d, SDMAdConst.CURRENCY.USD, map));
        }
    }

    @Override // com.anythink.core.api.ATInitMediation
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        SDMSetting setting;
        if (!z2 || (setting = SDMSDK.getInstance().getSetting()) == null || ATSDK.getGDPRDataLevel(context) == 2) {
            return true;
        }
        setting.setGDPRUploadDataLevel(context, ATSDK.getGDPRDataLevel(context));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15917a(boolean z, String str) {
        synchronized (this.f19009d) {
            try {
                int size = this.f19008c.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.f19008c.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str);
                        }
                    }
                }
                this.f19008c.clear();
                this.f19007b.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15921a(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener, boolean z) {
        getInstance().initSDK(context, map, new C5323c(map, map2, z, aTBidRequestInfoListener));
    }

    /* JADX INFO: renamed from: a */
    private void m15915a(Context context, Map<String, Object> map) {
        SDMSetting setting = SDMSDK.getInstance().getSetting();
        setting.setDebug(ATSDK.isNetworkLogDebug());
        setting.setUserDeviceInfo(m15920b(map));
        setting.deniedUploadDeviceInfo(m15919a(map));
        if (map.containsKey(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_LOCATION)) {
            Object obj = map.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_LOCATION);
            if (obj instanceof Location) {
                setting.setLocation((Location) obj);
            }
        }
        setting.setWxInstallStatus(ATInitMediation.getBooleanFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_WX_INSTALL_STATUS));
        setting.setEnableGetRunningAppProcesses(ATInitMediation.getBooleanFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_ENABLE_GET_RUNNING_APP_PROCESSES));
        setting.setEnableGetDeviceInfoInBg(ATInitMediation.getBooleanFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_ENABLE_GET_DEVICE_INFO_IN_BG));
        setting.setInspectInterval(ATInitMediation.getLongFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_INSPECT_INTERVAL));
        setting.setDelayInspectTime(ATInitMediation.getLongFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DELAY_INSPECT_TIME));
        if (ATSDK.getGDPRDataLevel(context) != 2) {
            setting.setGDPRUploadDataLevel(context, ATSDK.getGDPRDataLevel(context));
        }
        setting.setPersonalizedAdStatus(ATSDK.getPersionalizedAdStatus());
        setting.setWxAppId(ATInitMediation.getStringFromMap(map, ATAdConst.KEY.WECHAT_APPID));
        try {
            if (ATInitMediation.getBooleanFromMap(map, "app_coppa_switch")) {
                setting.setTagForChildDirectedTreatment(true);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private String[] m15919a(Map<String, Object> map) {
        if (map != null && map.containsKey(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DENNY_DEVICE_INFO)) {
            Object obj = map.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DENNY_DEVICE_INFO);
            if (obj instanceof String[]) {
                return (String[]) obj;
            }
        }
        return null;
    }
}
