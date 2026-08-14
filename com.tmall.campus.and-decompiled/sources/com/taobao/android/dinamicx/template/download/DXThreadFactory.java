package com.taobao.android.dinamicx.template.download;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class DXThreadFactory implements ThreadFactory {
    private final AtomicInteger mCount = new AtomicInteger(1);
    private final boolean needIncrement;
    public final String threadName;

    public DXThreadFactory(String str, boolean z) {
        this.threadName = str;
        this.needIncrement = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (this.needIncrement) {
            return new Thread(runnable, this.threadName + "#" + this.mCount.getAndIncrement());
        }
        return new Thread(runnable, this.threadName);
    }
}
