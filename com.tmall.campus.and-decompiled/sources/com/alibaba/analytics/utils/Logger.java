package com.alibaba.analytics.utils;

import android.text.TextUtils;
import android.util.Log;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class Logger {
    public static String TAG = "Analytics";
    public static boolean isDebug = false;
    public static boolean isSampleDebug = true;
    public static ILogger mLogger;

    public static void setLogger(ILogger iLogger) {
        mLogger = iLogger;
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public static void setDebug(boolean z) {
        isDebug = z;
    }

    public static boolean isExtendLogValid(int i) {
        ILogger iLogger = mLogger;
        return iLogger != null && iLogger.isValid() && i < mLogger.getLogLevel();
    }

    public static boolean isDefaultLogValid() {
        return isDebug;
    }

    /* JADX INFO: renamed from: sd */
    public static void m1870sd() {
        if (isSampleDebug) {
            m1863d();
        }
    }

    /* JADX INFO: renamed from: sd */
    public static void m1871sd(String str, Object... objArr) {
        if (isSampleDebug) {
            m1865d(str, objArr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1863d() {
        if (isExtendLogValid(4)) {
            mLogger.logd(buildLogTag(), buildLogMsg((String) null, new Object[0]));
        } else if (isDefaultLogValid()) {
            Log.d(buildLogTag(), buildLogMsg((String) null, new Object[0]));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1864d(String str, Map<String, String> map) {
        if (isExtendLogValid(4)) {
            mLogger.logd(buildLogTag(), buildLogMsg(str, map));
        } else if (isDefaultLogValid()) {
            Log.d(buildLogTag(), buildLogMsg(str, map));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1865d(String str, Object... objArr) {
        if (isExtendLogValid(4)) {
            mLogger.logd(buildLogTag(), buildLogMsg(str, objArr));
        } else if (isDefaultLogValid()) {
            Log.d(buildLogTag(), buildLogMsg(str, objArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1873w(String str, Object... objArr) {
        if (isExtendLogValid(2)) {
            mLogger.logw(buildLogTag(), buildLogMsg(str, objArr));
        } else if (isDefaultLogValid()) {
            Log.w(buildLogTag(), buildLogMsg(str, objArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1872w(String str, Throwable th, Object... objArr) {
        if (isExtendLogValid(2)) {
            mLogger.logw(buildLogTag(), buildLogMsg(str, objArr), th);
        } else if (isDefaultLogValid()) {
            Log.w(buildLogTag(), buildLogMsg(str, objArr), th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m1869i(String str, Object... objArr) {
        if (isExtendLogValid(3)) {
            mLogger.logi(buildLogTag(), buildLogMsg(str, objArr));
        } else if (isDefaultLogValid()) {
            Log.i(buildLogTag(), buildLogMsg(str, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1866e() {
        if (isExtendLogValid(1)) {
            mLogger.loge(buildLogTag(), buildLogMsg((String) null, new Object[0]));
        } else if (isDefaultLogValid()) {
            Log.e(buildLogTag(), buildLogMsg((String) null, new Object[0]));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1868e(String str, Object... objArr) {
        if (isExtendLogValid(1)) {
            mLogger.loge(buildLogTag(), buildLogMsg(str, objArr));
        } else if (isDefaultLogValid()) {
            Log.e(buildLogTag(), buildLogMsg(str, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1867e(String str, Throwable th, Object... objArr) {
        if (isExtendLogValid(1)) {
            mLogger.loge(buildLogTag(), buildLogMsg(str, objArr), th);
        } else if (isDefaultLogValid()) {
            Log.e(buildLogTag(), buildLogMsg(str, objArr), th);
        }
    }

    public static String formatKv(Object obj, Object obj2) {
        Object[] objArr = new Object[2];
        if (obj == null) {
            obj = "";
        }
        objArr[0] = obj;
        if (obj2 == null) {
            obj2 = "";
        }
        objArr[1] = obj2;
        return String.format("%s:%s", objArr);
    }

    public static String buildLogTag() {
        String methodName;
        if (!isDebug) {
            return TAG;
        }
        StackTraceElement stackTrace = getStackTrace();
        String strSubstring = "";
        if (stackTrace == null) {
            methodName = "";
        } else {
            String className = stackTrace.getClassName();
            if (!TextUtils.isEmpty(className)) {
                strSubstring = className.substring(className.lastIndexOf(46) + 1);
            }
            methodName = stackTrace.getMethodName();
        }
        return "Analytics." + strSubstring + "." + methodName;
    }

    public static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        if (str == null) {
            str = "-";
        }
        int i = 0;
        objArr2[0] = str;
        sb.append(String.format("[%s] ", objArr2));
        if (objArr != null) {
            int length = objArr.length;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(formatKv(objArr[i], objArr[i2]));
                if (i2 < length - 1) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                i += 2;
            }
            if (i == objArr.length - 1) {
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }

    public static String buildLogMsg(String str, Map<String, String> map) {
        if (str == null && map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        if (str == null) {
            str = "-";
        }
        int i = 0;
        objArr[0] = str;
        sb.append(String.format("[%s] ", objArr));
        if (map != null) {
            int size = map.size();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey() + " : " + entry.getValue());
                i++;
                if (i < size) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
        }
        return sb.toString();
    }

    public static StackTraceElement getStackTrace() {
        if (!isDebug) {
            return null;
        }
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(Logger.class.getName())) {
                    return stackTraceElement;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
