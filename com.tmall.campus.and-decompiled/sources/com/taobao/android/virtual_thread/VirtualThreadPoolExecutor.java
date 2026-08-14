package com.taobao.android.virtual_thread;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class VirtualThreadPoolExecutor extends AbstractExecutorService {
    private static final int CAPACITY = 536870911;
    private static final int COUNT_BITS = 29;
    private static final boolean ONLY_ONE = true;
    private static final String TAG = "VThreadPool";
    private static final int V_RUNNING = -536870912;
    private static final int V_SHUTDOWN = 0;
    private static final int V_STOP = 536870912;
    private static final int V_TERMINATED = 1610612736;
    private static final int V_TIDYING = 1073741824;
    public static final VRejectedExecutionHandler defaultHandler = new AbortPolicy();
    private volatile boolean allowCoreThreadTimeOut;
    private long completedTaskCount;
    private volatile int corePoolSize;
    private final AtomicInteger ctl;
    private volatile VRejectedExecutionHandler handler;
    private final BlockingQueue<Worker> idleWorkers;
    private volatile long keepAliveTime;
    private int largestPoolSize;
    private final ReentrantLock mainLock;
    private volatile int maximumPoolSize;
    private final Condition termination;
    private volatile ThreadFactory threadFactory;
    private final BlockingQueue<Runnable> workQueue;
    private final AtomicInteger workerCount;
    private final HashSet<Worker> workers;

    public static class DiscardPolicy implements VRejectedExecutionHandler {
        @Override // com.taobao.android.virtual_thread.VRejectedExecutionHandler
        public void vRejectedExecution(Runnable runnable, ExecutorService executorService) {
        }
    }

    private static int ctlOf(int i, int i2) {
        return i | i2;
    }

    private static boolean isRunning(int i) {
        return i < 0;
    }

    private static boolean runStateAtLeast(int i, int i2) {
        return i >= i2;
    }

    private static boolean runStateLessThan(int i, int i2) {
        return i < i2;
    }

    private static int runStateOf(int i) {
        return i & V_RUNNING;
    }

    private static int workerCountOf(int i) {
        return i & CAPACITY;
    }

    public void afterExecute(Runnable runnable, Throwable th) {
    }

    public void beforeExecute(Thread thread, Runnable runnable) {
    }

    public void onShutdown() {
    }

    public void terminated() {
    }

    private boolean compareAndIncrementWorkerCount(int i) {
        return this.ctl.compareAndSet(i, i + 1);
    }

    private boolean compareAndDecrementWorkerCount(int i) {
        return this.ctl.compareAndSet(i, i - 1);
    }

    private void decrementWorkerCount() {
        while (!compareAndDecrementWorkerCount(this.ctl.get())) {
        }
    }

    public final class Worker extends AbstractQueuedSynchronizer implements Runnable {
        private static final long serialVersionUID = 6138294804551838833L;
        volatile long completedTasks;
        Runnable firstTask;
        VThread vThread;
        final Thread virtualThread;

        public Worker(Runnable runnable) {
            setState(-1);
            this.firstTask = runnable;
            Thread threadNewThread = VirtualThreadPoolExecutor.this.getThreadFactory().newThread(this);
            this.virtualThread = threadNewThread;
            this.vThread = createVirtual(threadNewThread);
        }

        public Worker(Runnable runnable, Worker worker) {
            setState(-1);
            this.firstTask = runnable;
            Thread thread = worker.virtualThread;
            this.virtualThread = thread;
            this.vThread = createVirtual(thread);
        }

        private VThread createVirtual(Thread thread) {
            if (thread == null) {
                return null;
            }
            return thread instanceof VirtualThread ? ((VirtualThread) thread).reVirtual(this) : new VThread(thread, this);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            VirtualThreadPoolExecutor.this.runWorker(this);
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public boolean isHeldExclusively() {
            return getState() != 0;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public boolean tryAcquire(int i) {
            if (!compareAndSetState(0, 1)) {
                return false;
            }
            setExclusiveOwnerThread(VThread.currentCarrierThread());
            return true;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public boolean tryRelease(int i) {
            setExclusiveOwnerThread(null);
            setState(0);
            return true;
        }

        public void lock() {
            acquire(1);
        }

        public boolean tryLock() {
            return tryAcquire(1);
        }

        public void unlock() {
            release(1);
        }

        public boolean isLocked() {
            return isHeldExclusively();
        }

        public void interruptIfStarted() {
            VThread vThread;
            if (getState() < 0 || (vThread = this.vThread) == null || vThread.isInterrupted()) {
                return;
            }
            try {
                vThread.interrupt();
            } catch (SecurityException unused) {
            }
        }
    }

    private void advanceRunState(int i) {
        int i2;
        do {
            i2 = this.ctl.get();
            if (runStateAtLeast(i2, i)) {
                return;
            }
        } while (!this.ctl.compareAndSet(i2, ctlOf(i, workerCountOf(i2))));
    }

    public final void tryTerminate() {
        while (true) {
            int i = this.ctl.get();
            if (isRunning(i) || runStateAtLeast(i, 1073741824)) {
                return;
            }
            if (runStateOf(i) == 0 && !this.workQueue.isEmpty()) {
                return;
            }
            if (workerCountOf(i) != 0) {
                interruptIdleWorkers(true);
                return;
            }
            ReentrantLock reentrantLock = this.mainLock;
            reentrantLock.lock();
            try {
                if (this.ctl.compareAndSet(i, ctlOf(1073741824, 0))) {
                    try {
                        terminated();
                        return;
                    } finally {
                        this.ctl.set(ctlOf(V_TERMINATED, 0));
                        this.termination.signalAll();
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    private void interruptWorkers() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            Iterator<Worker> it = this.workers.iterator();
            while (it.hasNext()) {
                it.next().interruptIfStarted();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    private void interruptIdleWorkers(boolean z) {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            for (Worker worker : this.workers) {
                VThread vThread = worker.vThread;
                if (!vThread.isInterrupted() && worker.tryLock()) {
                    try {
                        vThread.interrupt();
                    } catch (SecurityException unused) {
                    } catch (Throwable th) {
                        worker.unlock();
                        throw th;
                    }
                    worker.unlock();
                }
                if (z) {
                    break;
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    private Worker createWorker(Runnable runnable) {
        Worker workerPoll = this.idleWorkers.poll();
        if (workerPoll != null) {
            return new Worker(runnable, workerPoll);
        }
        return new Worker(runnable);
    }

    private void interruptIdleWorkers() {
        interruptIdleWorkers(false);
    }

    public final void reject(Runnable runnable) {
        this.handler.vRejectedExecution(runnable, this);
    }

    public final boolean isRunningOrShutdown(boolean z) {
        int iRunStateOf = runStateOf(this.ctl.get());
        return iRunStateOf == V_RUNNING || (iRunStateOf == 0 && z);
    }

    private List<Runnable> drainQueue() {
        BlockingQueue<Runnable> blockingQueue = this.workQueue;
        ArrayList arrayList = new ArrayList();
        blockingQueue.drainTo(arrayList);
        if (!blockingQueue.isEmpty()) {
            for (Runnable runnable : (Runnable[]) blockingQueue.toArray(new Runnable[0])) {
                if (blockingQueue.remove(runnable)) {
                    arrayList.add(runnable);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00a0, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean addWorker(Runnable runnable, boolean z) throws Throwable {
        Worker workerCreateWorker;
        boolean z2;
        loop0: while (true) {
            int i = this.ctl.get();
            int iRunStateOf = runStateOf(i);
            boolean z3 = false;
            if (iRunStateOf >= 0 && (iRunStateOf != 0 || runnable != null || this.workQueue.isEmpty())) {
                break;
            }
            do {
                int iWorkerCountOf = workerCountOf(i);
                if (iWorkerCountOf >= CAPACITY) {
                    break loop0;
                }
                if (iWorkerCountOf >= (z ? this.corePoolSize : this.maximumPoolSize)) {
                    break loop0;
                }
                if (!compareAndIncrementWorkerCount(i)) {
                    i = this.ctl.get();
                } else {
                    try {
                        workerCreateWorker = createWorker(runnable);
                        try {
                            VThread vThread = workerCreateWorker.vThread;
                            if (vThread != null) {
                                ReentrantLock reentrantLock = this.mainLock;
                                reentrantLock.lock();
                                try {
                                    int iRunStateOf2 = runStateOf(this.ctl.get());
                                    if (iRunStateOf2 >= 0 && (iRunStateOf2 != 0 || runnable != null)) {
                                        z2 = false;
                                    } else {
                                        if (vThread.isAlive()) {
                                            throw new IllegalThreadStateException();
                                        }
                                        this.workers.add(workerCreateWorker);
                                        int size = this.workers.size();
                                        if (size > this.largestPoolSize) {
                                            this.largestPoolSize = size;
                                        }
                                        z2 = true;
                                    }
                                    if (z2) {
                                        vThread.start();
                                        z3 = true;
                                    }
                                } finally {
                                    reentrantLock.unlock();
                                }
                            }
                            if (!z3) {
                                addWorkerFailed(workerCreateWorker);
                            }
                            return z3;
                        } catch (Throwable th) {
                            th = th;
                            addWorkerFailed(workerCreateWorker);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        workerCreateWorker = null;
                    }
                }
            } while (runStateOf(i) == iRunStateOf);
        }
    }

    private void addWorkerFailed(Worker worker) {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        if (worker != null) {
            try {
                this.workers.remove(worker);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        decrementWorkerCount();
        tryTerminate();
        reentrantLock.unlock();
    }

    private void processWorkerExit(@NonNull Worker worker, boolean z) throws Throwable {
        if (z) {
            decrementWorkerCount();
        }
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            this.completedTaskCount += worker.completedTasks;
            this.workers.remove(worker);
            reentrantLock.unlock();
            tryTerminate();
            int i = this.ctl.get();
            if (runStateLessThan(i, 536870912)) {
                if (!z) {
                    if (workerCountOf(i) >= (!this.workQueue.isEmpty() ? 1 : 0)) {
                        return;
                    }
                }
                addWorker(null, false);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        r6.idleWorkers.add(r7);
        decrementWorkerCount();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r6.idleWorkers.add(r7);
        decrementWorkerCount();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Runnable getTask(@NonNull Worker worker) {
        Runnable runnablePoll;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                int i = this.ctl.get();
                int iRunStateOf = runStateOf(i);
                if (iRunStateOf >= 0 && (iRunStateOf >= 536870912 || this.workQueue.isEmpty())) {
                    break loop0;
                }
                int iWorkerCountOf = workerCountOf(i);
                if ((iWorkerCountOf > this.maximumPoolSize || z) && (iWorkerCountOf > 1 || this.workQueue.isEmpty())) {
                    break loop0;
                }
                try {
                    if (this.workQueue.isEmpty()) {
                        runnablePoll = this.workQueue.poll();
                    } else {
                        runnablePoll = this.workQueue.poll(this.keepAliveTime, TimeUnit.NANOSECONDS);
                    }
                    if (runnablePoll != null) {
                        return runnablePoll;
                    }
                    z = true;
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Thread, java.lang.Throwable] */
    public final void runWorker(@NonNull Worker worker) throws Throwable {
        ?? CurrentCarrierThread = VThread.currentCarrierThread();
        Runnable task = worker.firstTask;
        worker.firstTask = null;
        worker.unlock();
        while (true) {
            if (task == null) {
                try {
                    task = getTask(worker);
                    if (task == null) {
                        processWorkerExit(worker, false);
                        return;
                    }
                } catch (Throwable th) {
                    processWorkerExit(worker, true);
                    throw th;
                }
            }
            worker.lock();
            if ((runStateAtLeast(this.ctl.get(), 536870912) || (Thread.interrupted() && runStateAtLeast(this.ctl.get(), 536870912))) && !CurrentCarrierThread.isInterrupted()) {
                CurrentCarrierThread.interrupt();
            }
            try {
                try {
                    beforeExecute(VThread.currentVirtualThread(), task);
                    try {
                        task.run();
                        afterExecute(task, null);
                        task = null;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Throwable th2) {
                        throw new Error(th2);
                    }
                } catch (Throwable th3) {
                    afterExecute(task, CurrentCarrierThread);
                    throw th3;
                }
            } finally {
                worker.completedTasks++;
                worker.unlock();
            }
        }
    }

    public VirtualThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        this(i, i2, j, timeUnit, blockingQueue, VirtualExecutors.defaultThreadFactory(), defaultHandler);
    }

    public VirtualThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        this(i, i2, j, timeUnit, blockingQueue, threadFactory, defaultHandler);
    }

    public VirtualThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, VRejectedExecutionHandler vRejectedExecutionHandler) {
        this(i, i2, j, timeUnit, blockingQueue, VirtualExecutors.defaultThreadFactory(), vRejectedExecutionHandler);
    }

    public VirtualThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, VRejectedExecutionHandler vRejectedExecutionHandler) {
        this.ctl = new AtomicInteger(ctlOf(V_RUNNING, 0));
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mainLock = reentrantLock;
        this.workers = new HashSet<>();
        this.idleWorkers = new LinkedBlockingQueue();
        this.workerCount = new AtomicInteger(0);
        this.termination = reentrantLock.newCondition();
        if (i < 0 || i2 <= 0 || i2 < i || j < 0) {
            throw new IllegalArgumentException();
        }
        if (blockingQueue == null || threadFactory == null || vRejectedExecutionHandler == null) {
            throw null;
        }
        this.corePoolSize = i;
        this.maximumPoolSize = i2;
        this.workQueue = blockingQueue;
        this.keepAliveTime = timeUnit.toNanos(j);
        this.threadFactory = threadFactory;
        this.handler = vRejectedExecutionHandler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) throws Throwable {
        runnable.getClass();
        int i = this.ctl.get();
        if (workerCountOf(i) < this.corePoolSize) {
            if (addWorker(runnable, true)) {
                return;
            } else {
                i = this.ctl.get();
            }
        }
        if (isRunning(i) && this.workQueue.offer(runnable)) {
            int i2 = this.ctl.get();
            int iWorkerCountOf = workerCountOf(i2);
            if (!isRunning(i2) && remove(runnable)) {
                reject(runnable);
                return;
            } else {
                if (iWorkerCountOf == 0) {
                    addWorker(null, false);
                    return;
                }
                return;
            }
        }
        if (addWorker(runnable, false)) {
            return;
        }
        reject(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            advanceRunState(0);
            interruptIdleWorkers();
            onShutdown();
            reentrantLock.unlock();
            tryTerminate();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            advanceRunState(536870912);
            interruptWorkers();
            List<Runnable> listDrainQueue = drainQueue();
            reentrantLock.unlock();
            tryTerminate();
            return listDrainQueue;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return !isRunning(this.ctl.get());
    }

    public boolean isTerminating() {
        int i = this.ctl.get();
        return !isRunning(i) && runStateLessThan(i, V_TERMINATED);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return runStateAtLeast(this.ctl.get(), V_TERMINATED);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        while (!runStateAtLeast(this.ctl.get(), V_TERMINATED)) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.termination.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        return true;
    }

    public void finalize() throws Throwable {
        if (!isShutdown()) {
            shutdown();
        }
        super.finalize();
    }

    public void setThreadFactory(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.threadFactory = threadFactory;
    }

    public ThreadFactory getThreadFactory() {
        return this.threadFactory;
    }

    public void setRejectedExecutionHandler(VRejectedExecutionHandler vRejectedExecutionHandler) {
        vRejectedExecutionHandler.getClass();
        this.handler = vRejectedExecutionHandler;
    }

    public VRejectedExecutionHandler getRejectedExecutionHandler() {
        return this.handler;
    }

    public void setCorePoolSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int i2 = i - this.corePoolSize;
        this.corePoolSize = i;
        if (workerCountOf(this.ctl.get()) > i) {
            interruptIdleWorkers();
            return;
        }
        if (i2 <= 0) {
            return;
        }
        int iMin = Math.min(i2, this.workQueue.size());
        while (true) {
            int i3 = iMin - 1;
            if (iMin <= 0 || !addWorker(null, true) || this.workQueue.isEmpty()) {
                return;
            } else {
                iMin = i3;
            }
        }
    }

    public int getCorePoolSize() {
        return this.corePoolSize;
    }

    public boolean prestartCoreThread() {
        return workerCountOf(this.ctl.get()) < this.corePoolSize && addWorker(null, true);
    }

    public void ensurePrestart() throws Throwable {
        int iWorkerCountOf = workerCountOf(this.ctl.get());
        if (iWorkerCountOf < this.corePoolSize) {
            addWorker(null, true);
        } else if (iWorkerCountOf == 0) {
            addWorker(null, false);
        }
    }

    public int prestartAllCoreThreads() {
        int i = 0;
        while (addWorker(null, true)) {
            i++;
        }
        return i;
    }

    public boolean allowsCoreThreadTimeOut() {
        return this.allowCoreThreadTimeOut;
    }

    @Deprecated
    public void allowCoreThreadTimeOut(boolean z) {
        if (z && this.keepAliveTime <= 0) {
            throw new IllegalArgumentException("Core threads must have nonzero keep alive times");
        }
        if (z != this.allowCoreThreadTimeOut) {
            this.allowCoreThreadTimeOut = z;
        }
    }

    public void setMaximumPoolSize(int i) {
        if (i <= 0 || i < this.corePoolSize) {
            throw new IllegalArgumentException();
        }
        this.maximumPoolSize = i;
        if (workerCountOf(this.ctl.get()) > i) {
            interruptIdleWorkers();
        }
    }

    public int getMaximumPoolSize() {
        return this.maximumPoolSize;
    }

    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j == 0 && allowsCoreThreadTimeOut()) {
            throw new IllegalArgumentException("Core threads must have nonzero keep alive times");
        }
        this.keepAliveTime = timeUnit.toNanos(j);
    }

    public long getKeepAliveTime(TimeUnit timeUnit) {
        return timeUnit.convert(this.keepAliveTime, TimeUnit.NANOSECONDS);
    }

    public BlockingQueue<Runnable> getQueue() {
        return this.workQueue;
    }

    public boolean remove(Runnable runnable) {
        boolean zRemove = this.workQueue.remove(runnable);
        tryTerminate();
        return zRemove;
    }

    public void purge() {
        BlockingQueue<Runnable> blockingQueue = this.workQueue;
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
        tryTerminate();
    }

    public int getPoolSize() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            return runStateAtLeast(this.ctl.get(), 1073741824) ? 0 : this.workers.size();
        } finally {
            reentrantLock.unlock();
        }
    }

    public int getActiveCount() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            Iterator<Worker> it = this.workers.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next().isLocked()) {
                    i++;
                }
            }
            return i;
        } finally {
            reentrantLock.unlock();
        }
    }

    public int getLargestPoolSize() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            return this.largestPoolSize;
        } finally {
            reentrantLock.unlock();
        }
    }

    public long getTaskCount() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            long j = this.completedTaskCount;
            for (Worker worker : this.workers) {
                j += worker.completedTasks;
                if (worker.isLocked()) {
                    j++;
                }
            }
            long size = j + ((long) this.workQueue.size());
            reentrantLock.unlock();
            return size;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public long getCompletedTaskCount() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            long j = this.completedTaskCount;
            Iterator<Worker> it = this.workers.iterator();
            while (it.hasNext()) {
                j += it.next().completedTasks;
            }
            return j;
        } finally {
            reentrantLock.unlock();
        }
    }

    public String toString() {
        ReentrantLock reentrantLock = this.mainLock;
        reentrantLock.lock();
        try {
            long j = this.completedTaskCount;
            int size = this.workers.size();
            int i = 0;
            for (Worker worker : this.workers) {
                j += worker.completedTasks;
                if (worker.isLocked()) {
                    i++;
                }
            }
            reentrantLock.unlock();
            int i2 = this.ctl.get();
            return super.toString() + "[" + (runStateLessThan(i2, 0) ? "Running" : runStateAtLeast(i2, V_TERMINATED) ? "Terminated" : "Shutting down") + ", pool size = " + size + ", active threads = " + i + ", queued tasks = " + this.workQueue.size() + ", completed tasks = " + j + "]";
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static class CallerRunsPolicy implements VRejectedExecutionHandler {
        @Override // com.taobao.android.virtual_thread.VRejectedExecutionHandler
        public void vRejectedExecution(Runnable runnable, ExecutorService executorService) {
            if (executorService.isShutdown()) {
                return;
            }
            runnable.run();
        }
    }

    public static class AbortPolicy implements VRejectedExecutionHandler {
        @Override // com.taobao.android.virtual_thread.VRejectedExecutionHandler
        public void vRejectedExecution(Runnable runnable, ExecutorService executorService) {
            throw new RejectedExecutionException("Task " + runnable.toString() + " rejected from " + executorService.toString());
        }
    }

    public static class DiscardOldestPolicy implements VRejectedExecutionHandler {
        @Override // com.taobao.android.virtual_thread.VRejectedExecutionHandler
        public void vRejectedExecution(Runnable runnable, ExecutorService executorService) {
            if (executorService.isShutdown()) {
                return;
            }
            if (executorService instanceof VirtualThreadPoolExecutor) {
                ((VirtualThreadPoolExecutor) executorService).getQueue().poll();
            }
            executorService.execute(runnable);
        }
    }
}
