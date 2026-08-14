package com.taobao.android;

/* JADX INFO: loaded from: classes6.dex */
interface AliMonitorIPool {
    <T extends AliMonitorReusable> void offer(T item);

    <T extends AliMonitorReusable> T poll(Class<T> type, Object... params);
}
