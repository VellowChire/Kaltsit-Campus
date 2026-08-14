package com.byazt.jce;

import com.byazt.p372fo.C7861dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.InterfaceC10185vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.byazt.jce.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, 80})
public class C8507w implements InterfaceC10185vf {

    /* JADX INFO: renamed from: a */
    public final BlockingQueue<Runnable> f37473a;

    /* JADX INFO: renamed from: dt */
    public final Condition f37474dt;

    /* JADX INFO: renamed from: fo */
    public final ThreadPoolExecutor f37475fo;

    /* JADX INFO: renamed from: g */
    public volatile int f37476g;

    /* JADX INFO: renamed from: i */
    public int f37477i;

    /* JADX INFO: renamed from: ju */
    public ThreadPoolExecutor f37478ju;

    /* JADX INFO: renamed from: l */
    public volatile int f37479l;

    /* JADX INFO: renamed from: mj */
    public volatile RejectedExecutionHandler f37480mj;

    /* JADX INFO: renamed from: t */
    public final ReentrantLock f37481t;

    /* JADX INFO: renamed from: vf */
    public final AtomicInteger f37482vf = new AtomicInteger(m38970vf(-536870912, 0));

    /* JADX INFO: renamed from: w */
    public volatile ThreadFactory f37483w;

    /* JADX INFO: renamed from: y */
    public volatile long f37484y;

    /* JADX INFO: renamed from: z */
    public boolean f37485z;

