package android.taobao.windvane.thread;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class WVThreadFactory implements ThreadFactory {
    public final String namePrefix;
    public final AtomicInteger threadNumber = new AtomicInteger(1);

    public WVThreadFactory(String str) {
        this.namePrefix = str + "-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.namePrefix + this.threadNumber.getAndIncrement());
        thread.setPriority(5);
        return thread;
    }
}
