package com.taobao.android;

import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TTraceLog;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: classes6.dex */
public class AliLogImp implements AliLogInterface {
    private static final AliLogImp sInstance = new AliLogImp();
    private TLog mTLog;

    private AliLogImp() {
    }

    public static AliLogImp getInstance() {
        return sInstance;
    }

    @Override // com.taobao.android.AliLogInterface
    public boolean isValid() {
        return AdapterForTLog.isValid();
    }

    @Override // com.taobao.android.AliLogInterface
    public void logv(String tag, String... content) {
        AdapterForTLog.logv(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logd(String tag, String... content) {
        AdapterForTLog.logd(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logi(String tag, String... content) {
        AdapterForTLog.logi(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logw(String tag, String... content) {
        AdapterForTLog.logw(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void loge(String tag, String... content) {
        AdapterForTLog.loge(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logv(String tag, String content) {
        AdapterForTLog.logv(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logd(String tag, String content) {
        AdapterForTLog.logd(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logi(String tag, String content) {
        AdapterForTLog.logi(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logw(String tag, String content) {
        AdapterForTLog.logw(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void loge(String tag, String content) {
        AdapterForTLog.loge(tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logw(String tag, String content, Throwable throwable) {
        AdapterForTLog.logw(tag, content, throwable);
    }

    @Override // com.taobao.android.AliLogInterface
    public void loge(String tag, String content, Throwable throwable) {
        AdapterForTLog.loge(tag, content, throwable);
    }

    @Override // com.taobao.android.AliLogInterface
    @Deprecated
    public void traceLog(String clientTraceId, String serverTraceId) {
        AdapterForTLog.traceLog(clientTraceId, serverTraceId);
    }

    @Override // com.taobao.android.AliLogInterface
    public String getLogLevel(String module) {
        return AdapterForTLog.getLogLevel(module);
    }

    @Override // com.taobao.android.AliLogInterface
    public String getLogLevel() {
        return AdapterForTLog.getLogLevel();
    }

    @Override // com.taobao.android.AliLogInterface
    public void logv(String module, String tag, String content) {
        TLog.logv(module, tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logd(String module, String tag, String content) {
        TLog.logd(module, tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logi(String module, String tag, String content) {
        TLog.logi(module, tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void logw(String module, String tag, String content) {
        TLog.logw(module, tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void loge(String module, String tag, String content) {
        TLog.loge(module, tag, content);
    }

    @Override // com.taobao.android.AliLogInterface
    public void traceLog(String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext) {
        TTraceLog.event(cntID, refID, module, tag, eventTime, eventName, eventCode, codeMsg, eventType, bizCode, ext);
    }

    @Override // com.taobao.android.AliLogInterface
    public void traceLogd(String cntID, String refID, String module, String tag, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext) {
        TTraceLog.debugEvent(cntID, refID, module, tag, eventTime, eventName, eventCode, codeMsg, eventType, bizCode, ext);
    }
}
