package com.taobao.monitor.impl.common;

import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public class APMContext {
    public static IDispatcher<?> getDispatcher(String str) {
        return DispatcherManager.getDispatcher(str);
    }
}
