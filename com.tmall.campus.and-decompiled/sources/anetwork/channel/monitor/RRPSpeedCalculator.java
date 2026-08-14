package anetwork.channel.monitor;

import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class RRPSpeedCalculator {
    public static RRPSpeedCalculator instance;
    public final int BWE_WINDOW_MS = 5000;
    public final int BWE_WINDOW_S = 5;
    public Queue<C1221Rx> window = new LinkedList();
    public long totalReceiveBytes = 0;
    public long windowBytes = 0;
    public long windowTimeS = 5;
    public long startTimestamp = 0;

    public static RRPSpeedCalculator getInstance() {
        if (instance == null) {
            instance = new RRPSpeedCalculator();
        }
        return instance;
    }

    /* JADX INFO: renamed from: anetwork.channel.monitor.RRPSpeedCalculator$Rx */
    public class C1221Rx {
        public long bytes;
        public long tick;

        public C1221Rx(long j, long j2) {
            this.tick = j;
            this.bytes = j2;
        }
    }

    public synchronized void startTick() {
        if (this.startTimestamp == 0) {
            this.startTimestamp = System.currentTimeMillis();
        }
    }

    public void receive(final long j) {
        ThreadPoolExecutorFactory.submitCookieMonitor(new Runnable() { // from class: anetwork.channel.monitor.RRPSpeedCalculator.1
            @Override // java.lang.Runnable
            public void run() {
                RRPSpeedCalculator.this.dueToReceiveData(j);
            }
        });
    }

    public final synchronized void dueToReceiveData(long j) {
        try {
            this.totalReceiveBytes += j;
            this.windowBytes += j;
            long jCurrentTimeMillis = System.currentTimeMillis();
            cleanUpExpiredRx(jCurrentTimeMillis);
            this.window.offer(new C1221Rx(jCurrentTimeMillis, j));
            long j2 = this.startTimestamp;
            if (jCurrentTimeMillis - j2 < 5000) {
                this.windowTimeS = (jCurrentTimeMillis - j2) / 1000;
            } else {
                this.windowTimeS = 5L;
            }
        } catch (Throwable th) {
            ALog.m356e("anetwork.RRPSpeedCalculator", "[RUM] dueToReceiveData fail! error=" + th.toString(), null, new Object[0]);
        }
    }

    public synchronized long getBandwidth() {
        long j;
        try {
            cleanUpExpiredRx(System.currentTimeMillis());
            j = this.window.isEmpty() ? 0L : (long) (this.windowBytes / this.windowTimeS);
        } finally {
        }
        ALog.m356e("anetwork.RRPSpeedCalculator", "[RUM] getBandwidth ", null, "bandWidth", Long.valueOf(j));
        return j;
    }

    public final void cleanUpExpiredRx(long j) {
        while (!this.window.isEmpty() && j - this.window.peek().tick >= 5000) {
            this.windowBytes -= this.window.poll().bytes;
        }
    }
}
