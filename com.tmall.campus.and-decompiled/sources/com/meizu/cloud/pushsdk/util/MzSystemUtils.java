package com.meizu.cloud.pushsdk.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.p1180a.C16558a;
import com.meizu.cloud.pushsdk.p1182b.C16564a;
import com.meizu.cloud.pushsdk.p1182b.C16580i;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class MzSystemUtils {
    private static final String PUSH_SERVICE_PROCESS_NAME = "mzservice_v1";
    private static final String TAG = "MzSystemUtils";
    private static int flymeVersion = -1;
    private static String sBssId = null;
    private static boolean sExistAllergySystemUtils = true;
    private static String sMacAddress;
    private static String sSimOperator;
    private static List<String> sWifiList;

    public static boolean compareVersion(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        int length = 0;
        for (int i = 0; i < iMin; i++) {
            length = strArrSplit[i].length() - strArrSplit2[i].length();
            if (length != 0 || (length = strArrSplit[i].compareTo(strArrSplit2[i])) != 0) {
                break;
            }
        }
        if (length == 0) {
            length = strArrSplit.length - strArrSplit2.length;
        }
        return length >= 0;
    }

    public static boolean compatApi(int i) {
        return Build.VERSION.SDK_INT >= i;
    }

    public static String findReceiver(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Intent intent = new Intent(str);
                intent.setPackage(str2);
                List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                    return listQueryBroadcastReceivers.get(0).activityInfo.name;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static int getAppVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getAppVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getAppVersionName(Context context, String str) {
        try {
            String str2 = context.getPackageManager().getPackageInfo(str, 0).versionName;
            if (str2 != null) {
                if (str2.length() > 0) {
                    return str2;
                }
            }
            return "";
        } catch (Exception e) {
            DebugLogger.m72305e(TAG, "Exception message " + e.getMessage());
            return "";
        }
    }

    public static String getBssId(Context context) {
        String str = sBssId;
        if (str != null) {
            return str;
        }
        if (!sExistAllergySystemUtils) {
            return null;
        }
        try {
            sBssId = (String) AllergySystemUtils.class.getDeclaredMethod("getBssId", Context.class).invoke(null, context);
        } catch (Exception e) {
            sExistAllergySystemUtils = false;
            DebugLogger.m72305e(TAG, "getBssId error " + e.getMessage());
        }
        return sBssId;
    }

    public static String getCurrentLanguage() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e) {
            DebugLogger.m72305e(TAG, "getCurrentLanguage error " + e.getMessage());
            return null;
        }
    }

    public static String getDocumentsPath(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
        if (externalFilesDir != null) {
            return externalFilesDir.getPath();
        }
        return "/storage/emulated/0/Android/data/" + context.getPackageName() + "/files/Documents";
    }

    public static int getFlymeVersion() {
        int i = flymeVersion;
        if (i > 0) {
            return i;
        }
        try {
            int iIntValue = Integer.valueOf(C16580i.m72445a("ro.flyme.version.id").replace("Flyme", "").replace(TextNode.PADDING_TEXT, "").substring(0, 1)).intValue();
            flymeVersion = iIntValue;
            return iIntValue;
        } catch (Exception e) {
            DebugLogger.m72305e(TAG, "getFlymeVersion error " + e.getMessage());
            return -1;
        }
    }

    public static String getMacAddress(Context context) {
        if (!TextUtils.isEmpty(sMacAddress)) {
            return sMacAddress;
        }
        if (!sExistAllergySystemUtils) {
            return null;
        }
        try {
            sMacAddress = (String) AllergySystemUtils.class.getDeclaredMethod("getMacAddress", Context.class).invoke(null, context);
        } catch (Exception e) {
            sExistAllergySystemUtils = false;
            DebugLogger.m72305e(TAG, "getMacAddress error " + e.getMessage());
        }
        return sMacAddress;
    }

    public static String getMzPushServicePackageName(Context context) {
        String packageName = context.getPackageName();
        try {
            String str = isWatch() ? PushConstants.WEARABLE_PUSH_PACKAGE_NAME : PushConstants.PUSH_PACKAGE_NAME;
            String servicesByPackageName = getServicesByPackageName(context, str);
            if (!TextUtils.isEmpty(servicesByPackageName)) {
                if (servicesByPackageName.contains(PUSH_SERVICE_PROCESS_NAME)) {
                    return str;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        DebugLogger.m72307i(TAG, "start service package name " + packageName);
        return packageName;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getNetWorkType(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null) {
                return "";
            }
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                int subtype = activeNetworkInfo.getSubtype();
                if (subtype != 18) {
                    if (subtype == 20) {
                        return "MOBILE_5G";
                    }
                    switch (subtype) {
                    }
                }
            } else {
                if (type == 1) {
                    return "WIFI";
                }
                if (type == 7) {
                    return "BLUETOOTH";
                }
                if (type == 9) {
                    return "ETHERNET";
                }
            }
            return "OTHER";
        } catch (Exception e) {
            DebugLogger.m72305e(TAG, "Security exception checking connection: " + e.getMessage());
            return "";
        }
    }

    public static String getOperator(Context context) {
        String str = sSimOperator;
        if (str != null) {
            return str;
        }
        if (!sExistAllergySystemUtils) {
            return null;
        }
        try {
            sSimOperator = (String) AllergySystemUtils.class.getDeclaredMethod("getOperator", Context.class).invoke(null, context);
        } catch (Exception e) {
            sExistAllergySystemUtils = false;
            DebugLogger.m72305e(TAG, "getOperator error " + e.getMessage());
        }
        return sSimOperator;
    }

    public static String getProcessName(Context context) {
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
            if (activityManager == null) {
                return null;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                DebugLogger.m72307i(TAG, "processName " + runningAppProcessInfo.processName);
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        } catch (Exception e) {
            DebugLogger.m72305e(TAG, "getProcessName error " + e.getMessage());
            return null;
        }
    }

    private static String getServicesByPackageName(Context context, String str) {
        ServiceInfo[] serviceInfoArr;
        try {
            serviceInfoArr = context.getPackageManager().getPackageInfo(str, 4).services;
        } catch (Exception unused) {
            serviceInfoArr = null;
        }
        if (serviceInfoArr == null) {
            return null;
        }
        for (ServiceInfo serviceInfo : serviceInfoArr) {
            if (PushConstants.MZ_PUSH_SERVICE_NAME.equals(serviceInfo.name)) {
                return serviceInfo.processName;
            }
        }
        return null;
    }

    public static List<String> getWifiList(Context context) {
        List<String> list = sWifiList;
        if (list != null) {
            return list;
        }
        if (!sExistAllergySystemUtils) {
            return null;
        }
        try {
            sWifiList = (List) AllergySystemUtils.class.getDeclaredMethod("getWifiList", Context.class).invoke(null, context);
        } catch (Exception e) {
            sExistAllergySystemUtils = false;
            DebugLogger.m72305e(TAG, "getWifiList error " + e.getMessage());
        }
        return sWifiList;
    }

    public static boolean isApplicationDebug(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isBrandMeizu(Context context) {
        boolean z;
        if (TextUtils.isEmpty(C16580i.m72445a("ro.meizu.product.model"))) {
            String str = Build.BRAND;
            z = AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU.equalsIgnoreCase(str) || "22c4185e".equalsIgnoreCase(str);
        }
        if (!z) {
            C16558a.m72330b(context.getApplicationContext());
        }
        return z;
    }

    public static boolean isExistReceiver(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return false;
        }
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        return (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0 || TextUtils.isEmpty(listQueryBroadcastReceivers.get(0).activityInfo.name)) ? false : true;
    }

    public static boolean isHuaWei() {
        DebugLogger.m72305e(TAG, "huawei eui " + C16580i.m72445a(C3657a.f4932a));
        return !TextUtils.isEmpty(r0);
    }

    public static boolean isIndiaLocal() {
        return "india".equals(C16580i.m72445a("ro.meizu.locale.region"));
    }

    public static boolean isInteractive(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return true;
        }
        try {
            return powerManager.isInteractive();
        } catch (Exception e) {
            DebugLogger.m72305e(TAG, "isScreenOn error " + e.getMessage());
            return true;
        }
    }

    public static boolean isInternational() {
        if (C16564a.m72382a().f61565a) {
            return C16564a.m72382a().f61566b.booleanValue();
        }
        return false;
    }

    public static boolean isMeizu(Context context) {
        return isBrandMeizu(context);
    }

    public static boolean isMeizuAndFlyme() {
        if (C16564a.m72383b().f61565a) {
            return !r0.f61566b.booleanValue();
        }
        return false;
    }

    public static boolean isOverseas() {
        return isInternational() || isIndiaLocal();
    }

    public static boolean isPackageInstalled(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isRunningProcess(Context context, String str) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            boolean zContains = false;
            if (activityManager == null) {
                return false;
            }
            Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
            while (it.hasNext() && !(zContains = it.next().processName.contains(str))) {
            }
            DebugLogger.m72307i(TAG, str + " is running " + zContains);
            return zContains;
        } catch (Exception unused) {
            DebugLogger.m72305e(TAG, "can not get running process info so set running true");
            return true;
        }
    }

    public static boolean isWatch() {
        String strM72445a = C16580i.m72445a("ro.build.characteristics");
        if (TextUtils.isEmpty(strM72445a)) {
            return false;
        }
        return strM72445a.contains("watch");
    }

    public static boolean isXiaoMi() {
        return "Xiaomi".equals(Build.MODEL) || "Xiaomi".equals(Build.MANUFACTURER);
    }

    public static void sendMessageFromBroadcast(Context context, Intent intent, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            intent.setAction(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.setPackage(str2);
        }
        String strFindReceiver = findReceiver(context, str, str2);
        if (!TextUtils.isEmpty(strFindReceiver)) {
            intent.setClassName(str2, strFindReceiver);
        }
        context.sendBroadcast(intent);
    }
}
