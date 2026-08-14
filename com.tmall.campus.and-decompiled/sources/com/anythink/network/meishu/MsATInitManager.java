package com.anythink.network.meishu;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATDeviceUtils;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.MediationInitCallback;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.MSAdConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class MsATInitManager extends ATInitMediation {
    public static String CHANNEL = "3718";

    /* JADX INFO: renamed from: g */
    private static final String f19736g = "MsATInitManager";

    /* JADX INFO: renamed from: h */
    private static MsATInitManager f19737h;

    /* JADX INFO: renamed from: b */
    private List<MediationInitCallback> f19739b;

    /* JADX INFO: renamed from: c */
    private boolean f19740c;

    /* JADX INFO: renamed from: e */
    private MSAdConfig.CustomController f19742e;

    /* JADX INFO: renamed from: f */
    private MSAdConfig.Builder f19743f;

    /* JADX INFO: renamed from: a */
    private final Object f19738a = new Object();

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f19741d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATInitManager$a */
    public class C5459a extends MSAdConfig.CustomController {
        public C5459a() {
        }

        @Override // com.meishu.sdk.core.MSAdConfig.CustomController
        public String getOaid() {
            return ATDeviceUtils.getOaid();
        }
    }

    private MsATInitManager() {
    }

    /* JADX INFO: renamed from: a */
    private void m16573a(boolean z, String str, String str2) {
        synchronized (this.f19738a) {
            try {
                int size = this.f19739b.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.f19739b.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str + " | " + str2);
                        }
                    }
                }
                this.f19739b.clear();
                this.f19741d.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static MsATInitManager getInstance() {
        if (f19737h == null) {
            synchronized (MsATInitManager.class) {
                try {
                    if (f19737h == null) {
                        f19737h = new MsATInitManager();
                    }
                } finally {
                }
            }
        }
        return f19737h;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "2.5.13.0.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "Meishu";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.meishu.sdk.core.AdSdk";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return AdSdk.getVersionName();
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        if (this.f19740c) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        synchronized (this.f19738a) {
            try {
                if (this.f19741d.get()) {
                    if (mediationInitCallback != null) {
                        this.f19739b.add(mediationInitCallback);
                    }
                    return;
                }
                if (this.f19739b == null) {
                    this.f19739b = new ArrayList();
                }
                this.f19741d.set(true);
                if (mediationInitCallback != null) {
                    this.f19739b.add(mediationInitCallback);
                }
                String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
                int intFromMap = ATInitMediation.getIntFromMap(map, "secure", 2);
                if (TextUtils.isEmpty(stringFromMap)) {
                    m16573a(false, "", "ms init failed: app_id is empty");
                    return;
                }
                try {
                    if (this.f19743f == null) {
                        this.f19743f = new MSAdConfig.Builder();
                    }
                    this.f19743f.appId(stringFromMap).enableDebug(ATSDK.isNetworkLogDebug()).setUseMediation(false).secure(intFromMap).downloadConfirm(1);
                    String stringFromMap2 = ATInitMediation.getStringFromMap(map, ATAdConst.KEY.WECHAT_APPID);
                    if (!TextUtils.isEmpty(stringFromMap2)) {
                        this.f19743f.setWxAppid(stringFromMap2);
                    }
                    MSAdConfig.CustomController customController = this.f19742e;
                    if (customController != null) {
                        this.f19743f.customController(customController);
                    } else {
                        this.f19743f.customController(new C5459a());
                    }
                    MSAdConfig mSAdConfigBuild = this.f19743f.build();
                    Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(93);
                    if (boolIsShakeEnabled != null) {
                        if (boolIsShakeEnabled.booleanValue()) {
                            mSAdConfigBuild.clearDisableSensor(1);
                            mSAdConfigBuild.clearDisableSensor(9);
                            mSAdConfigBuild.clearDisableSensor(4);
                        } else {
                            mSAdConfigBuild.disableSensorType(1);
                            mSAdConfigBuild.disableSensorType(9);
                            mSAdConfigBuild.disableSensorType(4);
                        }
                    }
                    AdSdk.init(context.getApplicationContext(), mSAdConfigBuild);
                    this.f19740c = true;
                    m16573a(true, null, null);
                } catch (Throwable th) {
                    m16573a(false, "", th.getMessage());
                }
            } finally {
            }
        }
    }

    public void setCustomController(MSAdConfig.CustomController customController) {
        this.f19742e = customController;
    }

    public void setMSAdConfigBuilder(MSAdConfig.Builder builder) {
        this.f19743f = builder;
    }
}
