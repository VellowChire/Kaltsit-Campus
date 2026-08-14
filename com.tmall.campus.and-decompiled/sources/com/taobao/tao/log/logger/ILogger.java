package com.taobao.tao.log.logger;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ILogger {

    @JSONField(name = "data")
    protected Map<String, String> data = null;

    public abstract void log();

    public void log(Executor executor) {
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.taobao.tao.log.logger.ILogger$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.log();
                }
            });
        }
    }

    public Map<String, String> getData() {
        return this.data;
    }

    public String toString() {
        return JSON.toJSONString(this);
    }
}
