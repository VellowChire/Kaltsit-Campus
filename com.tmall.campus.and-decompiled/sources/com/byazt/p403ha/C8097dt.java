package com.byazt.p403ha;

import com.byazt.jce.BlockingQueueC8506vf;
import com.byazt.jce.ThreadFactoryC8502dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.C10184t;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ha.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 977, 71})
public class C8097dt extends C8100vf {
    @Override // com.byazt.p403ha.C8100vf, java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void allowCoreThreadTimeOut(boolean z) {
    }

    public C8097dt(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, new BlockingQueueC8506vf(blockingQueue), new ThreadFactoryC8502dt(threadFactory, 2));
        m36357vf();
    }

    public C8097dt(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, new BlockingQueueC8506vf(blockingQueue), new ThreadFactoryC8502dt(threadFactory, 2), rejectedExecutionHandler);
        m36357vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m36357vf() {
        if (C10181g.f45999a.m49694i()) {
            if (!allowsCoreThreadTimeOut()) {
                setKeepAliveTime(m36356vf(20L), TimeUnit.SECONDS);
                try {
                    super.allowCoreThreadTimeOut(true);
                } catch (Throwable unused) {
                }
            }
            C10184t.f46036vf.m49742vf(this);
        }
    }

    @Override // com.byazt.p403ha.C8100vf, java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(new ThreadFactoryC8502dt(threadFactory, 2));
    }

    /* JADX INFO: renamed from: a */
    private ExecutorService m36355a() {
        C10184t c10184t = C10184t.f46036vf;
        return c10184t.m49740vf("PThreadPoolExecutor", c10184t.m49739vf(getQueue()));
    }

    @Override // com.byazt.p403ha.C8100vf, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public <T> Future<T> submit(Callable<T> callable) {
        if (C10181g.f45999a.m49694i()) {
            try {
                return super.submit(callable);
            } catch (OutOfMemoryError e) {
                ExecutorService executorServiceM36355a = m36355a();
                if (executorServiceM36355a != null) {
                    return executorServiceM36355a.submit(callable);
                }
                throw e;
            }
        }
        return super.submit(callable);
    }

    @Override // com.byazt.p403ha.C8100vf, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public <T> Future<T> submit(Runnable runnable, T t) {
        if (C10181g.f45999a.m49694i()) {
            try {
                return super.submit(runnable, t);
            } catch (OutOfMemoryError e) {
                ExecutorService executorServiceM36355a = m36355a();
                if (executorServiceM36355a != null) {
                    return executorServiceM36355a.submit(runnable, t);
                }
                throw e;
            }
        }
        return super.submit(runnable, t);
    }

    @Override // com.byazt.p403ha.C8100vf, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public Future submit(Runnable runnable) {
        if (C10181g.f45999a.m49694i()) {
            try {
                return super.submit(runnable);
            } catch (OutOfMemoryError e) {
                ExecutorService executorServiceM36355a = m36355a();
                if (executorServiceM36355a != null) {
                    return executorServiceM36355a.submit(runnable);
                }
                throw e;
            }
        }
        return super.submit(runnable);
    }

    @Override // com.byazt.p403ha.C8100vf, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor, com.byazt.p691tz.InterfaceC10185vf
    public void execute(Runnable runnable) {
        if (C10181g.f45999a.m49694i()) {
            try {
                super.execute(runnable);
                return;
            } catch (OutOfMemoryError e) {
                ExecutorService executorServiceM36355a = m36355a();
                if (executorServiceM36355a != null) {
                    executorServiceM36355a.execute(runnable);
                    return;
                }
                throw e;
            }
        }
        super.execute(runnable);
    }

    /* JADX INFO: renamed from: vf */
    private long m36356vf(long j) {
        long jMin = Math.min(j, getKeepAliveTime(TimeUnit.SECONDS));
        if (jMin > 1) {
            return jMin;
        }
        return 1L;
    }
}
