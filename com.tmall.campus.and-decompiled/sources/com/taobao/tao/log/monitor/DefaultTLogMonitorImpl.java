package com.taobao.tao.log.monitor;

import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultTLogMonitorImpl implements TLogMonitor {
    private static final String TAG = "TLOG_MONITOR";

    @Override // com.taobao.tao.log.monitor.TLogMonitor
    public void stageInfo(String tlogStage, String name, String content) {
        TLog.loge(TAG, tlogStage, buildInfo(tlogStage, name, content));
    }

    @Override // com.taobao.tao.log.monitor.TLogMonitor
    public void stageError(String tlogStage, String name, String content) {
        TLog.loge(TAG, tlogStage, buildInfo(tlogStage, name, content));
    }

    @Override // com.taobao.tao.log.monitor.TLogMonitor
    public void stageError(String tlogStage, String name, Throwable throwable) {
        TLog.loge(TAG, "", buildInfo(tlogStage, name, ""), throwable);
    }

    private String buildInfo(String stage, String name, String content) {
        return String.format("%s:%s:%s", stage, name, content);
    }
}
