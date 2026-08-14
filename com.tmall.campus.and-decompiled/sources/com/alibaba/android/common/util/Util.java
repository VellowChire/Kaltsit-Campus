package com.alibaba.android.common.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Util {
    public static String processName;

    public static String getProcessName(Context context) {
        if (TextUtils.isEmpty(processName)) {
            synchronized (Util.class) {
                try {
                    if (TextUtils.isEmpty(processName)) {
                        int iMyPid = Process.myPid();
                        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
                        if (runningAppProcesses != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ActivityManager.RunningAppProcessInfo next = it.next();
                                if (next.pid == iMyPid) {
                                    processName = next.processName;
                                    break;
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return processName;
    }
}
