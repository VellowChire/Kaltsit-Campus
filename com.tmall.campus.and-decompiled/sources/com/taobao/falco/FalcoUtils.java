package com.taobao.falco;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.login4android.api.Login;
import com.taobao.opentracing.impl.Utils;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoUtils {
    public static Boolean isMainProcess;
    public static ActivityManager sActivityManager;
    public static String sCurrentProcess;

    public static String falcoId() {
        return Utils.traceId();
    }

    public static String userId() {
        try {
            return Login.getUserId();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean isMainProcess(Context context) {
        if (context == null) {
            return true;
        }
        Boolean bool = isMainProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(context.getPackageName().equals(getCurrentProcess(context)));
        isMainProcess = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static String getCurrentProcess(Context context) {
        if (TextUtils.isEmpty(sCurrentProcess)) {
            if (Build.VERSION.SDK_INT >= 28) {
                sCurrentProcess = Application.getProcessName();
            } else {
                sCurrentProcess = ActivityThread.currentProcessName();
            }
            if (TextUtils.isEmpty(sCurrentProcess)) {
                sCurrentProcess = getProcessName(context, Process.myPid());
            }
        }
        return sCurrentProcess;
    }

    public static String getProcessName(Context context, int i) {
        try {
            if (sActivityManager == null) {
                sActivityManager = (ActivityManager) context.getSystemService("activity");
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = sActivityManager.getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() <= 0) {
                return "";
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == i) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }
}
