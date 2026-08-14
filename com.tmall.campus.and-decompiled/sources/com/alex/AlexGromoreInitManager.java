package com.alex;

import android.content.Context;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.network.toutiao.TTATInitManager;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfig;
import java.lang.reflect.Constructor;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AlexGromoreInitManager extends ATInitMediation {

    /* JADX INFO: renamed from: f */
    private static final String f4285f = "AlexGromoreInitManager";

    /* JADX INFO: renamed from: g */
    private static volatile AlexGromoreInitManager f4286g;

    /* JADX INFO: renamed from: a */
    MediationConfig.Builder f4287a;

    /* JADX INFO: renamed from: b */
    TTCustomController f4288b;

    /* JADX INFO: renamed from: d */
    private final String f4290d = "com.anythink.network.toutiao.TTATInitManager";

    /* JADX INFO: renamed from: e */
    private boolean f4291e = false;

    /* JADX INFO: renamed from: c */
    private boolean f4289c = true;

    private AlexGromoreInitManager() {
        m1836b();
    }

    /* JADX INFO: renamed from: a */
    private Object m1835a() {
        try {
            String str = TTATInitManager.TAG;
            Constructor declaredConstructor = TTATInitManager.class.asSubclass(ATInitMediation.class).getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            ATInitMediation aTInitMediation = (ATInitMediation) declaredConstructor.newInstance(new Object[0]);
            return aTInitMediation.getClass().getMethod("getInstance", new Class[0]).invoke(aTInitMediation, new Object[0]);
        } catch (Throwable th) {
            if (ATSDK.isNetworkLogDebug()) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m1836b() {
        try {
            Object objM1835a = m1835a();
            Object objInvoke = objM1835a.getClass().getMethod("isMediationCSJ", new Class[0]).invoke(objM1835a, new Object[0]);
            if (objInvoke instanceof Boolean) {
                this.f4291e = ((Boolean) objInvoke).booleanValue();
            }
        } catch (Throwable th) {
            if (ATSDK.isNetworkLogDebug()) {
                th.printStackTrace();
            }
        }
    }

    public static AlexGromoreInitManager getInstance() {
        if (f4286g == null) {
            synchronized (AlexGromoreInitManager.class) {
                try {
                    if (f4286g == null) {
                        f4286g = new AlexGromoreInitManager();
                    }
                } finally {
                }
            }
        }
        return f4286g;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    public MediationConfig.Builder getMediationConfigBuilder() {
        return this.f4287a;
    }

    public TTCustomController getTtCustomController() {
        return this.f4288b;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
    }

    public boolean isOpenDirectDownload() {
        return this.f4289c;
    }

    public void setIsOpenDirectDownload(boolean z) {
        this.f4289c = z;
        if (this.f4291e) {
            try {
                Object objM1835a = m1835a();
                objM1835a.getClass().getMethod("setIsOpenDirectDownload", Boolean.TYPE).invoke(objM1835a, Boolean.valueOf(z));
            } catch (Throwable unused) {
            }
        }
    }

    public void setMediationConfigBuilder(MediationConfig.Builder builder) {
        this.f4287a = builder;
        if (this.f4291e) {
            try {
                Object objM1835a = m1835a();
                objM1835a.getClass().getMethod("setMediationConfigBuilder", MediationConfig.Builder.class).invoke(objM1835a, builder);
            } catch (Throwable unused) {
            }
        }
    }

    public void setTtCustomController(TTCustomController tTCustomController) {
        this.f4288b = tTCustomController;
        if (this.f4291e) {
            try {
                Object objM1835a = m1835a();
                objM1835a.getClass().getMethod("setTtCustomController", TTCustomController.class).invoke(objM1835a, tTCustomController);
            } catch (Throwable unused) {
            }
        }
    }
}
