package com.alibaba.analytics.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppInfoUtil {
    public static Boolean bIsMainProcess;
    public static String mCurProcessName;
    public static Map<String, String> preInfoMap;

    public static String getChannel() {
        return Variables.getInstance().getChannel();
    }

    public static String getAppkey() {
        return Variables.getInstance().getAppkey();
    }

    @Deprecated
    public static boolean isAppOnForeground(Context context) {
        PowerManager powerManager;
        String packageName;
        if (context == null) {
            return false;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            powerManager = (PowerManager) context.getSystemService("power");
            packageName = context.getPackageName();
        } catch (Throwable unused) {
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            Logger.m1865d("AppInfoUtil", "appProcess.processName", runningAppProcessInfo.processName, "appProcess.importance", Integer.valueOf(runningAppProcessInfo.importance));
            if (runningAppProcessInfo.processName.equals(packageName)) {
                int i = runningAppProcessInfo.importance;
                if (i != 400 && i != 125) {
                    if (powerManager.isScreenOn()) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean isMainProcessDead(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            String packageName = context.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                Logger.m1865d("AppInfoUtil", "appProcess.processName", runningAppProcessInfo.processName);
                if (runningAppProcessInfo.processName.equals(packageName)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String getString(Context context, String str) {
        int identifier;
        if (context == null) {
            return null;
        }
        try {
            Resources resources = context.getResources();
            if (resources != null && (identifier = resources.getIdentifier(str, "string", context.getPackageName())) != 0) {
                return context.getString(identifier);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Map<String, String> getInfoForPreApk(Context context) {
        Map<String, String> map = preInfoMap;
        if (map != null) {
            Logger.m1871sd("AppInfoUtil", "getInfoForPreApk preInfoMap", map);
            return preInfoMap;
        }
        if (context == null) {
            Logger.m1868e("AppInfoUtil", "getInfoForPreApk context is null");
            return null;
        }
        preInfoMap = new HashMap();
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("manufacture_config", 0);
            boolean z = sharedPreferences.getBoolean("preLoad", false);
            String string = sharedPreferences.getString("preLoad_VersionName", "");
            String string2 = sharedPreferences.getString("preLoad_Channel1", "");
            String string3 = sharedPreferences.getString("preLoad_Channel2", "");
            if (z) {
                preInfoMap.put("preLoad", "true");
                preInfoMap.put("preLoad_VersionName", string);
                preInfoMap.put("preLoad_Channel1", string2);
                preInfoMap.put("preLoad_Channel2", string3);
            }
        } catch (Exception e) {
            Logger.m1867e("AppInfoUtil", e, new Object[0]);
        }
        Logger.m1865d("AppInfoUtil", "getInfoForPreApk preInfoMap", preInfoMap);
        return preInfoMap;
    }

    public static String getChannle2ForPreLoadApk(Context context) {
        Map<String, String> infoForPreApk = getInfoForPreApk(context);
        if (infoForPreApk != null) {
            return infoForPreApk.get("preLoad_Channel2");
        }
        return null;
    }

    public static boolean isMainProcess(Context context) {
        Boolean bool = bIsMainProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return true;
        }
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
            String curProcessName = getCurProcessName(context);
            Boolean boolValueOf = Boolean.valueOf((TextUtils.isEmpty(str) || TextUtils.isEmpty(curProcessName)) ? true : curProcessName.equalsIgnoreCase(str));
            bIsMainProcess = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean isMainProcess(Context context, boolean z) {
        if (context == null) {
            return z;
        }
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
            String curProcessName = getCurProcessName(context);
            return (TextUtils.isEmpty(str) || TextUtils.isEmpty(curProcessName)) ? z : curProcessName.equalsIgnoreCase(str);
        } catch (Throwable unused) {
            return z;
        }
    }

    public static String getCurProcessName(Context context) {
        String str = mCurProcessName;
        if (str != null) {
            return str;
        }
        if (context == null) {
            return "";
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                String str2 = runningAppProcessInfo.processName;
                mCurProcessName = str2;
                return str2;
            }
        }
        return "";
    }
}
