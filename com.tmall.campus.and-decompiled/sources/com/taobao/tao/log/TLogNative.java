package com.taobao.tao.log;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.tlog.protocol.TLogSecret;
import com.taobao.tao.log.interceptor.TLogInterceptorManager;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class TLogNative {
    private static final int MAX_CACHE_CAPACITY = 100;
    private static final String TAG = "TLOG.TLogNative";
    private static final ConcurrentLinkedCache<XLoggerInfo> sInitCache = new ConcurrentLinkedCache<>();
    private static int pid = -1;
    private static volatile boolean sOpenSoSuccess = false;

    public static class XLoggerInfo {
        public LogCategory category;
        public LogLevel level;
        public String log;
        public String module;
        public long pid;
        public String tag;
        public long tid;

        /* JADX INFO: renamed from: ts */
        public long f71312ts;
    }

    @Deprecated
    public static native void addModuleFilter(String module, int logLevel);

    public static native void appenderClose();

    public static native void appenderFlush(boolean isSync);

    @Deprecated
    public static native void cleanModuleFilter();

    public static native int getLogLevel();

    private static native boolean initNative(int level, String cacheDir, String logDir, String nameprefix, String logSuffix, String appkey, long fileMaxSize, int fileVersion, long bufferSize, boolean useZstd, int zstd_level, int maxLogDays, boolean useSlice, long sliceSize, long sliceTotalSize, int stackSize, String ext);

    @Deprecated
    public static native void setAppenderMode(int mode);

    @Deprecated
    public static native void setConsoleLogOpen(boolean isOpen);

    public static native void setLogLevel(int logLevel);

    private static native void writeCodeLogNative(int level, String module, String tag, String log);

    private static native void writeTLogNative(long pid2, long tid, long clientTime, int category, int level, String module, String tag, String message);

    private static native void writeTLogNative2(int category, int level, String module, String tag, String message);

    private static native void writeTraceLogNative(int level, String module, String tag, String cntID, String refID, String sceneID, long eventTime, String event, String eventCode, String codeMsg, int eventType, String bizCode, String ext);

    public static void appenderOpen(int loglevel, String cacheDir, String logDir, String namePrefix, String logSuffix, String appkey, long maxFileSize, long bufferSize, boolean useZstd, int zstdLevel, int maxLogDays, boolean useSlice, long sliceSize, long sliceTotalSize) {
        try {
            File file = new File(cacheDir);
            if (!file.exists()) {
                file.mkdirs();
                Log.i(TAG, "create cacheDir");
            }
            File file2 = new File(logDir);
            if (!file2.exists()) {
                file2.mkdirs();
                Log.i(TAG, "create logDir");
            }
            System.loadLibrary("c++_shared");
            Log.e(TAG, "loadLibrary AliHALogEngine");
            System.loadLibrary("AliHALogEngine");
            sOpenSoSuccess = initNative(loglevel, cacheDir, logDir, namePrefix, logSuffix, appkey, maxFileSize * 1048576, TLogConfig.tlogFileVersion, 1024 * bufferSize, useZstd, zstdLevel, maxLogDays, useSlice, sliceSize * 1048576, sliceTotalSize * 1048576, TLogConfig.pthreadStackSize, TLogConfig.zstdLibPath);
            pid = Process.myPid();
            Log.e(TAG, "Init TLOG at process: " + pid);
        } catch (Throwable th) {
            th.printStackTrace();
            Log.e(TAG, "appenderOpen exception: " + th.getMessage());
            HashMap map = new HashMap();
            map.put(TLogEventConst.PARAM_ERR_MSG, th.getMessage());
            TLogEventHelper.event(TLogEventConst.UT_TLOG_INIT_ERR, map);
        }
    }

    public static void appenderFlushData(boolean isSync) {
        try {
            if (pid == Process.myPid()) {
                appenderFlush(isSync);
            }
        } catch (Exception e) {
            Log.e("TLogNative", "appenderFlushData failure", e);
        } catch (UnsatisfiedLinkError e2) {
            Log.e("TLogNative", "appenderFlushData failure, unsatisfied link error", e2);
        }
    }

    public static boolean isSoOpen() {
        return sOpenSoSuccess;
    }

    public static String getSecurityKey() {
        String str = TLogConfig.mRandomSecret;
        return TextUtils.isEmpty(str) ? "t_remote_debugger" : str;
    }

    public static String getRc4EncryptSecretyKeyValue() {
        try {
            return TLogSecret.getInstance().getRc4EncryptSecretValue(TLogConfig.mRandomSecret);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getRsaPublicKeyMd5Value() {
        return TLogSecret.getInstance().getRsaMd5Value();
    }

    public static void eventForNative(String eventName, HashMap<String, String> args) {
        if (TextUtils.isEmpty(eventName)) {
            return;
        }
        try {
            TLogEventHelper.event(eventName, args);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean isModuleEnabledForLevel(int level, String module) {
        if (TLogController.getInstance().getLogLevel("").getIndex() <= level) {
            return true;
        }
        LogLevel logLevel = TLogController.getInstance().getLogLevel(module);
        return logLevel != null && logLevel.getIndex() <= level;
    }

    public static void writeCodeLog(LogLevel level, String module, String tag, String log) {
        if (TextUtils.isEmpty(log)) {
            return;
        }
        if (TLogInitializer.getInstance().isDebugable()) {
            TLog.toLogcat(level, module, tag, log);
        }
        if (TLogInitializer.getInstance().getInitState() == 2) {
            writeCacheTLog();
            if (pid == Process.myPid()) {
                if (!sOpenSoSuccess) {
                    Log.e(TAG, "sOpenSoSuccess:" + sOpenSoSuccess);
                    return;
                }
                TLogInterceptorManager.onWriteRawLog(level, LogCategory.CodeLog, module, tag, log);
                try {
                    if (isModuleEnabledForLevel(level.getIndex(), module)) {
                        writeCodeLogNative(level.getIndex(), module, tag, log);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
            Log.e(TAG, String.format("在fork的进程%d, 写CodeLog (%d). Module=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(pid), module));
            return;
        }
        XLoggerInfo xLoggerInfo = new XLoggerInfo();
        xLoggerInfo.level = level;
        xLoggerInfo.f71312ts = System.currentTimeMillis();
        xLoggerInfo.category = LogCategory.CodeLog;
        xLoggerInfo.pid = Process.myPid();
        xLoggerInfo.tid = Process.myTid();
        xLoggerInfo.module = module;
        xLoggerInfo.tag = tag;
        xLoggerInfo.log = log;
        sInitCache.add(xLoggerInfo);
    }

    public static void writeTraceLog(LogLevel level, String module, String tag, String cntID, String refID, String sceneID, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext) {
        String str;
        String str2;
        LogLevel logLevel;
        String str3;
        if (TextUtils.isEmpty(eventName)) {
            Log.w(TAG, "The eventName is empty");
            return;
        }
        if (TLogInitializer.getInstance().getInitState() == 2) {
            writeCacheTLog();
            if (pid == Process.myPid()) {
                if (!sOpenSoSuccess) {
                    Log.e(TAG, "sOpenSoSuccess:" + sOpenSoSuccess);
                    return;
                }
                try {
                    str = module;
                    try {
                        writeTraceLogNative(level.getIndex(), module, tag, cntID, refID, sceneID, eventTime, eventName, eventCode, codeMsg, eventType, bizCode, ext);
                        TLogInterceptorManager.onWriteTraceLog(level, module, tag, cntID, refID, sceneID, eventTime, eventName, eventCode, codeMsg, eventType, bizCode, ext);
                    } catch (Throwable th) {
                        th = th;
                        th.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str = module;
                }
            } else {
                str = module;
                Log.e(TAG, String.format("在fork的进程%d, 写tlog (%d). Module=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(pid), str));
            }
            logLevel = level;
            str3 = tag;
            str2 = refID;
        } else {
            str = module;
            StringBuilder sb = new StringBuilder();
            sb.append(eventName);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            sb.append(eventType);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            sb.append(ext);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            sb.append(eventCode);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            sb.append(codeMsg);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            sb.append(eventTime);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            sb.append(bizCode);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            sb.append(cntID);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            str2 = refID;
            sb.append(str2);
            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
            sb.append(sceneID);
            XLoggerInfo xLoggerInfo = new XLoggerInfo();
            logLevel = level;
            xLoggerInfo.level = logLevel;
            xLoggerInfo.f71312ts = System.currentTimeMillis();
            xLoggerInfo.category = LogCategory.TraceEventLog;
            xLoggerInfo.module = str;
            str3 = tag;
            xLoggerInfo.tag = str3;
            xLoggerInfo.log = sb.toString();
            xLoggerInfo.pid = Process.myPid();
            xLoggerInfo.tid = Process.myTid();
            sInitCache.add(xLoggerInfo);
        }
        if (!TLogInitializer.getInstance().isDebugable() || DXRecyclerLayout.LOAD_MORE_EMPTY.equals(str2)) {
            return;
        }
        TLog.toLogcat(logLevel, str, str3, String.format("event=%s\next=%s\neventType=%s\neventCode=%s\ncodeMsg=%s\nsceneID=%s\ncntID=%s\nrefID=%s\nbizCode", eventName, ext, Integer.valueOf(eventType), eventCode, codeMsg, sceneID, cntID, refID, bizCode));
    }

    public static void writeLog(LogCategory category, LogLevel level, String module, String tag, String message) {
        if (TextUtils.isEmpty(message)) {
            Log.w(TAG, "message is empty");
            return;
        }
        if (TLogInitializer.getInstance().getInitState() == 2) {
            writeCacheTLog();
            if (pid == Process.myPid()) {
                if (!sOpenSoSuccess) {
                    Log.e(TAG, "sOpenSoSuccess:" + sOpenSoSuccess);
                    return;
                }
                try {
                    writeTLogNative2(category.getIndex(), level.getIndex(), module, tag, message);
                    TLogInterceptorManager.onWriteRawLog(level, category, module, tag, message);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else {
                Log.e(TAG, String.format("在fork的进程%d, 写tlog (%d). Module=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(pid), module));
            }
        } else {
            XLoggerInfo xLoggerInfo = new XLoggerInfo();
            xLoggerInfo.level = LogLevel.E;
            xLoggerInfo.f71312ts = System.currentTimeMillis();
            xLoggerInfo.category = category;
            xLoggerInfo.module = module;
            xLoggerInfo.tag = tag;
            xLoggerInfo.pid = Process.myPid();
            xLoggerInfo.tid = Process.myTid();
            xLoggerInfo.log = message;
            sInitCache.add(xLoggerInfo);
        }
        if (TLogInitializer.getInstance().isDebugable()) {
            TLog.toLogcat(level, module, tag, message);
        }
    }

    private static void writeCacheTLog() {
        if (sOpenSoSuccess) {
            ConcurrentLinkedCache<XLoggerInfo> concurrentLinkedCache = sInitCache;
            if (concurrentLinkedCache.size() > 0) {
                Iterator<XLoggerInfo> iteratorAndClear = concurrentLinkedCache.getIteratorAndClear();
                while (iteratorAndClear.hasNext()) {
                    XLoggerInfo next = iteratorAndClear.next();
                    TLogInterceptorManager.onWriteRawLog(next.tid, next.f71312ts, next.level, next.category, next.module, next.tag, next.log);
                    if (!TLogConfig.isAppDebug && TLogConfig.isDebug) {
                        TLog.toLogcat(next.level, next.module, next.tag, next.log);
                    }
                    if (next.category != LogCategory.CodeLog || isModuleEnabledForLevel(next.level.getIndex(), next.module)) {
                        if (next.pid == pid) {
                            if (TextUtils.isEmpty(next.log)) {
                                return;
                            }
                            try {
                                writeTLogNative(next.pid, next.tid, next.f71312ts, next.category.getIndex(), next.level.getIndex(), next.module, next.tag, next.log);
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        } else {
                            Log.e(TAG, String.format("在fork的进程%d, 写tlog (%d). Module=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(pid), next.module));
                        }
                    }
                }
            }
        }
    }
}
