package com.p1274qq.p1275e.comm.managers.plugin;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.i */
/* JADX INFO: loaded from: classes6.dex */
final class C17408i {

    /* JADX INFO: renamed from: a */
    public static volatile String f64846a;

    /* JADX INFO: renamed from: a */
    public static synchronized String m76280a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            String str2 = f64846a;
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            boolean zEndsWith = str2.endsWith("_");
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(zEndsWith ? "" : "_");
            sb.append(C17403d.m76253a(str2));
            return sb.toString();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m76279a(Context context) {
        if (!TextUtils.isEmpty(f64846a)) {
            return f64846a;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            f64846a = Application.getProcessName();
            return f64846a;
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (it.hasNext()) {
                try {
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == iMyPid) {
                        f64846a = next.processName;
                        return f64846a;
                    }
                    continue;
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }
}