    /* JADX INFO: renamed from: a */
    private static int m38958a(int i) {
        return i & 536870911;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m38960a(int i, int i2) {
        return i < i2;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m38967t(int i) {
        return i < 0;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m38968t(int i, int i2) {
        return i >= i2;
    }

    /* JADX INFO: renamed from: vf */
    private static int m38969vf(int i) {
        return i & (-536870912);
    }

    /* JADX INFO: renamed from: vf */
    private static int m38970vf(int i, int i2) {
        return i | i2;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public long getCompletedTaskCount() {
        return 0L;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public int getLargestPoolSize() {
        return 0;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public long getTaskCount() {
        return 0L;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public int prestartAllCoreThreads() {
        return 0;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public boolean prestartCoreThread() {
        return false;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public void setCorePoolSize(int i) {
    }

    /* JADX INFO: renamed from: dt */
    private boolean m38963dt(int i) {
        return this.f37482vf.compareAndSet(i, i + 1);
    }

    /* JADX INFO: renamed from: t */
    private void m38966t() {
        while (true) {
            int i = this.f37482vf.get();
            if (this.f37482vf.compareAndSet(i, i - 1)) {
                return;
            } else {
                Thread.yield();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m38965i(int i) {
        int i2;
        do {
            i2 = this.f37482vf.get();
            if (m38968t(i2, i)) {
                return;
            }
        } while (!this.f37482vf.compareAndSet(i2, m38970vf(i, m38958a(i2))));
    }

    /* JADX INFO: renamed from: vf */
    public ThreadPoolExecutor m38974vf() {
        if (this.f37478ju == null) {
            this.f37478ju = C10181g.f45999a.m49689fo();
        }
        return this.f37478ju;
    }

    /* JADX INFO: renamed from: a */
    public final void m38973a() {
        while (true) {
            int i = this.f37482vf.get();
            if (m38967t(i) || m38968t(i, 1073741824)) {
                return;
            }
            if ((m38969vf(i) == 0 && !this.f37473a.isEmpty()) || m38958a(i) != 0) {
                return;
            }
            ReentrantLock reentrantLock = this.f37481t;
            reentrantLock.lock();
            try {
                if (this.f37482vf.compareAndSet(i, m38970vf(1073741824, 0))) {
                    this.f37482vf.set(m38970vf(1610612736, 0));
                    this.f37474dt.signalAll();
                    return;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m38975vf(Runnable runnable) {
        this.f37480mj.rejectedExecution(runnable, this.f37475fo);
    }

    /* JADX INFO: renamed from: dt */
    private List<Runnable> m38962dt() {
        BlockingQueue<Runnable> blockingQueue = this.f37473a;
        ArrayList arrayList = new ArrayList();
        blockingQueue.drainTo(arrayList);
        if (!blockingQueue.isEmpty()) {
            for (Runnable runnable : (Runnable[]) blockingQueue.toArray(new Runnable[0])) {
                if (blockingQueue.remove(runnable)) {
                    if (runnable instanceof RunnableC8505t) {
                        arrayList.add(((RunnableC8505t) runnable).f37469t);
                    } else {
                        arrayList.add(runnable);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0083, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        return false;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m38961a(Runnable runnable, boolean z) {
        loop0: while (true) {
            int i = this.f37482vf.get();
            int iM38969vf = m38969vf(i);
            boolean z2 = false;
            if (iM38969vf >= 0 && (iM38969vf != 0 || runnable != null || this.f37473a.isEmpty())) {
                break;
            }
            do {
                int iM38958a = m38958a(i);
                if (iM38958a >= 536870911) {
                    break loop0;
                }
                if (iM38958a >= (z ? this.f37476g : this.f37479l)) {
                    break loop0;
                }
                if (!m38963dt(i)) {
                    i = this.f37482vf.get();
                } else {
                    try {
                        ReentrantLock reentrantLock = this.f37481t;
                        reentrantLock.lock();
                        try {
                            int iM38969vf2 = m38969vf(this.f37482vf.get());
                            if (iM38969vf2 < 0 || (iM38969vf2 == 0 && runnable == null)) {
                                m38974vf().execute(runnable);
                                int iM38958a2 = m38958a(this.f37482vf.get());
                                if (iM38958a2 > this.f37477i) {
                                    this.f37477i = iM38958a2;
                                }
                                z2 = true;
                            }
                            if (!z2) {
                            }
                            return z2;
                        } finally {
                            reentrantLock.unlock();
                        }
                    } finally {
                        m38964i();
                    }
                }
            } while (m38969vf(i) == iM38969vf);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m38964i() {
        ReentrantLock reentrantLock = this.f37481t;
        reentrantLock.lock();
        try {
            m38966t();
            m38973a();
        } finally {
            reentrantLock.unlock();
        }
    }

    public C8507w(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, ThreadPoolExecutor threadPoolExecutor) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f37481t = reentrantLock;
        this.f37474dt = reentrantLock.newCondition();
        if (i < 0 || i2 <= 0 || i2 < i || j < 0) {
            throw new IllegalArgumentException();
        }
        if (blockingQueue == null || threadFactory == null || rejectedExecutionHandler == null) {
            throw null;
        }
        this.f37476g = i;
        this.f37479l = i2;
        this.f37473a = blockingQueue;
        this.f37484y = timeUnit.toNanos(j);
        this.f37483w = threadFactory;
        this.f37480mj = rejectedExecutionHandler;
        this.f37475fo = threadPoolExecutor;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        RunnableC8505t runnableC8505t;
        if (runnable == null) {
            return;
        }
        if (runnable instanceof RunnableC8505t) {
            runnableC8505t = (RunnableC8505t) runnable;
            runnableC8505t.m38953vf(this);
        } else {
            runnableC8505t = new RunnableC8505t(runnable, this);
        }
        m38971vf(runnableC8505t);
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        if (runnable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(runnable, null);
        execute(futureTask);
        return futureTask;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        if (callable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(callable);
        execute(futureTask);
        return futureTask;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        if (runnable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(runnable, t);
        execute(futureTask);
        return futureTask;
    }

    /* JADX INFO: renamed from: vf */
    private void m38971vf(RunnableC8505t runnableC8505t) {
        int i = this.f37482vf.get();
        if (m38958a(i) < this.f37476g) {
            if (m38961a((Runnable) runnableC8505t, true)) {
                C10181g.f45999a.m49699mj();
                return;
            }
            i = this.f37482vf.get();
        }
        if (m38958a(i) == 0) {
            if (m38961a((Runnable) runnableC8505t, false)) {
                C10181g.f45999a.m49699mj();
                return;
            }
            i = this.f37482vf.get();
        }
        if (m38967t(i) && this.f37473a.offer(runnableC8505t)) {
            if (!m38967t(this.f37482vf.get()) && remove(runnableC8505t)) {
                m38975vf(runnableC8505t.m38951vf());
                C10181g.f45999a.m49699mj();
                return;
            } else {
                C10181g.f45999a.m49699mj();
                return;
            }
        }
        if (m38958a(i) < this.f37479l && m38961a((Runnable) runnableC8505t, false)) {
            C10181g.f45999a.m49699mj();
        } else {
            m38975vf(runnableC8505t.m38951vf());
            C10181g.f45999a.m49699mj();
        }
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.ExecutorService
    public void shutdown() {
        ReentrantLock reentrantLock = this.f37481t;
        reentrantLock.lock();
        try {
            m38965i(0);
            reentrantLock.unlock();
            m38973a();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        ReentrantLock reentrantLock = this.f37481t;
        reentrantLock.lock();
        try {
            m38965i(536870912);
            List<Runnable> listM38962dt = m38962dt();
            reentrantLock.unlock();
            m38973a();
            return listM38962dt;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return !m38967t(this.f37482vf.get());
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public boolean isTerminating() {
        int i = this.f37482vf.get();
        return !m38967t(i) && m38960a(i, 1610612736);
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return m38968t(this.f37482vf.get(), 1610612736);
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.f37481t;
        reentrantLock.lock();
        while (!m38968t(this.f37482vf.get(), 1610612736)) {
            try {
                if (nanos > 0) {
                    nanos = this.f37474dt.awaitNanos(nanos);
                } else {
                    reentrantLock.unlock();
                    return false;
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        return true;
    }

    public void finalize() {
        shutdown();
        try {
            super.finalize();
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public void setThreadFactory(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.f37483w = threadFactory;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public ThreadFactory getThreadFactory() {
        return this.f37483w;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
        rejectedExecutionHandler.getClass();
        this.f37480mj = rejectedExecutionHandler;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public RejectedExecutionHandler getRejectedExecutionHandler() {
        return this.f37480mj;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public int getCorePoolSize() {
        return this.f37476g;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public boolean allowsCoreThreadTimeOut() {
        return this.f37485z;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public void allowCoreThreadTimeOut(boolean z) {
        this.f37485z = true;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public void setMaximumPoolSize(int i) {
        if (i <= 0 || i < this.f37476g) {
            throw new IllegalArgumentException();
        }
        this.f37479l = i;
        this.f37482vf.get();
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public int getMaximumPoolSize() {
        return this.f37479l;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j == 0 && allowsCoreThreadTimeOut()) {
            throw new IllegalArgumentException("Core threads must have nonzero keep alive times");
        }
        this.f37484y = timeUnit.toNanos(j);
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public long getKeepAliveTime(TimeUnit timeUnit) {
        return timeUnit.convert(this.f37484y, TimeUnit.NANOSECONDS);
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public BlockingQueue<Runnable> getQueue() {
        return this.f37473a;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public boolean remove(Runnable runnable) {
        boolean zRemove = this.f37473a.remove(runnable);
        m38973a();
        return zRemove;
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public void purge() {
        BlockingQueue<Runnable> blockingQueue = this.f37473a;
        try {
            Iterator<Runnable> it = blockingQueue.iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                if ((next instanceof Future) && ((Future) next).isCancelled()) {
                    it.remove();
                }
            }
        } catch (ConcurrentModificationException unused) {
            for (Object obj : blockingQueue.toArray()) {
                if ((obj instanceof Future) && ((Future) obj).isCancelled()) {
                    blockingQueue.remove(obj);
                }
            }
        }
        m38973a();
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public int getPoolSize() {
        if (m38968t(this.f37482vf.get(), 1073741824)) {
            return 0;
        }
        return m38958a(this.f37482vf.get());
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public int getActiveCount() {
        return m38958a(this.f37482vf.get());
    }

    @Override // com.byazt.p691tz.InterfaceC10185vf
    public String toString() {
        String str;
        int i = this.f37482vf.get();
        if (m38960a(i, 0)) {
            str = "Running";
        } else {
            str = m38968t(i, 1610612736) ? "Terminated" : "Shutting down";
        }
        return getClass().getSimpleName() + DinamicConstant.DINAMIC_PREFIX_AT + Integer.toHexString(hashCode()) + "[" + str + ", runnable name = , core size = " + this.f37476g + ", max size = " + this.f37479l + ", worker count = " + m38958a(i) + ", queued tasks = " + this.f37473a.size() + "]";
    }

    /* JADX INFO: renamed from: vf */
    public void m38976vf(Runnable runnable, boolean z) {
        int i = this.f37482vf.get();
        int iM38959a = m38959a(runnable);
        if (m38960a(i, 536870912)) {
            do {
                Runnable runnablePoll = this.f37473a.poll();
                if (runnablePoll != null) {
                    if (m38972w(iM38959a) && (runnablePoll instanceof RunnableC8505t)) {
                        RunnableC8505t runnableC8505t = (RunnableC8505t) runnablePoll;
                        runnableC8505t.m38946a();
                        runnableC8505t.m38952vf(iM38959a);
                        runnableC8505t.m38953vf((C8507w) null);
                        runnablePoll.run();
                    } else {
                        m38974vf().execute(runnablePoll);
                        return;
                    }
                } else {
                    m38966t();
                    return;
                }
            } while (m38960a(i, 536870912));
            m38973a();
            return;
        }
        m38973a();
    }

    /* JADX INFO: renamed from: w */
    private boolean m38972w(int i) {
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return C7861dt.m34669t();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private int m38959a(Runnable runnable) {
        if (runnable instanceof RunnableC8505t) {
            return ((RunnableC8505t) runnable).m38948dt();
        }
        return 0;
    }
}
