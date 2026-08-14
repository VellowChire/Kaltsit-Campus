package com.alipay.camera.util;

import android.os.Build;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class ManufacturerPermissionChecker {
    private static final String HUAWEI_MANUFACTURE = "huawei";
    public static final int RESULT_PERMISSION_CAMERA_OPEN_ERROR = 1;
    public static final int RESULT_PERMISSION_OK = 0;
    public static final int RESULT_PERMISSION_RECEIVE_FRAME_OVERTIME = 2;
    public static final String TAG = "ManufacturerPermissionChecker";
    private static final String VIVO_MANUFACTURER = "vivo";
    private static boolean switcher = false;

    private static boolean huaweiCheckCameraPermission() {
        return true;
    }

    public static void setCheckerSwitcher(boolean z) {
        switcher = z;
    }

    public static int tryToFetchCameraPermissionStatus() {
        int i = 0;
        if (!switcher) {
            return 0;
        }
        String str = Build.MANUFACTURER;
        if ("vivo".equalsIgnoreCase(str) && !vivoCheckPermission("android.permission.CAMERA")) {
            i = 2;
        }
        if ("huawei".equalsIgnoreCase(str) && !huaweiCheckCameraPermission()) {
            i = 1;
        }
        MPaasLogger.m2337d(TAG, "tryToFetchCameraPermissionStatus result= " + i + " manufacture= " + str);
        return i;
    }

    public static void printClassFunctionsInfo(String str) {
        try {
            int i = 1;
            for (Method method : Class.forName(str).getDeclaredMethods()) {
                MPaasLogger.m2337d(TAG, "method idx: " + i + " method name:" + method);
                i++;
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static boolean vivoCheckPermission(String str) {
        boolean zBooleanValue = true;
        try {
            zBooleanValue = ((Boolean) Class.forName("com.vivo.services.security.client.VivoPermissionManager").getMethod("checkCallingVivoPermission", String.class).invoke(null, str)).booleanValue();
        } catch (ClassNotFoundException e) {
            MPaasLogger.m2338e(TAG, "vivoCheckPermission: " + e.getMessage());
        } catch (IllegalAccessException e2) {
            MPaasLogger.m2338e(TAG, "vivoCheckPermission: " + e2.getMessage());
        } catch (NoSuchMethodException e3) {
            MPaasLogger.m2338e(TAG, "vivoCheckPermission: " + e3.getMessage());
        } catch (InvocationTargetException e4) {
            MPaasLogger.m2338e(TAG, "vivoCheckPermission: " + e4.getMessage());
        } catch (Throwable th) {
            MPaasLogger.m2338e(TAG, "vivoCheckPermission: " + th.getMessage());
        }
        MPaasLogger.m2337d(TAG, "vivoCheckPermission: " + zBooleanValue);
        return zBooleanValue;
    }
}
