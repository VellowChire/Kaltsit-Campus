package com.taobao.monitor.logger;

/* JADX INFO: loaded from: classes6.dex */
public class DataLoggerUtils {
    public static IDataLogger dataLogger;

    public static void logEvent(String str, Object... objArr) {
        IDataLogger iDataLogger = dataLogger;
        if (iDataLogger != null) {
            iDataLogger.log(str, "event", objArr);
        }
    }

    public static void log(String str, Object... objArr) {
        IDataLogger iDataLogger = dataLogger;
        if (iDataLogger != null) {
            iDataLogger.log(str, null, objArr);
        }
    }

    public static void setDataLogger(IDataLogger iDataLogger) {
        dataLogger = iDataLogger;
    }
}
