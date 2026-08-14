package com.taobao.downloader.util;

import android.content.Context;
import android.util.Log;
import com.taobao.downloader.Configuration;
import java.util.StringTokenizer;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class LogUtil {
    public static String PREFIX = "downloader.";

    public static void debug(String str, String str2, Object... objArr) {
        if (Configuration.logDebugEnabled) {
            Log.d(PREFIX + str + SymbolExpUtil.SYMBOL_COLON + Thread.currentThread().getId(), appendLogMessage(str2, objArr));
        }
    }

    public static String appendLogMessage(String str, Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return str;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, "{}");
        StringBuilder sb = new StringBuilder();
        boolean z = str.indexOf("{}") == 0;
        for (Object obj : objArr) {
            String string = getString(obj);
            if (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                if (z) {
                    sb.append(string);
                    sb.append(strNextToken);
                } else {
                    sb.append(strNextToken);
                    sb.append(string);
                }
            } else {
                sb.append("|");
                sb.append(string);
            }
        }
        return sb.toString();
    }

    public static String getString(Object obj) {
        if (obj instanceof byte[]) {
            return new String((byte[]) obj);
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        try {
            return obj.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void warn(String str, String str2, Object... objArr) {
        Context context = Configuration.sContext;
        Log.w(PREFIX + str, appendLogMessage(str2, objArr));
    }

    public static void error(String str, String str2, Object... objArr) {
        Context context = Configuration.sContext;
        Log.e(PREFIX + str, appendLogMessage(str2, objArr));
    }

    public static void error(String str, String str2, Throwable th) {
        Context context = Configuration.sContext;
        Log.e(PREFIX + str, str2, th);
    }
}
