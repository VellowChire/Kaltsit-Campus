package com.byazt.p592pr;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10179a;
import com.byazt.p691tz.ThreadFactoryC10187y;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.pr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 497, 63})
public class C9509a {

    /* JADX INFO: renamed from: a */
    public C9518y f42522a;

    /* JADX INFO: renamed from: dt */
    public int f42523dt;

    /* JADX INFO: renamed from: vf */
    public ScheduledExecutorService f42525vf = null;

    /* JADX INFO: renamed from: t */
    public long f42524t = 0;

    public C9509a(C9518y c9518y, int i) {
        this.f42522a = c9518y;
        this.f42523dt = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m45478vf(long j) {
        this.f42524t = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m45477vf(int i) {
        ScheduledExecutorService scheduledExecutorServiceM49674vf = C10179a.m49674vf(1, new ThreadFactoryC10187y("/CrashMonitor"));
        this.f42525vf = scheduledExecutorServiceM49674vf;
        scheduledExecutorServiceM49674vf.scheduleAtFixedRate(new Runnable() { // from class: com.byazt.pr.a.1
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (System.currentTimeMillis() - C9509a.this.f42524t > C9509a.this.f42523dt) {
                    C9509a.this.f42525vf.shutdown();
                    if (C9509a.this.f42522a != null) {
                        C9509a.this.f42522a.m45553a(0, "自动检测卡死");
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: vf */
    public void m45476vf() {
        ScheduledExecutorService scheduledExecutorService = this.f42525vf;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m45475a() {
        ScheduledExecutorService scheduledExecutorService = this.f42525vf;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }
}
