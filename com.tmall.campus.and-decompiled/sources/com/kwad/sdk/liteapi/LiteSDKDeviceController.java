package com.kwad.sdk.liteapi;

import android.location.Location;
import androidx.annotation.Keep;
import com.kwad.sdk.api.KsCustomController;
import com.kwad.sdk.api.SdkConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class LiteSDKDeviceController {
    public static boolean readLocationDisable() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return false;
            }
            return !ksCustomController.canReadLocation();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Location getDevLocation() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return null;
            }
            return ksCustomController.getLocation();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean usePhoneStateDisable() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return false;
            }
            return !ksCustomController.canUsePhoneState();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String getDevImei() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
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
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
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
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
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
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return false;
            }
            return !ksCustomController.canUseMacAddress();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String getDevMacAddress() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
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
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return false;
            }
            return !ksCustomController.canUseOaid();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String getDevOaid() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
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
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return false;
            }
            return !ksCustomController.canUseNetworkState();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean useStoragePermissionDisable() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return false;
            }
            return !ksCustomController.canUseStoragePermission();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean readInstalledPackagesDisable() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig == null || (ksCustomController = sDKConfig.ksCustomController) == null) {
                return false;
            }
            return !ksCustomController.canReadInstalledPackages();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static List<String> getDevInstalledPackages() {
        KsCustomController ksCustomController;
        try {
            SdkConfig sDKConfig = InputParamHolder.getSDKConfig();
            if (sDKConfig != null && (ksCustomController = sDKConfig.ksCustomController) != null) {
                return ksCustomController.getInstalledPackages();
            }
        } catch (Throwable unused) {
        }
        return new ArrayList();
    }
}
