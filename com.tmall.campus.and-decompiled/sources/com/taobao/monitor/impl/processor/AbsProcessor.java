package com.taobao.monitor.impl.processor;

import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.processor.IProcessor;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsProcessor implements IProcessor {
    public volatile boolean isStopped = false;
    public IProcessor.IProcessorLifeCycle lifeCycle;

    public IDispatcher<?> getDispatcher(String str) {
        return DispatcherManager.getDispatcher(str);
    }

    public void setLifeCycle(IProcessor.IProcessorLifeCycle iProcessorLifeCycle) {
        this.lifeCycle = iProcessorLifeCycle;
    }

    public void startProcessor(long j) {
        IProcessor.IProcessorLifeCycle iProcessorLifeCycle = this.lifeCycle;
        if (iProcessorLifeCycle != null) {
            iProcessorLifeCycle.processorOnStart(this);
        }
    }

    public void stopProcessor() {
        if (this.isStopped) {
            return;
        }
        this.isStopped = true;
        IProcessor.IProcessorLifeCycle iProcessorLifeCycle = this.lifeCycle;
        if (iProcessorLifeCycle != null) {
            iProcessorLifeCycle.processorOnEnd(this);
        }
    }

    public void resetFlag() {
        this.isStopped = false;
    }

    public void postStopProcessor() {
        Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.impl.processor.AbsProcessor.1
            @Override // java.lang.Runnable
            public void run() {
                AbsProcessor.this.stopProcessor();
            }
        });
    }
}
