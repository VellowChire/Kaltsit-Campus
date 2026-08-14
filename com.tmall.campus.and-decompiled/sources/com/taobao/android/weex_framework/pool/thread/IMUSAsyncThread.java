package com.taobao.android.weex_framework.pool.thread;

/* JADX INFO: loaded from: classes6.dex */
public interface IMUSAsyncThread extends IMUSHandler {
    void destroyThread();

    int getThreadId();

    void setThreadId(int i);
}
