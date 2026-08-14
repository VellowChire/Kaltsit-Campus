package com.taobao.tao.log;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface ITLogController {
    boolean checkLogLength(String message);

    String compress(String content);

    void destroyLog(boolean isDestroy);

    byte[] ecrypted(byte[] input);

    byte[] ecrypted(byte[] input, int inputOffset, int inputLen);

    LogLevel getLogLevel(String module);

    boolean isFilter(LogLevel level, String tag);

    boolean isOpenLog();

    void openLog(boolean isOpen);

    void setEndTime(long time);

    void setLogLevel(String logLevel);

    void setModuleFilter(Map<String, LogLevel> modules);
}
