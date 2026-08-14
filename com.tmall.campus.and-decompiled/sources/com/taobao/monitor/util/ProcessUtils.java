package com.taobao.monitor.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.monitor.ProcedureGlobal;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class ProcessUtils {
    public static String sProcessName;

    public static String getCurrProcessName() throws Throwable {
        Context context = ProcedureGlobal.instance().context();
        if (TextUtils.isEmpty(sProcessName)) {
            String currentProcessNameViaLinuxFile = getCurrentProcessNameViaLinuxFile();
            if (TextUtils.isEmpty(currentProcessNameViaLinuxFile) && context != null) {
                currentProcessNameViaLinuxFile = getCurrentProcessNameViaActivityManager(context);
            }
            sProcessName = currentProcessNameViaLinuxFile;
        }
        return sProcessName;
    }

    public static String getCurrentProcessNameViaLinuxFile() throws Throwable {
        FileInputStream fileInputStream;
        int i;
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("/proc/" + Process.myPid() + "/cmdline");
        } catch (Exception unused) {
            fileInputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            i = fileInputStream.read(bArr);
            try {
                fileInputStream.close();
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (Exception unused4) {
                }
            }
            i = 0;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused5) {
                }
            }
            throw th;
        }
        if (i > 0) {
            return new String(bArr, 0, i).trim();
        }
        return null;
    }

    public static String getCurrentProcessNameViaActivityManager(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        String str = sProcessName;
        if (str != null) {
            return str;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next != null && next.pid == iMyPid) {
                sProcessName = next.processName;
                break;
            }
        }
        return sProcessName;
    }
}
