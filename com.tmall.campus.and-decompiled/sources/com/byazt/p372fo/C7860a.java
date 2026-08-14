package com.byazt.p372fo;

import com.byazt.jce.RunnableC8505t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.fo.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 88, 63})
public class C7860a extends AbstractC7863vf {

    /* JADX INFO: renamed from: vf */
    public AtomicInteger f33662vf;

    @Override // com.byazt.p372fo.AbstractC7863vf
    /* JADX INFO: renamed from: a */
    public int mo34664a() {
        return 1;
    }

    public C7860a(int i, int i2, long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, new SynchronousQueue(), threadFactory);
        this.f33662vf = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        Runnable runnablePoll;
        super.afterExecute(runnable, th);
        BlockingQueue<Runnable> queue = C10181g.f45999a.m49690g().getQueue();
        if (queue.size() == 0) {
            return;
        }
        int maximumPoolSize = getMaximumPoolSize();
        if (this.f33662vf.get() >= Math.max(getCorePoolSize(), maximumPoolSize / 4)) {
            return;
        }
        try {
            this.f33662vf.getAndIncrement();
            int activeCount = getActiveCount();
            while (activeCount < maximumPoolSize / 2 && !isShutdown() && !isTerminated() && !isTerminating() && (runnablePoll = queue.poll()) != null) {
                if (runnablePoll instanceof RunnableC8505t) {
                    RunnableC8505t runnableC8505t = (RunnableC8505t) runnablePoll;
                    runnableC8505t.m38952vf(mo34664a());
                    runnableC8505t.m38946a();
                }
                runnablePoll.run();
                activeCount = getActiveCount();
            }
        } finally {
            this.f33662vf.getAndDecrement();
        }
    }

    @Override // com.byazt.p372fo.AbstractC7863vf
    /* JADX INFO: renamed from: vf */
    public void mo34665vf(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        super.mo34665vf(runnable, outOfMemoryError);
        if (runnable != null) {
            if (runnable instanceof RunnableC8505t) {
                ((RunnableC8505t) runnable).m38954vf(false);
            } else {
                runnable = new RunnableC7862t(runnable);
            }
            C10181g.f45999a.m49690g().execute(runnable);
        }
        try {
            allowCoreThreadTimeOut(false);
        } catch (Exception e) {
            C8826qa.m41128t("BigThreadPool", "oom", e);
        }
    }

    @Override // com.byazt.p372fo.AbstractC7863vf
    /* JADX INFO: renamed from: vf */
    public boolean mo34666vf() {
        return getActiveCount() >= getMaximumPoolSize();
    }

    @Override // com.byazt.p372fo.AbstractC7863vf, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable instanceof RunnableC7862t) {
            super.execute(runnable);
            return;
        }
        if (m34663vf(runnable)) {
            return;
        }
        if (mo34666vf()) {
            if (runnable instanceof RunnableC8505t) {
                ((RunnableC8505t) runnable).m38954vf(false);
            } else {
                runnable = new RunnableC7862t(runnable);
            }
            C10181g.f45999a.m49690g().execute(runnable);
            return;
        }
        super.execute(runnable);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m34663vf(Runnable runnable) {
        RunnableC8505t runnableC7862t;
        if (!C7861dt.m34669t()) {
            return false;
        }
        if (runnable instanceof RunnableC8505t) {
            runnableC7862t = (RunnableC8505t) runnable;
            if (!runnableC7862t.m38949t()) {
                return false;
            }
        } else {
            runnableC7862t = new RunnableC7862t(runnable);
        }
        RunnableC8505t.f37463vf.incrementAndGet();
        runnableC7862t.m38954vf(false);
        C10181g.f45999a.m49690g().execute(runnableC7862t);
        return true;
    }
}
