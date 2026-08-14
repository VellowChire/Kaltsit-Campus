package com.ali.user.open.core.trace;

import android.content.Context;
import android.util.Log;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.context.KernelContext;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tlog.adapter.AdapterForTLog;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class SDKLogger {
    private static final String TAG_PREFIX = "AliMemberSDK_";
    private static boolean isTlogValid = false;

    /* JADX INFO: renamed from: i */
    public static void m1854i(String str, String str2) {
        try {
            if (isDebugEnabled()) {
                if (isTlogValid) {
                    TLogAdapter.m1860i(TAG_PREFIX + str, str2 + appendCurrentTime());
                } else {
                    Log.i(TAG_PREFIX + str, str2 + appendCurrentTime());
                }
            }
            addLogList(str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1851d(String str, String str2) {
        try {
            if (isDebugEnabled()) {
                if (isTlogValid) {
                    TLogAdapter.m1856d(TAG_PREFIX + str, str2 + appendCurrentTime());
                } else {
                    Log.d(TAG_PREFIX + str, str2 + appendCurrentTime());
                }
            }
            addLogList(str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1855w(String str, String str2) {
        try {
            if (isDebugEnabled()) {
                if (isTlogValid) {
                    TLogAdapter.m1861w(TAG_PREFIX + str, str2 + appendCurrentTime());
                } else {
                    Log.w(TAG_PREFIX + str, str2 + appendCurrentTime());
                }
            }
            addLogList(str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1853e(String str, String str2, Throwable th) {
        try {
            if (isTlogValid) {
                TLogAdapter.m1858e(TAG_PREFIX + str, str2 + appendCurrentTime(), th);
            } else {
                Log.e(TAG_PREFIX + str, str2 + appendCurrentTime(), th);
            }
            addLogList(str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1852e(String str, String str2) {
        try {
            if (isTlogValid) {
                TLogAdapter.m1857e(TAG_PREFIX + str, str2 + appendCurrentTime());
            } else {
                Log.e(TAG_PREFIX + str, str2 + appendCurrentTime());
            }
            addLogList(str, str2);
        } catch (Throwable unused) {
        }
    }

    public static boolean isDebugEnabled() {
        return ConfigManager.DEBUG || isApkDebugable(KernelContext.getApplicationContext());
    }

    public static boolean isApkDebugable(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private static String appendCurrentTime() {
        return "\ntime =" + getDateStringByMill();
    }

    private static String getDateStringByMill() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS").format(new Date(System.currentTimeMillis()));
    }

    private static void addLogList(String str, String str2) {
        if (ConfigManager.getInstance().mLogList != null) {
            ConfigManager.getInstance().mLogList.add(formatLog(str, str2));
        }
    }

    private static String formatLog(String str, String str2) {
        return getDateStringByMill() + "    " + TAG_PREFIX + str + ":    " + str2;
    }

    static {
        try {
            int i = AdapterForTLog.$r8$clinit;
            Object objInvoke = TLogInitializer.class.getMethod("getInstance", new Class[0]).invoke(TLogInitializer.class, new Object[0]);
            Method method = TLogInitializer.class.getMethod("getInitState", new Class[0]);
            if (method == null || ((Integer) method.invoke(TLogInitializer.class.cast(objInvoke), new Object[0])).intValue() != 2) {
                return;
            }
            isTlogValid = true;
        } catch (Throwable unused) {
            isTlogValid = false;
        }
    }
}
