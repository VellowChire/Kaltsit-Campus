package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes4.dex */
public final class Log {
    public static int logLevel = 0;
    public static boolean logStackTraces = true;

    @Pure
    /* JADX INFO: renamed from: d */
    public static void m55749d(@Size(max = 23) String str, String str2) {
        if (logLevel == 0) {
            android.util.Log.d(str, str2);
        }
    }

    @Pure
    /* JADX INFO: renamed from: i */
    public static void m55752i(@Size(max = 23) String str, String str2) {
        if (logLevel <= 1) {
            android.util.Log.i(str, str2);
        }
    }

    @Pure
    /* JADX INFO: renamed from: i */
    public static void m55753i(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        m55752i(str, appendThrowableString(str2, th));
    }

    @Pure
    /* JADX INFO: renamed from: w */
    public static void m55754w(@Size(max = 23) String str, String str2) {
        if (logLevel <= 2) {
            android.util.Log.w(str, str2);
        }
    }

    @Pure
    /* JADX INFO: renamed from: w */
    public static void m55755w(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        m55754w(str, appendThrowableString(str2, th));
    }

    @Pure
    /* JADX INFO: renamed from: e */
    public static void m55750e(@Size(max = 23) String str, String str2) {
        if (logLevel <= 3) {
            android.util.Log.e(str, str2);
        }
    }

    @Pure
    /* JADX INFO: renamed from: e */
    public static void m55751e(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        m55750e(str, appendThrowableString(str2, th));
    }

    @Nullable
    @Pure
    public static String getThrowableString(@Nullable Throwable th) {
        if (th == null) {
            return null;
        }
        if (isCausedByUnknownHostException(th)) {
            return "UnknownHostException (no network)";
        }
        if (!logStackTraces) {
            return th.getMessage();
        }
        return android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    @Pure
    public static String appendThrowableString(String str, @Nullable Throwable th) {
        String throwableString = getThrowableString(th);
        if (TextUtils.isEmpty(throwableString)) {
            return str;
        }
        String strValueOf = String.valueOf(str);
        String strReplace = throwableString.replace("\n", "\n  ");
        StringBuilder sb = new StringBuilder(strValueOf.length() + 4 + String.valueOf(strReplace).length());
        sb.append(strValueOf);
        sb.append("\n  ");
        sb.append(strReplace);
        sb.append('\n');
        return sb.toString();
    }

    @Pure
    public static boolean isCausedByUnknownHostException(@Nullable Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }
}
