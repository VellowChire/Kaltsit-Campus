package com.taobao.android.sopatch.logger;

import android.util.Log;
import com.taobao.tao.log.TLog;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class Logger {
    private static final String TAG = "SoPatchLogger";
    private static boolean isDebug = true;

    private Logger() {
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public static void setDebug(boolean z) {
        isDebug = z;
    }

    /* JADX INFO: renamed from: i */
    public static void m78501i(String str, Object... objArr) {
        if (isDebug) {
            Log.i(TAG, str + SymbolExpUtil.SYMBOL_COLON + format2String(objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78499d(String str, Object... objArr) {
        if (isDebug) {
            Log.d(TAG, str + SymbolExpUtil.SYMBOL_COLON + format2String(objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78500e(String str, Object... objArr) {
        String str2 = format2String(objArr);
        Log.e(TAG, str + SymbolExpUtil.SYMBOL_COLON + str2);
        try {
            TLog.loge(TAG, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78502w(String str, Object... objArr) {
        if (isDebug) {
            Log.w(TAG, str + SymbolExpUtil.SYMBOL_COLON + format2String(objArr));
        }
    }

    public static void throwException(Throwable th) {
        if (isDebug) {
            throw new RuntimeException(th);
        }
    }

    public static void printThrowable(Throwable th) {
        if (isDebug) {
            th.printStackTrace();
            if (th.getMessage() != null) {
                Log.e(TAG, th.getMessage());
            }
        }
    }

    private static String format2String(Object... objArr) {
        if (objArr != null) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb.append("->");
                    sb.append(obj.toString());
                }
            }
            return sb.toString();
        }
        return "";
    }
}
