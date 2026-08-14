package com.alibaba.android.schedule;

import android.os.SystemClock;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alibaba.ability.utils.MegaTrace;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.virtual_thread.face.ThreadNameFactory;
import com.taobao.android.virtual_thread.face.VExecutors;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaScheduler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0005\u001e\u001f !\"B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007J6\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0011\"\u0004\b\u0000\u0010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007J\u0014\u0010\u001b\u001a\u00020\u001c2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m86443d2 = {"Lcom/alibaba/android/schedule/MegaScheduler;", "", "name", "", "maxThread", "", "(Ljava/lang/String;I)V", "runningCnt", "taskQ", "Ljava/util/LinkedList;", "Lcom/alibaba/android/schedule/MegaScheduler$Task;", "threadCntUsed", "Ljava/util/concurrent/atomic/AtomicInteger;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "num", ProtocolConst.KEY_SUBMIT, "Ljava/util/concurrent/Future;", "runnable", "Ljava/lang/Runnable;", "delay", "", "unit", "Ljava/util/concurrent/TimeUnit;", "T", "callable", "Ljava/util/concurrent/Callable;", "submit2Q", "", "task", "CallableWrapper", "Companion", "DelayHandler", "Task", "TaskExecutor", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MegaScheduler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static DelayHandler sDelayHandler = new DelayHandler();
    public static ExecutorService sThreadPool;
    public final int maxThread;
    public final String name;
    public int runningCnt;
    public final LinkedList<Task<?>> taskQ;
    public final AtomicInteger threadCntUsed;

    public MegaScheduler(@NotNull String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.maxThread = i;
        this.threadCntUsed = new AtomicInteger();
        this.taskQ = new LinkedList<>();
    }

    /* JADX INFO: compiled from: MegaScheduler.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001c\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, m86443d2 = {"Lcom/alibaba/android/schedule/MegaScheduler$Companion;", "", "Ljava/util/concurrent/ExecutorService;", "getThreadPool", "()Ljava/util/concurrent/ExecutorService;", "", "MILLI_IN_NANO", "J", "", "POOL_NAME", "Ljava/lang/String;", "THREAD_ALIVE_TIME", "Lcom/alibaba/android/schedule/MegaScheduler$DelayHandler;", "sDelayHandler", "Lcom/alibaba/android/schedule/MegaScheduler$DelayHandler;", "getSDelayHandler$annotations", "()V", "sThreadPool", "Ljava/util/concurrent/ExecutorService;", "getSThreadPool$annotations", "<init>", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ExecutorService getThreadPool() {
            if (MegaScheduler.sThreadPool == null) {
                try {
                    MegaScheduler.sThreadPool = VExecutors.newCachedThreadPool(new ThreadNameFactory() { // from class: com.alibaba.android.schedule.MegaScheduler$Companion$getThreadPool$1$1
                        @Override // com.taobao.android.virtual_thread.face.ThreadNameFactory
                        @NotNull
                        public final String newThreadName() {
                            return "mega-pool";
                        }
                    });
                } catch (ClassNotFoundException | NoClassDefFoundError | NoSuchMethodError | NoSuchMethodException unused) {
                    MegaScheduler.sThreadPool = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 120L, TimeUnit.SECONDS, new SynchronousQueue(), new NamingThreadFactory("mega-pool", 0, 2, null));
                }
            }
            ExecutorService executorService = MegaScheduler.sThreadPool;
            Intrinsics.checkNotNull(executorService);
            return executorService;
        }
    }

    public static /* synthetic */ Future submit$default(MegaScheduler megaScheduler, Runnable runnable, long j, TimeUnit timeUnit, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        }
        return megaScheduler.submit(runnable, j, timeUnit);
    }

    @JvmOverloads
    @NotNull
    public final Future<Object> submit(@NotNull Runnable runnable, long delay, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(unit, "unit");
        try {
            MegaTrace megaTrace = MegaTrace.INSTANCE;
            megaTrace.beginSection("MegaScheduler#submit");
            Future<Object> futureSubmit = submit(new CallableWrapper(runnable, null), delay, unit);
            megaTrace.end();
            return futureSubmit;
        } catch (Throwable th) {
            MegaTrace.INSTANCE.end();
            throw th;
        }
    }

    /* JADX INFO: compiled from: MegaScheduler.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\tR\u0012\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/alibaba/android/schedule/MegaScheduler$CallableWrapper;", "T", "Ljava/util/concurrent/Callable;", "runnable", "Ljava/lang/Runnable;", "result", "(Ljava/lang/Runnable;Ljava/lang/Object;)V", "Ljava/lang/Object;", "call", "()Ljava/lang/Object;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class CallableWrapper<T> implements Callable<T> {
        public final T result;
        public final Runnable runnable;

        public CallableWrapper(@NotNull Runnable runnable, @Nullable T t) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.runnable = runnable;
            this.result = t;
        }

        @Override // java.util.concurrent.Callable
        @Nullable
        public T call() {
            this.runnable.run();
            return this.result;
        }
    }

    @JvmOverloads
    @NotNull
    public final <T> Future<T> submit(@NotNull Callable<T> callable, long delay, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Task<?> task = new Task<>(this, delay > 0 ? SystemClock.elapsedRealtimeNanos() + TimeUnit.NANOSECONDS.convert(delay, unit) : 0L, callable);
        sDelayHandler.submit(task);
        return task;
    }

    public final void submit2Q(Task<?> task) {
        synchronized (this.taskQ) {
            try {
                this.taskQ.addLast(task);
                int i = this.maxThread;
                int i2 = this.runningCnt;
                if (i2 >= 0 && i > i2) {
                    this.runningCnt = i2 + 1;
                    INSTANCE.getThreadPool().submit(new TaskExecutor(this));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean execute(int num) {
        synchronized (this.taskQ) {
            if (this.taskQ.isEmpty()) {
                this.runningCnt--;
                return false;
            }
            Task<?> taskRemoveFirst = this.taskQ.removeFirst();
            Intrinsics.checkNotNullExpressionValue(taskRemoveFirst, "taskQ.removeFirst()");
            Task<?> task = taskRemoveFirst;
            Unit unit = Unit.INSTANCE;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            int priority = threadCurrentThread.getPriority();
            threadCurrentThread.setName(this.name + '-' + num);
            task.run();
            threadCurrentThread.setName(name);
            threadCurrentThread.setPriority(priority);
            return true;
        }
    }

    /* JADX INFO: compiled from: MegaScheduler.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m86443d2 = {"Lcom/alibaba/android/schedule/MegaScheduler$TaskExecutor;", "Ljava/lang/Runnable;", "scheduler", "Lcom/alibaba/android/schedule/MegaScheduler;", "(Lcom/alibaba/android/schedule/MegaScheduler;)V", "run", "", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class TaskExecutor implements Runnable {
        public final MegaScheduler scheduler;

        public TaskExecutor(@NotNull MegaScheduler scheduler) {
            Intrinsics.checkNotNullParameter(scheduler, "scheduler");
            this.scheduler = scheduler;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (this.scheduler.execute(this.scheduler.threadCntUsed.incrementAndGet())) {
            }
        }
    }

    /* JADX INFO: compiled from: MegaScheduler.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00000\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J\u0017\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0096\u0002J\u000f\u0010\u001f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010 J\"\u0010\u001f\u001a\u0004\u0018\u00018\u00002\u0006\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#H\u0096\u0002¢\u0006\u0002\u0010$J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0006\u0010%\u001a\u00020&R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, m86443d2 = {"Lcom/alibaba/android/schedule/MegaScheduler$Task;", "T", "", "Ljava/util/concurrent/Future;", "megaScheduler", "Lcom/alibaba/android/schedule/MegaScheduler;", "exeTime", "", "callable", "Ljava/util/concurrent/Callable;", "(Lcom/alibaba/android/schedule/MegaScheduler;JLjava/util/concurrent/Callable;)V", "getExeTime", "()J", "isCancelled", "", "isDone", "lock", "Ljava/lang/Object;", "getMegaScheduler", "()Lcom/alibaba/android/schedule/MegaScheduler;", "result", "Ljava/lang/Object;", "thread", "Ljava/lang/Thread;", "throwable", "", EventBusEnum.ResultType.RESULT_CANCEL, "mayInterruptIfRunning", "compareTo", "", "other", "get", "()Ljava/lang/Object;", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "run", "", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Task<T> implements Comparable<Task<T>>, Future<T> {
        public final Callable<T> callable;
        public final long exeTime;
        public boolean isCancelled;
        public boolean isDone;
        public final Object lock;

        @NotNull
        public final MegaScheduler megaScheduler;
        public T result;
        public Thread thread;
        public Throwable throwable;

        public Task(@NotNull MegaScheduler megaScheduler, long j, @NotNull Callable<T> callable) {
            Intrinsics.checkNotNullParameter(megaScheduler, "megaScheduler");
            Intrinsics.checkNotNullParameter(callable, "callable");
            this.megaScheduler = megaScheduler;
            this.exeTime = j;
            this.callable = callable;
            this.lock = new Object();
        }

        @NotNull
        public final MegaScheduler getMegaScheduler() {
            return this.megaScheduler;
        }

        public final long getExeTime() {
            return this.exeTime;
        }

        public final void run() {
            Throwable th;
            T tCall;
            synchronized (this.lock) {
                if (this.isCancelled) {
                    return;
                }
                this.thread = Thread.currentThread();
                Unit unit = Unit.INSTANCE;
                try {
                    tCall = this.callable.call();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                    tCall = null;
                }
                synchronized (this.lock) {
                    this.throwable = th;
                    this.result = tCall;
                    this.thread = null;
                    this.isDone = true;
                    this.lock.notifyAll();
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }

        @Override // java.lang.Comparable
        public int compareTo(@NotNull Task<T> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (this.exeTime > other.exeTime ? 1 : (this.exeTime == other.exeTime ? 0 : -1));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean mayInterruptIfRunning) {
            Thread thread;
            synchronized (this.lock) {
                try {
                    if (this.isDone) {
                        return false;
                    }
                    this.isCancelled = true;
                    if (mayInterruptIfRunning && (thread = this.thread) != null) {
                        thread.interrupt();
                    }
                    this.isDone = true;
                    Unit unit = Unit.INSTANCE;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            boolean z;
            synchronized (this.lock) {
                z = this.isCancelled;
            }
            return z;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            boolean z;
            synchronized (this.lock) {
                z = this.isDone;
            }
            return z;
        }

        @Override // java.util.concurrent.Future
        @Nullable
        public T get() {
            return get(0L, null);
        }

        @Override // java.util.concurrent.Future
        @Nullable
        public T get(long timeout, @Nullable TimeUnit unit) {
            T t;
            synchronized (this.lock) {
                try {
                    if (!this.isDone) {
                        if (timeout <= 0) {
                            this.lock.wait();
                        } else {
                            if (unit == null) {
                                unit = TimeUnit.MILLISECONDS;
                            }
                            long jConvert = TimeUnit.NANOSECONDS.convert(timeout, unit);
                            ExecutorService executorService = MegaScheduler.sThreadPool;
                            this.lock.wait(jConvert / C11367C.MICROS_PER_SECOND, (int) (jConvert % C11367C.MICROS_PER_SECOND));
                            if (!this.isDone) {
                                throw new TimeoutException("MegaFutureGetTimeout");
                            }
                        }
                    }
                    if (this.throwable != null) {
                        throw new ExecutionException(this.throwable);
                    }
                    t = this.result;
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return t;
        }
    }

    /* JADX INFO: compiled from: MegaScheduler.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\r2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0005R\u0018\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/alibaba/android/schedule/MegaScheduler$DelayHandler;", "Ljava/lang/Runnable;", "()V", "delayQueue", "Ljava/util/PriorityQueue;", "Lcom/alibaba/android/schedule/MegaScheduler$Task;", "isRunning", "", "lock", "Ljava/lang/Object;", "task2AddQueue", "Ljava/util/LinkedList;", "run", "", ProtocolConst.KEY_SUBMIT, "task", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class DelayHandler implements Runnable {
        public boolean isRunning;
        public final Object lock = new Object();
        public LinkedList<Task<?>> task2AddQueue = new LinkedList<>();
        public final PriorityQueue<Task<?>> delayQueue = new PriorityQueue<>();

        public final void submit(@NotNull Task<?> task) {
            Intrinsics.checkNotNullParameter(task, "task");
            synchronized (this.lock) {
                try {
                    this.task2AddQueue.add(task);
                    if (this.isRunning) {
                        this.lock.notifyAll();
                    } else {
                        this.isRunning = true;
                        Thread thread = new Thread(this);
                        thread.setName("MegaScheduler");
                        thread.start();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Task<?> taskRemove;
            LinkedList<Task<?>> linkedList;
            while (true) {
                synchronized (this.lock) {
                    try {
                        taskRemove = null;
                        linkedList = !this.task2AddQueue.isEmpty() ? this.task2AddQueue : null;
                        this.task2AddQueue = new LinkedList<>();
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (linkedList != null) {
                    Iterator<T> it = linkedList.iterator();
                    while (it.hasNext()) {
                        this.delayQueue.add((Task) it.next());
                    }
                }
                if (this.delayQueue.isEmpty()) {
                    synchronized (this.lock) {
                        try {
                            if (this.task2AddQueue.isEmpty()) {
                                this.lock.wait();
                            }
                            Unit unit2 = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    long exeTime = this.delayQueue.peek().getExeTime() - SystemClock.elapsedRealtimeNanos();
                    if (exeTime > 0) {
                        synchronized (this.lock) {
                            try {
                                if (this.task2AddQueue.isEmpty()) {
                                    ExecutorService executorService = MegaScheduler.sThreadPool;
                                    this.lock.wait(exeTime / C11367C.MICROS_PER_SECOND, (int) (exeTime % C11367C.MICROS_PER_SECOND));
                                }
                                Unit unit3 = Unit.INSTANCE;
                            } finally {
                            }
                        }
                    } else {
                        taskRemove = this.delayQueue.remove();
                    }
                }
                if (taskRemove != null) {
                    taskRemove.getMegaScheduler().submit2Q(taskRemove);
                }
            }
        }
    }
}
