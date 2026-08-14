package com.taobao.slide.task;

import com.taobao.slide.api.SlideLoad;
import com.taobao.slide.api.SlideSubscriber;
import com.taobao.slide.model.ResultDO;
import com.taobao.slide.stat.Monitor;
import com.taobao.slide.util.SLog;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DispatchTask implements Runnable {
    public Map<String, ResultDO> notifyResults;
    public SlideSubscriber subscriber;

    public DispatchTask(SlideSubscriber slideSubscriber, Map<String, ResultDO> map) {
        this.subscriber = slideSubscriber;
        this.notifyResults = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            for (Map.Entry<String, ResultDO> entry : this.notifyResults.entrySet()) {
                Monitor.commitCount("slide_notify", String.format("%s:%s", entry.getValue().name, entry.getValue().version));
                if (SlideLoad.isDebug) {
                    SLog.m78582d("Dispatch", "dispatch ", entry.getValue().toString());
                }
            }
            SLog.m78585i("Dispatch", "onNotify", this.notifyResults.keySet().toString());
            this.subscriber.onNotify(this.notifyResults);
        } catch (Throwable th) {
            SLog.m78583e("Dispatch", "run", th, new Object[0]);
        }
    }
}
