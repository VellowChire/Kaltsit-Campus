package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.push.C24247df;
import com.xiaomi.push.C24248dg;

/* JADX INFO: loaded from: classes8.dex */
public class Logger {
    public static boolean sDisablePushLog = false;
    public static LoggerInterface sUserLogger;

    public static LoggerInterface getUserLogger() {
        return sUserLogger;
    }

    public static boolean hasWritePermission(Context context) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                for (String str : strArr) {
                    if ("android.permission.WRITE_EXTERNAL_STORAGE".equals(str)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void setLogger(Context context, LoggerInterface loggerInterface) {
        sUserLogger = loggerInterface;
        setPushLog(context);
    }

    public static void setPushLog(Context context) {
        boolean z;
        boolean z2 = false;
        boolean z3 = sUserLogger != null;
        if (sDisablePushLog) {
            z = false;
        } else {
            z = hasWritePermission(context);
            z2 = z3;
        }
        AbstractC24090b.m83708a(new C24247df(z2 ? sUserLogger : null, z ? new C24248dg(context) : null));
    }
}
