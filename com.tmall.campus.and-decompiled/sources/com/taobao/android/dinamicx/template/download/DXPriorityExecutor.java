package com.taobao.android.dinamicx.template.download;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import java.util.Comparator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class DXPriorityExecutor extends ThreadPoolExecutor {
    private static final int CORE_POOL_SIZE = 5;
    private static final int KEEP_ALIVE = 3;
    private static final int MAXIMUM_POOL_SIZE = 8;
    private static final int MAXIMUM_QUEUE_SIZE = 512;
    private static final AtomicLong SEQ_SEED = new AtomicLong(0);
    private static final ThreadFactory sThreadFactory = new ThreadFactory() { // from class: com.taobao.android.dinamicx.template.download.DXPriorityExecutor.1
        private final AtomicInteger mCount = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(runnable, "download#" + this.mCount.getAndIncrement());
        }
    };
    private static final Comparator FIFO = new Comparator() { // from class: com.taobao.android.dinamicx.template.download.DXPriorityExecutor.2
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (!(obj instanceof DXPriorityRunnable) || !(obj2 instanceof DXPriorityRunnable)) {
                return 0;
            }
            DXPriorityRunnable dXPriorityRunnable = (DXPriorityRunnable) obj;
            DXPriorityRunnable dXPriorityRunnable2 = (DXPriorityRunnable) obj2;
            int i = dXPriorityRunnable.priority - dXPriorityRunnable2.priority;
            return i == 0 ? (int) (dXPriorityRunnable.SEQ - dXPriorityRunnable2.SEQ) : i;
        }
    };
    private static final Comparator LIFO = new Comparator() { // from class: com.taobao.android.dinamicx.template.download.DXPriorityExecutor.3
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (!(obj instanceof DXPriorityRunnable) || !(obj2 instanceof DXPriorityRunnable)) {
                return 0;
            }
            DXPriorityRunnable dXPriorityRunnable = (DXPriorityRunnable) obj;
            DXPriorityRunnable dXPriorityRunnable2 = (DXPriorityRunnable) obj2;
            int i = dXPriorityRunnable.priority - dXPriorityRunnable2.priority;
            return i == 0 ? (int) (dXPriorityRunnable2.SEQ - dXPriorityRunnable.SEQ) : i;
        }
    };

    public DXPriorityExecutor(boolean z) {
        this(5, z);
    }

    public DXPriorityExecutor(int i, boolean z) {
        this(i, 8, 3L, TimeUnit.SECONDS, new PriorityBlockingQueue(512, z ? FIFO : LIFO), sThreadFactory);
    }

    public DXPriorityExecutor(int i, boolean z, ThreadFactory threadFactory) {
        this(i, 8, 3L, TimeUnit.SECONDS, new PriorityBlockingQueue(512, z ? FIFO : LIFO), threadFactory);
    }

    public DXPriorityExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
        try {
            allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    public boolean isBusy() {
        return getActiveCount() >= getCorePoolSize();
    }

    public void clear() {
        getQueue().clear();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        try {
            if (runnable instanceof DXPriorityRunnable) {
                ((DXPriorityRunnable) runnable).SEQ = SEQ_SEED.getAndIncrement();
            }
            super.execute(runnable);
        } catch (Throwable th) {
            DXRemoteLog.remoteLoge(DXExceptionUtil.getStackTrace(th));
        }
    }
}
