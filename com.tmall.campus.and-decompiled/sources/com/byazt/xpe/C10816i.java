package com.byazt.xpe;

import com.byazt.p403ha.C8097dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10179a;
import com.byazt.xpe.InterfaceC10814a;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.xpe.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1005, 73})
public class C10816i {

    /* JADX INFO: renamed from: a */
    public static final int f49303a;

    /* JADX INFO: renamed from: dt */
    public static final PriorityBlockingQueue<Runnable> f49304dt;

    /* JADX INFO: renamed from: i */
    public static final PriorityBlockingQueue<Runnable> f49305i;

    /* JADX INFO: renamed from: t */
    public static final int f49306t;

    /* JADX INFO: renamed from: vf */
    public static final int f49307vf;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f49307vf = iAvailableProcessors;
        f49303a = (iAvailableProcessors / 2) + 1 < 4 ? 4 : (iAvailableProcessors / 2) + 1;
        f49306t = (iAvailableProcessors / 2) + 1 >= 4 ? (iAvailableProcessors / 2) + 1 : 4;
        f49304dt = new PriorityBlockingQueue<>();
        f49305i = new PriorityBlockingQueue<>();
    }

    /* JADX INFO: renamed from: vf */
    public static ThreadPoolExecutor m52869vf() {
        int i = f49303a;
        return new C8097dt(i, i, 1L, TimeUnit.SECONDS, f49304dt, new ThreadFactoryC10815dt(InterfaceC10814a.vf.NORMAL, "tt-api-thread-"));
    }

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m52867a() {
        int i = f49306t;
        return new C8097dt(i, i, 1L, TimeUnit.SECONDS, f49305i, new ThreadFactoryC10815dt(InterfaceC10814a.vf.NORMAL, "tt-default-thread-"));
    }

    /* JADX INFO: renamed from: t */
    public static ScheduledExecutorService m52868t() {
        return C10179a.m49672t(new ThreadFactoryC10815dt(InterfaceC10814a.vf.LOW, "tt-delay-thread-"));
    }
}
