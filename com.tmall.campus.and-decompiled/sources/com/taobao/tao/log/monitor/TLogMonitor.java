package com.taobao.tao.log.monitor;

/* JADX INFO: loaded from: classes6.dex */
public interface TLogMonitor {
    void stageError(String tlogStage, String name, String content);

    void stageError(String tlogStage, String name, Throwable throwable);

    void stageInfo(String tlogStage, String name, String content);
}
