package com.taobao.tao.image;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.tlog.adapter.AdapterForTLog;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class Logger {
    public static Formatter sFormatter;
    public static Integer sMinLogLevel;
    public static StringBuilder sSB;
    public static final char[] sLogTypes = {'V', 'D', 'I', 'W', 'E', 'L'};
    public static boolean sTLogValid = AdapterForTLog.isValid();
    public static final Object FORMAT_LOCK = new Object();

    public static int getLogTypeIndex(char c) {
        int i = 0;
        while (true) {
            char[] cArr = sLogTypes;
            if (i >= cArr.length) {
                return -1;
            }
            if (cArr[i] == c) {
                return i;
            }
            i++;
        }
    }

    public static boolean isLoggable(char c) {
        if (sMinLogLevel == null) {
            if (sTLogValid) {
                String logLevel = AdapterForTLog.getLogLevel();
                sMinLogLevel = Integer.valueOf(getLogTypeIndex(TextUtils.isEmpty(logLevel) ? 'L' : logLevel.charAt(0)));
            } else {
                sMinLogLevel = Integer.valueOf(getLogTypeIndex('V'));
            }
        }
        return getLogTypeIndex(c) >= sMinLogLevel.intValue();
    }

    /* JADX INFO: renamed from: d */
    public static void m78589d(String str, String str2, Object... objArr) {
        if (isLoggable('D')) {
            if (sTLogValid) {
                AdapterForTLog.logd(str, fastFormat(str2, objArr));
            } else {
                Log.d(str, fastFormat(str2, objArr));
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78591w(String str, String str2, Object... objArr) {
        if (isLoggable('W')) {
            if (sTLogValid) {
                AdapterForTLog.logw(str, fastFormat(str2, objArr));
            } else {
                Log.w(str, fastFormat(str2, objArr));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78590e(String str, String str2, Object... objArr) {
        if (isLoggable('E')) {
            if (sTLogValid) {
                AdapterForTLog.loge(str, fastFormat(str2, objArr));
            } else {
                Log.e(str, fastFormat(str2, objArr));
            }
        }
    }

    public static String fastFormat(String str, Object... objArr) {
        String strSubstring;
        synchronized (FORMAT_LOCK) {
            try {
                StringBuilder sb = sSB;
                if (sb == null) {
                    sSB = new StringBuilder(250);
                } else {
                    sb.setLength(0);
                }
                if (sFormatter == null) {
                    sFormatter = new Formatter(sSB, Locale.getDefault());
                }
                sFormatter.format(str, objArr);
                strSubstring = sSB.substring(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strSubstring;
    }
}
