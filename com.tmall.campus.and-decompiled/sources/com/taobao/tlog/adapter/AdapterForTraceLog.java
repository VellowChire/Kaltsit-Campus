package com.taobao.tlog.adapter;

import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TTraceLog;

/* JADX INFO: loaded from: classes7.dex */
public class AdapterForTraceLog {
    private static boolean isValid = true;

    public static void event(String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, int i, String str8, String str9) {
        if (isValid) {
            TTraceLog.event(str, str2, str3, str4, j, str5, str6, str7, i, str8, str9);
        }
    }

    public static void event(String str, String str2, String str3, long j, String str4, String str5, String str6, String str7) {
        event(str, str2, str3, "", j, str4, str5, str6, 0, "", str7);
    }

    public static void debugEvent(String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, int i, String str8, String str9) {
        if (isValid) {
            TTraceLog.debugEvent(str, str2, str3, str4, j, str5, str6, str7, i, str9);
        }
    }

    public static void debugEvent(String str, String str2, String str3, long j, String str4, String str5, String str6, String str7) {
        debugEvent(str, str2, str3, "", j, str4, str5, str6, 0, "", str7);
    }

    public static void event(LogLevel logLevel, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, int i, String str8, String str9) {
        if (isValid) {
            TTraceLog.event(logLevel, str, str2, str3, str4, j, str5, str6, str7, i, str8, str9);
        }
    }
}
