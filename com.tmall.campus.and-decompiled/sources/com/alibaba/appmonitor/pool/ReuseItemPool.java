package com.alibaba.appmonitor.pool;

import com.alibaba.appmonitor.pool.Reusable;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class ReuseItemPool<T extends Reusable> {
    public static AtomicLong totalInvokeTimes = new AtomicLong(0);
    public static AtomicLong totalPollSuccessTimes = new AtomicLong(0);
    public final int MAX_ITEM_COUNT = 20;
    public AtomicLong invokeTimes = new AtomicLong(0);
    public AtomicLong pollSuccessTimes = new AtomicLong(0);
    public ConcurrentLinkedQueue<T> items = new ConcurrentLinkedQueue<>();
    public Set<Integer> hashCodes = new HashSet();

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
