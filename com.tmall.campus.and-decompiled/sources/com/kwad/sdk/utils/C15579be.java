package com.kwad.sdk.utils;

import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.api.KsCustomController;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.p1107d.C14991a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.internal.api.C15367a;
import com.kwad.sdk.service.ServiceProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.utils.be */
/* JADX INFO: loaded from: classes5.dex */
public final class C15579be {
    public static volatile int bqb;

    /* JADX INFO: renamed from: We */
    private static boolean m71081We() {
        if (!C14250a.f59543pe.booleanValue()) {
            return false;
        }
        C14513d.m67002f(DevelopMangerComponents.class);
        return false;
    }

    public static boolean readLocationDisable() {
        KsCustomController ksCustomController;
        if (m71081We()) {
            return true;
        }
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                if (!ksCustomController.canReadLocation()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: Wf */
    public static C15367a m71082Wf() {
        KsCustomController ksCustomController;
        C15367a c15367aM70053p;
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return null;
            }
            try {
                c15367aM70053p = C15367a.m70053p(ksCustomController.getKsLocation());
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
                c15367aM70053p = null;
            }
            return c15367aM70053p != null ? c15367aM70053p : C15367a.m70052a(ksCustomController.getLocation());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean usePhoneStateDisable() {
        KsCustomController ksCustomController;
        if (m71081We()) {
            return true;
        }
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                if (!ksCustomController.canUsePhoneState()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String getDevImei() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                return ksCustomController.getImei();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String[] getDevImeis() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                return ksCustomController.getImeis();
            }
        } catch (Throwable unused) {
        }
        return new String[]{"", ""};
    }

    public static String getDevAndroidId() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                return ksCustomController.getAndroidId();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean useMacAddressDisable() {
        KsCustomController ksCustomController;
        if (m71081We()) {
            return true;
        }
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                if (!ksCustomController.canUseMacAddress()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String getDevMacAddress() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                return ksCustomController.getMacAddress();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean useOaidDisable() {
        KsCustomController ksCustomController;
        if (m71081We()) {
            return true;
        }
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                if (!ksCustomController.canUseOaid()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String getDevOaid() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                return ksCustomController.getOaid();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean useNetworkStateDisable() {
        KsCustomController ksCustomController;
        if (m71081We()) {
            return true;
        }
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                if (!ksCustomController.canUseNetworkState()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean useStoragePermissionDisable() {
        KsCustomController ksCustomController;
        if (m71081We()) {
            return true;
        }
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                if (!ksCustomController.canUseStoragePermission()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean readInstalledPackagesDisable() {
        KsCustomController ksCustomController;
        if (m71081We()) {
            return true;
        }
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                if (!ksCustomController.canReadInstalledPackages()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static List<String> getDevInstalledPackages() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                return ksCustomController.getInstalledPackages();
            }
        } catch (Throwable unused) {
        }
        return new ArrayList();
    }

    public static boolean useSensorManagerDisable() {
        if (m71083Wg()) {
            return true;
        }
        return bqb == -1;
    }

    /* JADX INFO: renamed from: Wg */
    private static boolean m71083Wg() {
        if (!C14991a.f59609pe.booleanValue()) {
            return false;
        }
        try {
            C14513d.m67002f(DevelopMangerComponents.class);
        } catch (Throwable unused) {
        }
        return false;
    }
}
