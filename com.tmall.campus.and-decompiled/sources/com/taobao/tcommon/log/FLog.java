package com.taobao.tcommon.log;

import com.varbto.utils.api.UtilConst;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class FLog {
    public static FormatLog sFormatLog;

    public static void ensureFormatLog() {
        if (sFormatLog == null) {
            sFormatLog = new DefaultFormatLog();
        }
    }

    public static String unitSize(long j) {
        String str;
        if (j <= 0) {
            return String.valueOf(j);
        }
        float f = j;
        if (f <= 900.0f) {
            str = UtilConst.CRASH_CAT_B;
        } else {
            f /= 1024.0f;
            str = "KB";
        }
        if (f > 900.0f) {
            f /= 1024.0f;
            str = "MB";
        }
        if (f > 900.0f) {
            f /= 1024.0f;
            str = "GB";
        }
        if (f > 900.0f) {
            f /= 1024.0f;
            str = "TB";
        }
        if (f > 900.0f) {
            f /= 1024.0f;
            str = "PB";
        }
        String str2 = (f >= 1.0f && f >= 10.0f && f >= 100.0f) ? String.format(Locale.getDefault(), "%.0f", Float.valueOf(f)) : String.format(Locale.getDefault(), "%.2f", Float.valueOf(f));
        return str2 + str;
    }

    public static String formatFileSize(String str, Object... objArr) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            int iIndexOf = str.indexOf(37, i);
            if (iIndexOf < 0 || iIndexOf >= length - 1) {
                break;
            }
            i = iIndexOf + 1;
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                if (cCharAt == 'K' && i2 < objArr.length) {
                    objArr[i2] = unitSize(((Integer) objArr[i2]).intValue());
                    bytes[i] = 115;
                }
                i2++;
            }
        }
        return new String(bytes);
    }

    public static boolean isLoggable(int i) {
        ensureFormatLog();
        return sFormatLog.isLoggable(i);
    }

    /* JADX INFO: renamed from: d */
    public static void m78597d(String str, String str2, Object... objArr) {
        ensureFormatLog();
        if (sFormatLog.isLoggable(3)) {
            sFormatLog.mo78592d(str, formatFileSize(str2, objArr), objArr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78600i(String str, String str2, Object... objArr) {
        ensureFormatLog();
        if (sFormatLog.isLoggable(4)) {
            sFormatLog.mo78595i(str, str2, objArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78601w(String str, String str2, Object... objArr) {
        ensureFormatLog();
        if (sFormatLog.isLoggable(5)) {
            sFormatLog.mo78596w(str, str2, objArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78599e(String str, String str2, Object... objArr) {
        ensureFormatLog();
        if (sFormatLog.isLoggable(6)) {
            sFormatLog.mo78594e(str, str2, objArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78598e(int i, String str, String str2) {
        ensureFormatLog();
        if (sFormatLog.isLoggable(6)) {
            sFormatLog.mo78593e(6, str, str2);
        }
    }
}
