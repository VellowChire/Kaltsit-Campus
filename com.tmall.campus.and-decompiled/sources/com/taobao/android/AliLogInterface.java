package com.taobao.android;

/* JADX INFO: loaded from: classes6.dex */
public interface AliLogInterface {
    String getLogLevel();

    String getLogLevel(String module);

    boolean isValid();

    void logd(String tag, String content);

    void logd(String module, String tag, String content);

    void logd(String tag, String... content);

    void loge(String tag, String content);

    void loge(String module, String tag, String content);

    void loge(String tag, String content, Throwable throwable);

    void loge(String tag, String... content);

    void logi(String tag, String content);

    void logi(String module, String tag, String content);

    void logi(String tag, String... content);

    void logv(String tag, String content);

    void logv(String module, String tag, String content);

    void logv(String tag, String... content);

    void logw(String tag, String content);

    void logw(String module, String tag, String content);

    void logw(String tag, String content, Throwable throwable);

    void logw(String tag, String... content);

    @Deprecated
    void traceLog(String clientTraceId, String serverTraceId);

    void traceLog(String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext);

    void traceLogd(String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext);
}
