package com.taobao.tao.log.interceptor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.interceptor.ITLogRealTimeUploader;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
class RealTimeLogWriteListener implements ITLogWriteCallback {
    private static final String TAG = "RealTimeLogListener";
    private RealTimeLogConfig config;
    private final Context context;
    private final AtomicInteger index = new AtomicInteger(0);
    private final ITLogRealTimeUploader uploader;

    public RealTimeLogWriteListener(Context context, RealTimeLogConfig config, ITLogRealTimeUploader uploader) {
        this.context = context;
        this.uploader = uploader;
        this.config = config;
    }

    public void updateConfig(RealTimeLogConfig config) {
        this.config = config;
        ITLogRealTimeUploader iTLogRealTimeUploader = this.uploader;
        if (iTLogRealTimeUploader != null) {
            iTLogRealTimeUploader.updateConfig(config);
        }
    }

    public void start() {
        Log.d(TAG, "Start to listen log write");
        ITLogRealTimeUploader iTLogRealTimeUploader = this.uploader;
        if (iTLogRealTimeUploader != null) {
            iTLogRealTimeUploader.init(this.context, this.config, new ITLogRealTimeUploader.UploadCallback() { // from class: com.taobao.tao.log.interceptor.RealTimeLogWriteListener$$ExternalSyntheticLambda0
                @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader.UploadCallback
                public final void onUploadStop(int i, String str) {
                    this.f$0.lambda$start$0(i, str);
                }
            });
            TLogInterceptorManager.addWriteCallback(this.context, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(int i, String str) {
        Log.d(TAG, String.format("onUploadStop! reason: %d, errCode: %s", Integer.valueOf(i), str));
        RealTimeLogManager.stop(this.context, i);
    }

    public void stop() {
        Log.d(TAG, "Stop listen log write");
        TLogInterceptorManager.removeWriteCallback(this);
        ITLogRealTimeUploader iTLogRealTimeUploader = this.uploader;
        if (iTLogRealTimeUploader != null) {
            iTLogRealTimeUploader.destroy();
        }
    }

    @Override // com.taobao.tao.log.interceptor.ITLogWriteCallback
    public void onLogWrite(long time, long pid, long tid, LogLevel logLevel, LogCategory category, String module, String tag, String content) {
        if (canUpload(category, logLevel, module, tag)) {
            this.uploader.onUpload(formatLog(time, pid, tid, logLevel, category, module, tag, content));
        }
    }

    private boolean canUpload(LogCategory category, LogLevel logLevel, String module, String tag) {
        RealTimeLogConfig realTimeLogConfig = this.config;
        if (realTimeLogConfig != null) {
            long j = realTimeLogConfig.expireTime;
            if (j == -1 || j >= System.currentTimeMillis()) {
                if (this.uploader == null || !this.config.enable) {
                    return false;
                }
                if (category == LogCategory.CodeLog && logLevel.ordinal() < this.config.level) {
                    return false;
                }
                List<String> list = this.config.moduleList;
                if (list != null && !list.contains(module)) {
                    return false;
                }
                List<String> list2 = this.config.tagList;
                return list2 == null || list2.contains(tag);
            }
        }
        RealTimeLogManager.stop(this.context, 6);
        return false;
    }

    @SuppressLint({"DefaultLocale"})
    private String formatLog(long time, long pid, long tid, LogLevel logLevel, LogCategory category, String module, String tag, String content) {
        return String.format("%s%s%d%s%s%s%d%s%d%s%d%s%s%s%s%s%s%s", logLevel.getName(), TLogConstant.COL_SEPARATOR, Long.valueOf(time), TLogConstant.COL_SEPARATOR, category.getName(), TLogConstant.COL_SEPARATOR, Integer.valueOf(this.index.incrementAndGet()), TLogConstant.COL_SEPARATOR, Long.valueOf(pid), TLogConstant.COL_SEPARATOR, Long.valueOf(tid), TLogConstant.COL_SEPARATOR, module, TLogConstant.COL_SEPARATOR, tag, TLogConstant.COL_SEPARATOR, content, TLogConstant.ROW_SEPARATOR);
    }
}
