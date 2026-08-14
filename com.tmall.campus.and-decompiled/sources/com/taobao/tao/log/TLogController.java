package com.taobao.tao.log;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.tao.log.utils.TLogFileManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TLogController implements ITLogController {
    private static final String TAG = "TLogController";
    private LogLevel logLevel;
    private Map<String, LogLevel> moduleFilter;

    @Override // com.taobao.tao.log.ITLogController
    public boolean checkLogLength(String message) {
        return false;
    }

    @Override // com.taobao.tao.log.ITLogController
    public String compress(String content) {
        return null;
    }

    @Override // com.taobao.tao.log.ITLogController
    public void destroyLog(boolean isDestroy) {
    }

    @Override // com.taobao.tao.log.ITLogController
    public boolean isOpenLog() {
        return true;
    }

    @Override // com.taobao.tao.log.ITLogController
    public void openLog(boolean isOpen) {
    }

    @Override // com.taobao.tao.log.ITLogController
    @Deprecated
    public void setEndTime(long time) {
    }

    private TLogController() {
        this.logLevel = LogLevel.E;
        this.moduleFilter = new ConcurrentHashMap();
    }

    public static class SingletonHolder {
        private static final TLogController INSTANCE = new TLogController();

        private SingletonHolder() {
        }
    }

    public static final TLogController getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void addModuleFilter(Map<String, LogLevel> module) {
        if (module == null || module.size() <= 0) {
            return;
        }
        for (String str : module.keySet()) {
            getInstance().addModuleFilter(str, module.get(str));
        }
    }

    public void addModuleFilter(String module, LogLevel level) {
        if (module == null) {
            return;
        }
        TLog.loge(TAG, "", String.format("addModuleFilter: %s-%s", module, level.getName()));
        this.moduleFilter.put(module, level);
        if (TLogInitializer.getInstance().getInitState() == 2 && TLogNative.isSoOpen()) {
            try {
                TLogNative.addModuleFilter(module, level.getIndex());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void cleanModuleFilter() {
        this.moduleFilter.clear();
        TLog.loge(TAG, "", String.format("cleanModuleFilter", new Object[0]));
    }

    public void setLogLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
        if (TLogInitializer.getInstance().getInitState() == 2 && TLogNative.isSoOpen()) {
            try {
                TLogNative.setLogLevel(logLevel.getIndex());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void closeLog() {
        if (TLogInitializer.getInstance().getInitState() == 2 && TLogNative.isSoOpen()) {
            try {
                TLogNative.setLogLevel(LogLevel.L.getIndex());
                TLogNative.appenderClose();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void resumeLog(Context context, LogLevel logLevel) {
        if (TLogInitializer.getInstance().getInitState() != 2) {
            return;
        }
        try {
            TLogNative.appenderOpen(TLogConfig.logLevel.getIndex(), TLogFileManager.getLogCacheDir().getAbsolutePath(), TLogFileManager.getLogFileDir().getAbsolutePath(), TLogConfig.namePrefix, TLogFileManager.getLogSuffix(), TLogConfig.appkey, TLogConfig.logMaxSize, TLogConfig.logCacheSize, TLogConfig.useZstd, TLogConfig.zstdLevel, TLogConfig.maxLogDays, TLogConfig.useSlice, TLogConfig.sliceSize, TLogConfig.sliceTotalSize);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateLogLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    public void updateAsyncConfig() {
        if (this.moduleFilter == null || this.logLevel == null || !TLogNative.isSoOpen()) {
            return;
        }
        try {
            TLogNative.setLogLevel(this.logLevel.getIndex());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.taobao.tao.log.ITLogController
    public boolean isFilter(LogLevel level, String tag) {
        LogLevel logLevel = this.logLevel;
        if (logLevel != null && level != null && tag != null) {
            if (logLevel.getIndex() <= level.getIndex()) {
                return true;
            }
            int iIndexOf = tag.indexOf(".");
            if (iIndexOf >= 0 && iIndexOf < tag.length()) {
                String strSubstring = tag.substring(0, iIndexOf);
                if (!TextUtils.isEmpty(strSubstring) && this.moduleFilter.size() > 0 && this.moduleFilter.get(strSubstring) != null && this.moduleFilter.get(strSubstring).getIndex() <= level.getIndex()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.taobao.tao.log.ITLogController
    public byte[] ecrypted(byte[] input, int inputOffset, int inputLen) {
        return new byte[0];
    }

    @Override // com.taobao.tao.log.ITLogController
    public byte[] ecrypted(byte[] input) {
        return new byte[0];
    }

    @Override // com.taobao.tao.log.ITLogController
    public LogLevel getLogLevel(String module) {
        if (TextUtils.isEmpty(module)) {
            return this.logLevel;
        }
        LogLevel logLevel = this.moduleFilter.get(module);
        return logLevel == null ? this.logLevel : logLevel;
    }

    @Override // com.taobao.tao.log.ITLogController
    public void setLogLevel(String logLevel) {
        updateLogLevel(TLogUtils.convertLogLevel(logLevel));
    }

    @Override // com.taobao.tao.log.ITLogController
    public void setModuleFilter(Map<String, LogLevel> modules) {
        addModuleFilter(modules);
    }
}
