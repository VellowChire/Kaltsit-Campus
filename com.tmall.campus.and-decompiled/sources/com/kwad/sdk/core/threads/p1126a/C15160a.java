package com.kwad.sdk.core.threads.p1126a;

import android.os.SystemClock;
import com.anythink.core.common.p120g.C4598c;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.kwad.sdk.core.threads.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15160a extends ScheduledThreadPoolExecutor implements InterfaceC15162c {
    public static volatile boolean aYQ = false;
    private final ConcurrentHashMap<Runnable, Long> aYR;
    private long aYS;
    private int aYT;

    public C15160a(int i, ThreadFactory threadFactory) {
        super(1, threadFactory);
        this.aYR = new ConcurrentHashMap<>();
        this.aYS = 0L;
        this.aYT = 0;
    }

    @Override // com.kwad.sdk.core.threads.p1126a.InterfaceC15162c
    /* JADX INFO: renamed from: Ou */
    public final long mo69240Ou() {
        return this.aYS;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (aYQ) {
            this.aYR.put(runnable, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        super.execute(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        if (aYQ && this.aYR.containsKey(runnable) && this.aYR.get(runnable) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.aYR.get(runnable).longValue();
            if (jElapsedRealtime >= 0 && jElapsedRealtime < C4598c.f12292a) {
                long j = this.aYS;
                int i = this.aYT;
                this.aYS = ((j * ((long) i)) + jElapsedRealtime) / ((long) (i + 1));
                this.aYT = i + 1;
            }
            this.aYR.remove(runnable);
        }
    }
}
