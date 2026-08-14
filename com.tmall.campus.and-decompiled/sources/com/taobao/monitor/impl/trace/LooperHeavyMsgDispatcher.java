package com.taobao.monitor.impl.trace;

import com.taobao.metrickit.MetricKitEventManager;

/* JADX INFO: loaded from: classes6.dex */
public class LooperHeavyMsgDispatcher extends AbsDispatcher<Object> implements MetricKitEventManager.IEventListener {
    public LooperHeavyMsgDispatcher() {
        MetricKitEventManager.addObserver(94, this);
    }
}
