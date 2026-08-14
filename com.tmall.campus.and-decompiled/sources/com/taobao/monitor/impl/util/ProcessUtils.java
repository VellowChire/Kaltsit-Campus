package com.taobao.monitor.impl.util;

import android.app.ActivityManager;
import com.taobao.login4android.session.SessionManager;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ProcessUtils {
    public static boolean isChannelExist() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            String str = Global.instance().context().getPackageName() + SessionManager.CHANNEL_PROCESS;
            ActivityManager activityManager = (ActivityManager) Global.instance().context().getSystemService("activity");
            if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && str.equals(runningAppProcessInfo.processName)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            DataLoggerUtils.log("ProcessUtils", th);
        }
        return false;
    }
}
