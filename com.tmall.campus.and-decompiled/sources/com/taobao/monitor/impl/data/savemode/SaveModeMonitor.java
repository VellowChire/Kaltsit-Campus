package com.taobao.monitor.impl.data.savemode;

import androidx.annotation.Keep;
import com.taobao.metrickit.MetricKitEventManager;

/* JADX INFO: loaded from: classes6.dex */
public class SaveModeMonitor implements MetricKitEventManager.IEventListener {
    @Keep
    public SaveModeMonitor() {
        MetricKitEventManager.addObserver(92, this);
        MetricKitEventManager.addObserver(93, this);
    }
}
