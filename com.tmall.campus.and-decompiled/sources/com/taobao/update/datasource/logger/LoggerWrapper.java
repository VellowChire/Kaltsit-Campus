package com.taobao.update.datasource.logger;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class LoggerWrapper implements Log {
    public static boolean logEnable = true;
    public Log log;
    public String tagName;
    public static Map<String, Log> logMap = new HashMap();
    public static int logLevel = 6;

    public LoggerWrapper(String str, Log log) {
        this.log = log;
        this.tagName = str;
    }

    public static Log getLog(Class cls, Log log) {
        return getLog(cls.getSimpleName(), log);
    }

    public static Log getLog(String str, Log log) {
        Log loggerWrapper;
        synchronized (LoggerWrapper.class) {
            try {
                loggerWrapper = logMap.get(str);
                if (loggerWrapper == null) {
                    loggerWrapper = new LoggerWrapper(str, log);
                    logMap.put(str, loggerWrapper);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return loggerWrapper;
    }

    @Override // com.taobao.update.datasource.logger.Log
    /* JADX INFO: renamed from: d */
    public int mo78622d(String str) {
        if (logLevel < 3 || !logEnable) {
            return 0;
        }
        Log log = this.log;
        if (log == null) {
            return android.util.Log.d("update_".concat(this.tagName), str);
        }
        return log.mo78622d(str);
    }

    @Override // com.taobao.update.datasource.logger.Log
    /* JADX INFO: renamed from: w */
    public int mo78624w(String str) {
        if (logLevel < 5 || !logEnable) {
            return 0;
        }
        Log log = this.log;
        if (log == null) {
            return android.util.Log.i("update_".concat(this.tagName), str);
        }
        return log.mo78624w(str);
    }

    @Override // com.taobao.update.datasource.logger.Log
    /* JADX INFO: renamed from: e */
    public int mo78623e(String str) {
        if (logLevel < 6 || !logEnable) {
            return 0;
        }
        Log log = this.log;
        if (log == null) {
            return android.util.Log.e("update_".concat(this.tagName), str);
        }
        return log.mo78623e(str);
    }
}
