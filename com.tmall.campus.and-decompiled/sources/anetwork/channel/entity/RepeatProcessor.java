package anetwork.channel.entity;

import anet.channel.AwcnConfig;
import anet.channel.util.ALog;
import com.taobao.android.virtual_thread.face.ThreadNameFactory;
import com.taobao.android.virtual_thread.face.VExecutors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class RepeatProcessor {

    /* JADX INFO: renamed from: id */
    public static AtomicInteger f159id = new AtomicInteger(0);
    public static ExecutorService[] threadPool;

    public static void submitTask(int i, Runnable runnable) {
        threadPool[Math.abs(i % getThreadPoolSize())].submit(runnable);
    }

    public static synchronized int getThreadPoolSize() {
        ExecutorService[] executorServiceArr = threadPool;
        if (executorServiceArr != null) {
            return executorServiceArr.length;
        }
        int waitThreadCount = AwcnConfig.getWaitThreadCount();
        threadPool = new ExecutorService[waitThreadCount];
        if (AwcnConfig.isUseVirtualThread()) {
            for (int i = 0; i < waitThreadCount; i++) {
                threadPool[i] = VExecutors.newSingleThreadExecutor(new ThreadNameFactory() { // from class: anetwork.channel.entity.RepeatProcessor.1
                    @Override // com.taobao.android.virtual_thread.face.ThreadNameFactory
                    public String newThreadName() {
                        return String.format("RepeaterThread:%d", Integer.valueOf(RepeatProcessor.f159id.getAndIncrement()));
                    }
                });
            }
        } else {
            for (int i2 = 0; i2 < waitThreadCount; i2++) {
                threadPool[i2] = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: anetwork.channel.entity.RepeatProcessor.2
                    @Override // java.util.concurrent.ThreadFactory
                    public Thread newThread(Runnable runnable) {
                        return new Thread(runnable, String.format("RepeaterThread:%d", Integer.valueOf(RepeatProcessor.f159id.getAndIncrement())));
                    }
                });
            }
        }
        ALog.m356e("awcn.RepeatProcessor", "getThreadPoolSize!!", null, "length", Integer.valueOf(threadPool.length), "isUseVirtualThread", Boolean.valueOf(AwcnConfig.isUseVirtualThread()));
        return threadPool.length;
    }
}
