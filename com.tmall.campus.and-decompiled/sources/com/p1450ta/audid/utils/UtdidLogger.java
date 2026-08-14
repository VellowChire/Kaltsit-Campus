package com.p1450ta.audid.utils;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class UtdidLogger {
    public static boolean isDebug = false;
    public static boolean isSDebug = false;

    public static void setDebug(boolean z) {
        Log.i("Utdid.", "setDebug:" + z);
        isDebug = z;
    }

    public static boolean isDebug() {
        return isDebug;
    }

    /* JADX INFO: renamed from: d */
    public static void m78448d() {
        if (isDebug) {
            Log.d(buildLogTag(), buildLogMsg(null, new Object[0]));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78449d(String str, Object... objArr) {
        if (isDebug) {
            Log.d(buildLogTag(), buildLogMsg(str, objArr));
        }
    }

    /* JADX INFO: renamed from: sd */
    public static void m78451sd(String str, Object... objArr) {
        if (isSDebug) {
            Log.d(buildLogTag(), buildLogMsg(str, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78450e(String str, Throwable th, Object... objArr) {
        if (isDebug) {
            Log.e(buildLogTag(), buildLogMsg(str, objArr), th);
        }
    }

    /* JADX INFO: renamed from: se */
    public static void m78453se(String str, Object... objArr) {
        if (isSDebug) {
            Log.e(buildLogTag(), buildLogMsg(str, objArr));
        }
    }

    /* JADX INFO: renamed from: se */
    public static void m78452se(String str, Throwable th, Object... objArr) {
        if (isSDebug) {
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
        String strSubstring;
        StackTraceElement stackTrace = getStackTrace();
        if (stackTrace == null) {
            methodName = "";
            strSubstring = methodName;
        } else {
            String className = stackTrace.getClassName();
            if (TextUtils.isEmpty(className)) {
                strSubstring = "";
            } else {
                strSubstring = className.substring(className.lastIndexOf(46) + 1);
            }
            methodName = stackTrace.getMethodName();
        }
        return "Utdid." + strSubstring + "." + methodName + "." + String.valueOf(Process.myPid()) + "." + (Thread.currentThread().getId() + "") + "." + (Thread.currentThread().getName() + "");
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

    public static StackTraceElement getStackTrace() {
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(UtdidLogger.class.getName())) {
                    return stackTraceElement;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
