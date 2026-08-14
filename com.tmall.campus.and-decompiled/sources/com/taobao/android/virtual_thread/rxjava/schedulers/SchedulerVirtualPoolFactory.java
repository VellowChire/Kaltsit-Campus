package com.taobao.android.virtual_thread.rxjava.schedulers;

import androidx.lifecycle.LifecycleKt$$ExternalSyntheticBackportWithForwarding0;
import com.taobao.android.virtual_thread.VirtualThreadFactory;
import com.taobao.android.virtual_thread.stub.StubExecutors;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class SchedulerVirtualPoolFactory {
    public static final boolean PURGE_ENABLED;
    static final String PURGE_ENABLED_KEY = "rx2.purge-enabled";
    public static final int PURGE_PERIOD_SECONDS;
    static final String PURGE_PERIOD_SECONDS_KEY = "rx2.purge-period-seconds";
    static final AtomicReference<ScheduledExecutorService> PURGE_THREAD = new AtomicReference<>();
    static final Map<ScheduledExecutorService, Object> POOLS = new ConcurrentHashMap();

    private SchedulerVirtualPoolFactory() {
        throw new IllegalStateException("No instances!");
    }

    static {
        int i;
        Properties properties = System.getProperties();
        boolean z = true;
        iIntValue = 1;
        int iIntValue = 1;
        if (properties.containsKey(PURGE_ENABLED_KEY)) {
            boolean z2 = Boolean.getBoolean(PURGE_ENABLED_KEY);
            if (z2 && properties.containsKey(PURGE_PERIOD_SECONDS_KEY)) {
                iIntValue = Integer.getInteger(PURGE_PERIOD_SECONDS_KEY, 1).intValue();
            }
            i = iIntValue;
            z = z2;
        } else {
            i = 1;
        }
        PURGE_ENABLED = z;
        PURGE_PERIOD_SECONDS = i;
        start();
    }

    public static void start() {
        while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = PURGE_THREAD;
            ScheduledExecutorService scheduledExecutorService = atomicReference.get();
            if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = StubExecutors.newScheduledThreadPool(1, new RxVirtualThreadFactory("RxSchedulerPurge"));
            if (LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m320m(atomicReference, scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                Runnable runnable = new Runnable() { // from class: com.taobao.android.virtual_thread.rxjava.schedulers.SchedulerVirtualPoolFactory.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            for (ScheduledExecutorService scheduledExecutorService2 : new ArrayList(SchedulerVirtualPoolFactory.POOLS.keySet())) {
                                if (scheduledExecutorService2.isShutdown()) {
                                    SchedulerVirtualPoolFactory.POOLS.remove(scheduledExecutorService2);
                                } else if (scheduledExecutorService2 instanceof ScheduledThreadPoolExecutor) {
                                    ((ScheduledThreadPoolExecutor) scheduledExecutorService2).purge();
                                }
                            }
                        } catch (Throwable th) {
                            RxJavaPlugins.onError(th);
                        }
                    }
                };
                int i = PURGE_PERIOD_SECONDS;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(runnable, i, i, TimeUnit.SECONDS);
                return;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }

    public static void shutdown() {
        PURGE_THREAD.get().shutdownNow();
        POOLS.clear();
    }

    public static ScheduledExecutorService create(VirtualThreadFactory virtualThreadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = StubExecutors.newScheduledThreadPool(1, virtualThreadFactory);
        POOLS.put(scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }
}
