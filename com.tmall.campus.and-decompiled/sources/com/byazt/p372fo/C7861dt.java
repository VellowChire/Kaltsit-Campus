package com.byazt.p372fo;

import com.byazt.jce.RunnableC8505t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.fo.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 88, 71})
public class C7861dt extends AbstractC7863vf {
    @Override // com.byazt.p372fo.AbstractC7863vf
    /* JADX INFO: renamed from: a */
    public int mo34664a() {
        return 2;
    }

    public C7861dt(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (C10181g.f46000dt) {
            m34667dt();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m34667dt() {
        BlockingQueue<Runnable> queue = getQueue();
        int iM49714y = C10181g.f45999a.m49714y();
        if (getCorePoolSize() == iM49714y || queue == null || queue.size() != 0) {
            return;
        }
        setCorePoolSize(iM49714y);
    }

    /* JADX INFO: renamed from: i */
    private boolean m34668i() {
        BlockingQueue<Runnable> queue = getQueue();
        int corePoolSize = getCorePoolSize();
        int i = corePoolSize * 2;
        int iMin = Math.min(corePoolSize + 4, C10181g.f46001vf);
        if (corePoolSize >= iMin || queue == null || queue.size() < i) {
            return false;
        }
        try {
            setCorePoolSize(iMin);
            return true;
        } catch (Exception e) {
            C8826qa.m41136vf("BizCoreThreadPool", e.getMessage());
            return false;
        }
    }

    @Override // com.byazt.p372fo.AbstractC7863vf
    /* JADX INFO: renamed from: vf */
    public void mo34665vf(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        boolean zOffer;
        super.mo34665vf(runnable, outOfMemoryError);
        if (runnable != null) {
            try {
                zOffer = getQueue().offer(runnable);
            } catch (Throwable unused) {
                throw outOfMemoryError;
            }
        } else {
            try {
                C10181g.f46000dt = false;
                zOffer = true;
            } catch (Throwable unused2) {
                return;
            }
        }
        try {
            allowCoreThreadTimeOut(false);
        } catch (Throwable unused3) {
        }
        if (!zOffer) {
            throw outOfMemoryError;
        }
    }

    @Override // com.byazt.p372fo.AbstractC7863vf
    /* JADX INFO: renamed from: vf */
    public boolean mo34666vf() {
        BlockingQueue<Runnable> queue = getQueue();
        return queue != null && queue.size() > getCorePoolSize() * 2;
    }

    @Override // com.byazt.p372fo.AbstractC7863vf, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (C10181g.f46000dt) {
            m34668i();
        }
        super.execute(runnable);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m34669t() {
        ThreadPoolExecutor threadPoolExecutorM49690g = C10181g.f45999a.m49690g();
        if (threadPoolExecutorM49690g.getQueue().size() != 0 || threadPoolExecutorM49690g.isShutdown() || threadPoolExecutorM49690g.isTerminated()) {
            return false;
        }
        int activeCount = threadPoolExecutorM49690g.getActiveCount();
        int corePoolSize = threadPoolExecutorM49690g.getCorePoolSize();
        return activeCount < corePoolSize + (-1) && RunnableC8505t.f37463vf.get() < corePoolSize / 2;
    }
}
