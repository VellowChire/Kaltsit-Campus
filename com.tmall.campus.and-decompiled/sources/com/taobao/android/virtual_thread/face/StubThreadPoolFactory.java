package com.taobao.android.virtual_thread.face;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.android.virtual_thread.VThread;
import com.taobao.android.virtual_thread.VirtualThread;
import com.taobao.android.virtual_thread.VirtualThreadFactory;
import com.taobao.android.virtual_thread.stub.StubScheduledThreadPoolExecutor;
import com.taobao.android.virtual_thread.stub.StubThreadPoolExecutor;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class StubThreadPoolFactory implements ThreadPoolFactory {
    private static final ExecutorService sharedPool = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 3, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.taobao.android.virtual_thread.face.StubThreadPoolFactory$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return StubThreadPoolFactory.lambda$static$0(runnable);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$0(Runnable runnable) {
        return new Thread(runnable, "shared-pool");
    }

    @Override // com.taobao.android.virtual_thread.face.ThreadPoolFactory
    @NonNull
    public ExecutorService defaultSharedThreadPool() {
        return sharedPool;
    }

    @Override // com.taobao.android.virtual_thread.face.ThreadPoolFactory
    @NonNull
    public ExecutorService createExecutorService(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadNameFactory threadNameFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return new StubThreadPoolExecutor(i, i2, j, timeUnit, blockingQueue, new DefaultThreadFactory(threadNameFactory), rejectedExecutionHandler);
    }

    @Override // com.taobao.android.virtual_thread.face.ThreadPoolFactory
    @NonNull
    public ScheduledExecutorService createScheduledExecutorService(int i, ThreadNameFactory threadNameFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return new StubScheduledThreadPoolExecutor(i, new DefaultThreadFactory(threadNameFactory), rejectedExecutionHandler);
    }

    @Override // com.taobao.android.virtual_thread.face.ThreadPoolFactory
    public void runImmediately(Runnable runnable) {
        new VThread(runnable, "v-imm-task").start();
    }

    public static final class DefaultThreadFactory extends VirtualThreadFactory {
        private final ThreadNameFactory nameFactory;

        public DefaultThreadFactory(ThreadNameFactory threadNameFactory) {
            this.nameFactory = threadNameFactory;
        }

        @Override // com.taobao.android.virtual_thread.VirtualThreadFactory
        @NonNull
        public VirtualThread newVirtualThread(Runnable runnable) {
            return new VirtualThread(runnable, this.nameFactory.newThreadName());
        }
    }
}
