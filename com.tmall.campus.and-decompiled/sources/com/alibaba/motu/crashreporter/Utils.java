package com.alibaba.motu.crashreporter;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Process;
import com.alibaba.motu.tbrest.utils.StringUtils;
import java.lang.reflect.Method;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class Utils {
    public static Long getContextFirstInstallTime(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return Long.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime);
        } catch (Exception unused) {
            LogUtil.m1939d("get context first install time failure");
            return null;
        }
    }

    public static Long getContextLastUpdateTime(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return Long.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime);
        } catch (Exception unused) {
            LogUtil.m1939d("get context last update time failure");
            return null;
        }
    }

    public static String getContextAppVersion(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            LogUtil.m1939d("get context app version failure");
            return null;
        }
    }

    public static Boolean isServiceProcess(String str) {
        if (str != null) {
            return Boolean.valueOf(str.contains(SymbolExpUtil.SYMBOL_COLON));
        }
        return Boolean.FALSE;
    }

    public static Boolean isUIProcess(Context context, String str) {
        if (context != null && str != null) {
            return Boolean.valueOf(context.getPackageName().equals(str));
        }
        return Boolean.FALSE;
    }

    public static Boolean isMainThread(Thread thread) {
        if (thread != null) {
            return Boolean.valueOf(Looper.getMainLooper().getThread() == thread);
        }
        return Boolean.FALSE;
    }

    public static void stopService(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            int iMyUid = Process.myUid();
            String packageName = context.getPackageName();
            for (ActivityManager.RunningServiceInfo runningServiceInfo : activityManager.getRunningServices(Integer.MAX_VALUE)) {
                if (runningServiceInfo.uid == iMyUid && packageName.equals(runningServiceInfo.service.getPackageName()) && runningServiceInfo.started) {
                    ComponentName componentName = runningServiceInfo.service;
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    context.stopService(intent);
                }
            }
        } catch (Exception e) {
            LogUtil.m1941e("stopService", e);
        }
    }

    public static class SystemPropertiesUtils {
        public static boolean initSuccess = false;
        public static Class<?> mSystemPropertiesClazz;
        public static Method mSystemPropertiesClazz_getMethod;
        public static Method mSystemPropertiesClazz_setMethod;

        static {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                mSystemPropertiesClazz = cls;
                mSystemPropertiesClazz_getMethod = cls.getMethod("get", String.class);
                mSystemPropertiesClazz_setMethod = mSystemPropertiesClazz.getMethod("set", String.class, String.class);
                initSuccess = true;
            } catch (Exception unused) {
                LogUtil.m1940e("init system properties utils");
            }
        }

        public static String get(String str) {
            if (!initSuccess || StringUtils.isBlank(str)) {
                return null;
            }
            try {
                return (String) mSystemPropertiesClazz_getMethod.invoke(mSystemPropertiesClazz, str);
            } catch (Exception e) {
                LogUtil.m1941e("invoke system properties get", e);
                return null;
            }
        }
    }
}
