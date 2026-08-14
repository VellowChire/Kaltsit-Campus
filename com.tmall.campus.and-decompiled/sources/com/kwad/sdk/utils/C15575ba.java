package com.kwad.sdk.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ba */
/* JADX INFO: loaded from: classes5.dex */
public final class C15575ba {
    private static String bpX = "";
    private static volatile Boolean bpY;

    public static String getProcessName(@NonNull Context context) {
        if (!TextUtils.isEmpty(bpX)) {
            return bpX;
        }
        String strM71069VY = m71069VY();
        bpX = strM71069VY;
        if (!TextUtils.isEmpty(strM71069VY)) {
            return bpX;
        }
        String strM71070VZ = m71070VZ();
        bpX = strM71070VZ;
        if (!TextUtils.isEmpty(strM71070VZ)) {
            return bpX;
        }
        String strM71071dM = m71071dM(context);
        bpX = strM71071dM;
        return strM71071dM;
    }

    /* JADX INFO: renamed from: VY */
    private static String m71069VY() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        return "";
    }

    /* JADX INFO: renamed from: VZ */
    private static String m71070VZ() {
        try {
            Object objCallStaticMethod = C15547ab.callStaticMethod(Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()), "currentProcessName", new Object[0]);
            if (!(objCallStaticMethod instanceof String)) {
                return "";
            }
            return (String) objCallStaticMethod;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: dM */
    private static String m71071dM(@NonNull Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return "";
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return "";
    }

    public static boolean isInMainProcess(Context context) {
        if (bpY == null) {
            String processName = getProcessName(context);
            bpY = Boolean.valueOf(!TextUtils.isEmpty(processName) && processName.equals(context.getPackageName()));
        }
        return bpY.booleanValue();
    }
}
