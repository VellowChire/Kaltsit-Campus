package com.taobao.monitor.impl.processor;

/* JADX INFO: loaded from: classes6.dex */
public interface IProcessor {

    public interface IProcessorLifeCycle {
        void processorOnEnd(IProcessor iProcessor);

        void processorOnStart(IProcessor iProcessor);
    }
}
