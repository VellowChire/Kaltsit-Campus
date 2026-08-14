package com.taobao.android.weex_framework.pool.thread;

/* JADX INFO: loaded from: classes6.dex */
public class CancelFlag {
    private volatile boolean cancelled = false;

    public void cancel() {
        this.cancelled = true;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }
}
