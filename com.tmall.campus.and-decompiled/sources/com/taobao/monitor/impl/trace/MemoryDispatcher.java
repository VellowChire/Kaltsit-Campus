package com.taobao.monitor.impl.trace;

import androidx.annotation.Keep;
import com.taobao.metrickit.MetricKitEventManager;

/* JADX INFO: loaded from: classes6.dex */
public class MemoryDispatcher extends AbsDispatcher<Object> implements MetricKitEventManager.IEventListener {
    @Keep
    public MemoryDispatcher() {
        MetricKitEventManager.addObserver(15, this);
    }
}
