package com.anythink.network.octopus;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATDeviceUtils;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.MediationInitCallback;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.OctopusAdSdkController;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATInitManager extends ATInitMediation {

    /* JADX INFO: renamed from: e */
    private static final String f19880e = "ZyATInitManager";

    /* JADX INFO: renamed from: f */
    private static ZyATInitManager f19881f;

    /* JADX INFO: renamed from: b */
    private List<MediationInitCallback> f19883b;

    /* JADX INFO: renamed from: d */
    private OctopusAdSdkController f19885d;
    public boolean mHasInit;

    /* JADX INFO: renamed from: a */
    private final Object f19882a = new Object();

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f19884c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATInitManager$a */
    public class C5489a extends OctopusAdSdkController {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f19886a;

        public C5489a(boolean z) {
            this.f19886a = z;
        }

        @Override // com.octopus.p1218ad.OctopusAdSdkController
        public String getOaid() {
            return ATDeviceUtils.getOaid();
        }

        @Override // com.octopus.p1218ad.OctopusAdSdkController
        public boolean isCanShake() {
            return this.f19886a;
        }
    }

    private ZyATInitManager() {
    }

    /* JADX INFO: renamed from: a */
    private void m16704a(boolean z, String str, String str2) {
        synchronized (this.f19882a) {
            try {
                int size = this.f19883b.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.f19883b.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str + " | " + str2);
                        }
                    }
                }
                this.f19883b.clear();
                this.f19884c.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ZyATInitManager getInstance() {
        if (f19881f == null) {
            synchronized (ZyATInitManager.class) {
                try {
                    if (f19881f == null) {
                        f19881f = new ZyATInitManager();
                    }
                } finally {
                }
            }
        }
        return f19881f;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "2.6.5.7.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "Octopus";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.octopus.ad.Octopus";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return Octopus.getSdkVersion();
    }

    @Override // com.anythink.core.api.ATInitMediation
    public List getServiceStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.octopus.ad.DownloadService");
        return arrayList;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        if (this.mHasInit) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        synchronized (this.f19882a) {
            try {
                if (this.f19884c.get()) {
                    if (mediationInitCallback != null) {
                        this.f19883b.add(mediationInitCallback);
                    }
                    return;
                }
                if (this.f19883b == null) {
                    this.f19883b = new ArrayList();
                }
                this.f19884c.set(true);
                if (mediationInitCallback != null) {
                    this.f19883b.add(mediationInitCallback);
                }
                String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
                Thread.currentThread().getName();
                if (TextUtils.isEmpty(stringFromMap)) {
                    m16704a(false, "", "Octopus init failed: app_id is empty");
                    return;
                }
                try {
                    Octopus.setLimitPersonalAds(ATSDK.getPersionalizedAdStatus() == 2);
                } catch (Throwable unused) {
                }
                Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(96);
                boolean z = boolIsShakeEnabled == null || boolIsShakeEnabled.booleanValue();
                try {
                    if (this.f19885d == null) {
                        this.f19885d = new C5489a(z);
                    }
                    Octopus.init(context, stringFromMap, this.f19885d);
                    this.mHasInit = true;
                    m16704a(true, null, null);
                } catch (Throwable th) {
                    m16704a(false, "", th.getMessage());
                }
            } finally {
            }
        }
    }

    public void setOctopusAdSdkController(OctopusAdSdkController octopusAdSdkController) {
        this.f19885d = octopusAdSdkController;
    }
}
