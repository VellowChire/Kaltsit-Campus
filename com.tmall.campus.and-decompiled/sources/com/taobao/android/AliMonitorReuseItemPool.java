package com.taobao.android;

import com.taobao.android.AliMonitorReusable;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorReuseItemPool<T extends AliMonitorReusable> {
    private static long poolSize;
    private static AtomicLong totalInvokeTimes = new AtomicLong(0);
    private static AtomicLong totalPollSuccessTimes = new AtomicLong(0);
    private final int MAX_ITEM_COUNT = 20;
    private Integer objectSize = null;
    private AtomicLong invokeTimes = new AtomicLong(0);
    private AtomicLong pollSuccessTimes = new AtomicLong(0);
    private ConcurrentLinkedQueue<T> items = new ConcurrentLinkedQueue<>();
    private Set<Integer> hashCodes = new HashSet();

    public static void reset(long poolSize2) {
        poolSize = poolSize2;
        totalInvokeTimes = new AtomicLong(0L);
    }

    public T poll() {
        totalInvokeTimes.getAndIncrement();
        this.invokeTimes.getAndIncrement();
        T tPoll = this.items.poll();
        if (tPoll != null) {
            this.hashCodes.remove(Integer.valueOf(System.identityHashCode(tPoll)));
            this.pollSuccessTimes.getAndIncrement();
            totalPollSuccessTimes.getAndIncrement();
        }
        return tPoll;
    }

    public void offer(T t) {
        t.clean();
        if (this.items.size() < 20) {
            synchronized (this.hashCodes) {
                try {
                    int iIdentityHashCode = System.identityHashCode(t);
                    if (!this.hashCodes.contains(Integer.valueOf(iIdentityHashCode))) {
                        this.hashCodes.add(Integer.valueOf(iIdentityHashCode));
                        this.items.offer(t);
                    }
                } finally {
                }
            }
        }
    }
}
