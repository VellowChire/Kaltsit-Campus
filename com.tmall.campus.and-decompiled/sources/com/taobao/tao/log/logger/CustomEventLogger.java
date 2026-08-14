package com.taobao.tao.log.logger;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.utils.TLogThreadPool;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class CustomEventLogger extends EventLogger {

    @JSONField(name = C3719b.f5131l)
    public final String biz;

    @JSONField(name = "event")
    public final String event;

    public static CustomEventLogger builder(String bizName, String eventName) {
        return new CustomEventLogger(bizName, eventName);
    }

    private CustomEventLogger(String bizName, String eventName) {
        super(8);
        this.biz = bizName;
        this.event = eventName;
    }

    @Override // com.taobao.tao.log.logger.EventLogger, com.taobao.tao.log.logger.ILogger
    public void log() {
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.logger.CustomEventLogger$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$log$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$log$0() {
        TLogNative.writeLog(LogCategory.EventLog, LogLevel.I, "EventLog", this.biz, toString());
    }
}
