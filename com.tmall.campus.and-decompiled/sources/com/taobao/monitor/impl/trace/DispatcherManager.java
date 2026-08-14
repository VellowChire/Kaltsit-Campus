package com.taobao.monitor.impl.trace;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DispatcherManager {
    public static final Map<String, IDispatcher<?>> nameServers = new HashMap();

    public static void addDispatcher(String str, IDispatcher<?> iDispatcher) {
        nameServers.put(str, iDispatcher);
    }

    public static IDispatcher<?> getDispatcher(String str) {
        IDispatcher<?> iDispatcher = nameServers.get(str);
        return iDispatcher == null ? EmptyDispatcher.NULL : iDispatcher;
    }

    public static boolean isEmpty(IDispatcher<?> iDispatcher) {
        return iDispatcher == null || iDispatcher == EmptyDispatcher.NULL;
    }
}
