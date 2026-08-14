package com.taobao.android.virtual_thread;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.Thread;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class VThread implements Runnable {
    public static final int MAX_PRIORITY = 10;
    public static final int MIN_PRIORITY = 1;
    public static final int NORM_PRIORITY = 5;
    private static final String TAG = "VThread";
    public static boolean sSupportThreadLocal = false;
    private static int sThreadInitNumber;
    private volatile Thread carrier;
    private int priority;
    private Runnable target;
    private long tid;
    private final Thread virtualThread;
    public static final CarrierCachedPool sSharedPool = CarrierCachedPoolImpl.instance();
    private static final ConcurrentHashMap<Thread, VThread> sThreadVThreadMap = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Thread, VThread> sVirtualThreadVThreadMap = new ConcurrentHashMap<>();
    private static long sThreadSeqNumber = 1152921504606846976L;
    private final Object lock = new Object();
    private boolean daemon = false;
    private volatile int threadStatus = 0;

    public interface VState {
        public static final int V_NEW = 0;
        public static final int V_RUNNABLE = 1;
        public static final int V_RUNNING = 2;
        public static final int V_TERMINATED = 3;
    }

    @NonNull
    public static Thread currentCarrierThread() {
        return Thread.currentThread();
    }

    @NonNull
    @Keep
    public static Thread currentVirtualThread() {
        Thread threadCurrentCarrierThread = currentCarrierThread();
        VThread vThreadCurrentVThreadByCarrier = currentVThreadByCarrier(threadCurrentCarrierThread);
        return vThreadCurrentVThreadByCarrier != null ? vThreadCurrentVThreadByCarrier.getVirtualThread() : threadCurrentCarrierThread;
    }

    private static synchronized int nextThreadNum() {
        int i;
        i = sThreadInitNumber;
        sThreadInitNumber = i + 1;
        return i;
    }

    private static synchronized long nextThreadID() {
        long j;
        j = sThreadSeqNumber + 1;
        sThreadSeqNumber = j;
        return j;
    }

    public static VThread currentVThreadByCarrier() {
        return currentVThreadByCarrier(currentCarrierThread());
    }

    private static VThread currentVThreadByCarrier(Thread thread) {
        return sThreadVThreadMap.get(thread);
    }

    private static VThread currentVThreadByVirtualThread(Thread thread) {
        return sVirtualThreadVThreadMap.get(thread);
    }

    private void init(Thread thread, Runnable runnable) {
        if (thread == null) {
            throw new NullPointerException("virtualThread cannot be null");
        }
        this.target = runnable;
        this.tid = nextThreadID();
    }

    public VThread(Runnable runnable) {
        VirtualThread virtualThread = new VirtualThread(this);
        this.virtualThread = virtualThread;
        init(virtualThread, runnable);
    }

    public VThread(Thread thread) {
        this.virtualThread = thread;
        init(thread, thread);
    }

    public VThread(String str) {
        VirtualThread virtualThread = new VirtualThread(str);
        this.virtualThread = virtualThread;
        init(virtualThread, virtualThread);
    }

    public VThread(Thread thread, Runnable runnable) {
        this.virtualThread = thread;
        init(thread, runnable);
    }

    public VThread(Runnable runnable, String str) {
        VirtualThread virtualThread = new VirtualThread(this, str);
        this.virtualThread = virtualThread;
        init(virtualThread, runnable);
    }

    public final void start() {
        synchronized (this.lock) {
            if (this.threadStatus != 0) {
                throw new IllegalThreadStateException();
            }
            this.threadStatus = 1;
        }
        sSharedPool.execute(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentCarrierThread = currentCarrierThread();
        attachCarrier(threadCurrentCarrierThread);
        try {
            Runnable runnable = this.target;
            if (runnable != null) {
                runnable.run();
            }
        } finally {
            try {
            } catch (Throwable th) {
            }
        }
        detachCarrier(threadCurrentCarrierThread);
    }

    public final boolean isAlive() {
        return (this.threadStatus == 0 || this.threadStatus == 3) ? false : true;
    }

    public final void setPriority(int i) {
        if (i > 10 || i < 1) {
            throw new IllegalArgumentException();
        }
        this.priority = i;
        if (this.threadStatus != 0) {
            synchronized (this.lock) {
                try {
                    if (this.threadStatus != 0 && this.carrier != null) {
                        this.carrier.setPriority(i);
                    }
                } finally {
                }
            }
        }
    }

    public final int getPriority() {
        return this.priority;
    }

    public final void setName(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        this.virtualThread.setName(str);
        if (this.threadStatus != 0) {
            synchronized (this.lock) {
                try {
                    if (this.threadStatus != 0 && this.carrier != null) {
                        this.carrier.setName(str);
                    }
                } finally {
                }
            }
        }
    }

    public final String getName() {
        return this.virtualThread.getName();
    }

    @Deprecated
    public final void setDaemon(boolean z) {
        if (isAlive()) {
            throw new IllegalThreadStateException();
        }
        this.daemon = z;
    }

    @Deprecated
    public final boolean isDaemon() {
        return this.daemon;
    }

    @Deprecated
    public final void join() throws InterruptedException {
        join(0L);
    }

    @Deprecated
    public final void join(long j) throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j < 0) {
            throw new IllegalArgumentException("timeout value is negative");
        }
        synchronized (this.lock) {
            try {
                if (j == 0) {
                    while (isAlive()) {
                        this.lock.wait(10L);
                    }
                } else {
                    long jCurrentTimeMillis2 = 0;
                    while (isAlive()) {
                        long j2 = j - jCurrentTimeMillis2;
                        if (j2 > 0) {
                            this.lock.wait(j2);
                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        }
                    }
                }
            } finally {
            }
        }
    }

    public Thread getVirtualThread() {
        return this.virtualThread;
    }

    public Thread getCarrier() {
        return this.carrier;
    }

    public long getId() {
        return this.tid;
    }

    public int getVState() {
        return this.threadStatus;
    }

    public Thread.State getState() {
        if (this.carrier != null) {
            synchronized (this.lock) {
                try {
                    if (this.carrier != null) {
                        return this.carrier.getState();
                    }
                } finally {
                }
            }
        }
        int i = this.threadStatus;
        if (i == 0) {
            return Thread.State.NEW;
        }
        if (i == 1 || i == 2) {
            return Thread.State.RUNNABLE;
        }
        if (i == 3) {
            return Thread.State.TERMINATED;
        }
        return Thread.State.TERMINATED;
    }

    private void attachCarrier(Thread thread) {
        thread.setName(this.virtualThread.getName());
        synchronized (this.lock) {
            this.carrier = thread;
            this.carrier.setContextClassLoader(this.virtualThread.getContextClassLoader());
            this.carrier.setUncaughtExceptionHandler(this.virtualThread.getUncaughtExceptionHandler());
            this.threadStatus = 2;
        }
        sThreadVThreadMap.put(thread, this);
        synchronized (this.virtualThread) {
            sVirtualThreadVThreadMap.put(this.virtualThread, this);
        }
        if (sSupportThreadLocal) {
            ThreadLocalManager.preVirtualThreadRun(this.virtualThread, thread);
        } else {
            LooperThreadLocalManager.preVirtualThreadRun(this.virtualThread);
        }
    }

    private void detachCarrier(Thread thread) {
        if (sSupportThreadLocal) {
            ThreadLocalManager.postVirtualThreadRun(this.virtualThread, thread);
        } else {
            LooperThreadLocalManager.postVirtualThreadRun(this.virtualThread);
        }
        synchronized (this.virtualThread) {
            try {
                ConcurrentHashMap<Thread, VThread> concurrentHashMap = sVirtualThreadVThreadMap;
                if (concurrentHashMap.get(this.virtualThread) == this) {
                    concurrentHashMap.remove(this.virtualThread);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sThreadVThreadMap.remove(thread);
        synchronized (this.lock) {
            this.virtualThread.setContextClassLoader(this.carrier.getContextClassLoader());
            this.virtualThread.setUncaughtExceptionHandler(this.carrier.getUncaughtExceptionHandler());
            this.carrier.setContextClassLoader(getClass().getClassLoader());
            this.carrier.setUncaughtExceptionHandler(null);
            this.threadStatus = 3;
            this.carrier = null;
            this.lock.notifyAll();
        }
    }

    public boolean isInterrupted() {
        if (this.carrier == null) {
            return false;
        }
        synchronized (this.lock) {
            try {
                if (this.carrier == null) {
                    return false;
                }
                return this.carrier.isInterrupted();
            } finally {
            }
        }
    }

    public static boolean interrupted() {
        return Thread.interrupted();
    }

    @Nullable
    public Thread.UncaughtExceptionHandler getUncaughtExceptionHandler() {
        if (this.carrier != null) {
            synchronized (this.lock) {
                try {
                    if (this.carrier != null) {
                        return this.carrier.getUncaughtExceptionHandler();
                    }
                } finally {
                }
            }
        }
        return this.virtualThread.getUncaughtExceptionHandler();
    }

    public void setUncaughtExceptionHandler(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (this.carrier != null) {
            synchronized (this.lock) {
                try {
                    if (this.carrier != null) {
                        this.carrier.setUncaughtExceptionHandler(uncaughtExceptionHandler);
                    }
                } finally {
                }
            }
        }
    }

    public void setContextClassLoader(ClassLoader classLoader) {
        if (this.carrier != null) {
            synchronized (this.lock) {
                try {
                    if (this.carrier != null) {
                        this.carrier.setContextClassLoader(classLoader);
                    }
                } finally {
                }
            }
        }
    }

    @Deprecated
    public void interrupt() {
        if (this.carrier != null) {
            synchronized (this.lock) {
                try {
                    if (this.carrier != null) {
                        this.carrier.interrupt();
                    }
                } finally {
                }
            }
        }
    }

    public StackTraceElement[] getStackTrace() {
        Thread thread = this.carrier;
        if (thread != null) {
            return thread.getStackTrace();
        }
        return new StackTraceElement[0];
    }

    public String toString() {
        return "VThread[" + getName() + SymbolExpUtil.SYMBOL_COMMA + getPriority() + SymbolExpUtil.SYMBOL_COMMA + this.threadStatus + "]";
    }
}
