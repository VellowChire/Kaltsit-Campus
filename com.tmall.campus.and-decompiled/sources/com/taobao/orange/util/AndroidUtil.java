package com.taobao.orange.util;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.orange.GlobalOrange;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidUtil {
    public static String currentProcess = "";
    public static String mainProcess = "";

    public static boolean isMainProcess(Context context) {
        if (context == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(mainProcess)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
                mainProcess = str;
                OLog.m78560d("AndroidUtil", "isMainProcess", "mainProcessName", str);
            }
            if (TextUtils.isEmpty(currentProcess)) {
                String processName = getProcessName(context, Process.myPid());
                currentProcess = processName;
                OLog.m78560d("AndroidUtil", "isMainProcess", "currentProcessName", processName);
            }
            if (TextUtils.isEmpty(mainProcess) || TextUtils.isEmpty(currentProcess)) {
                return true;
            }
            return mainProcess.equalsIgnoreCase(currentProcess);
        } catch (Throwable th) {
            OLog.m78561e("AndroidUtil", "isMainProcess", th, new Object[0]);
            return true;
        }
    }

    public static String getProcessName(Context context, int i) {
        String str = "";
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            try {
                if (runningAppProcessInfo.pid == i) {
                    str = runningAppProcessInfo.processName;
                }
                if (mainProcess.equals(runningAppProcessInfo.processName)) {
                    GlobalOrange.isMainProcessAlive = true;
                    OLog.m78562e("AndroidUtil", "getProcessName: " + GlobalOrange.isMainProcessAlive, new Object[0]);
                }
                if ("com.taobao.taobao:channel".equals(runningAppProcessInfo.processName)) {
                    GlobalOrange.isChannelProcessAlive = true;
                }
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static void setThreadPriority() {
        try {
            Process.setThreadPriority(2);
        } catch (Throwable th) {
            OLog.m78561e("AndroidUtil", "setThreadPriority", th, new Object[0]);
        }
    }

    public static boolean isTaobaoChannelProcess(Context context) {
        return isTaobaoChannelProcess(context, false);
    }

    public static boolean isTaobaoChannelProcess(Context context, boolean z) {
        try {
            if (TextUtils.isEmpty(mainProcess) || z) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
                mainProcess = str;
                OLog.m78562e("AndroidUtil", "isMainProcess", "mainProcessName", str);
            }
            if (TextUtils.isEmpty(currentProcess) || z) {
                currentProcess = getProcessName(context, Process.myPid());
                OLog.m78562e("AndroidUtil", "currentProcess:" + currentProcess, new Object[0]);
            }
        } catch (Throwable th) {
            OLog.m78562e("AndroidUtil", "isTaobaoChannelProcess", th.toString());
        }
        return "com.taobao.taobao:channel".equals(currentProcess);
    }

    public static boolean isTaobaoPackage(Context context) {
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        return "com.taobao.taobao".equals(packageName) || "com.tmall.wireless".equals(packageName);
    }

    public static boolean isNetworkConnected(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isAvailable();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
