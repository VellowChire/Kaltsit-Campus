package com.taobao.monitor.impl.trace;

/* JADX INFO: loaded from: classes6.dex */
public interface IDispatcher<LISTENER> {
    void addListener(LISTENER listener);

    void removeListener(LISTENER listener);
}
