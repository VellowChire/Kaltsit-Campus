package com.beizi.fusion;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.en */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6178en implements InterfaceC6251hb {

    /* JADX INFO: renamed from: a */
    private final int f23854a;

    /* JADX INFO: renamed from: b */
    private final int f23855b;

    /* JADX INFO: renamed from: c */
    private final ExecutorService f23856c;

    /* JADX INFO: renamed from: d */
    private final ExecutorService f23857d;

    /* JADX INFO: renamed from: e */
    private final ExecutorService f23858e;

    /* JADX INFO: renamed from: f */
    private final ExecutorService f23859f;

    /* JADX INFO: renamed from: g */
    private final ExecutorService f23860g;

    /* JADX INFO: renamed from: h */
    private final ExecutorService f23861h;

    /* JADX INFO: renamed from: i */
    private final ScheduledExecutorService f23862i;

    /* JADX INFO: renamed from: j */
    private final ScheduledExecutorService f23863j;

    public C6178en() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.f23854a = iAvailableProcessors;
        int iMax = Math.max((iAvailableProcessors / 2) + 1, 4);
        this.f23855b = iMax;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f23856c = new ThreadPoolExecutor(2, 8, 5L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC6151dn(5, "T_request"));
        this.f23857d = new ThreadPoolExecutor(2, 8, 5L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC6151dn(5, "T_basic"));
        this.f23861h = new ThreadPoolExecutor(2, iMax, 5L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC6151dn(5, "T_cache"));
        this.f23858e = Executors.newFixedThreadPool(2, new ThreadFactoryC6151dn(5, "T_init"));
        this.f23859f = new ThreadPoolExecutor(2, iMax, 5L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC6151dn(5, "T_local"));
        this.f23860g = new ThreadPoolExecutor(4, iMax, 5L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC6151dn(5, "T_analyse"));
        this.f23862i = Executors.newScheduledThreadPool(4, new ThreadFactoryC6151dn(5, "T_basic"));
        this.f23863j = Executors.newScheduledThreadPool(4, new ThreadFactoryC6151dn(5, "T_cache"));
    }

    @Override // com.beizi.fusion.InterfaceC6251hb
    /* JADX INFO: renamed from: a */
    public void mo21090a(Runnable runnable) {
        this.f23859f.execute(runnable);
    }

    @Override // com.beizi.fusion.InterfaceC6251hb
    /* JADX INFO: renamed from: b */
    public void mo21093b(Runnable runnable) {
        this.f23856c.execute(runnable);
    }

    @Override // com.beizi.fusion.InterfaceC6251hb
    /* JADX INFO: renamed from: c */
    public void mo21095c(Runnable runnable) {
        this.f23861h.execute(runnable);
    }

    @Override // com.beizi.fusion.InterfaceC6251hb
    /* JADX INFO: renamed from: d */
    public void mo21096d(Runnable runnable) {
        this.f23860g.execute(runnable);
    }

    @Override // com.beizi.fusion.InterfaceC6251hb
    /* JADX INFO: renamed from: e */
    public void mo21097e(Runnable runnable) {
        this.f23858e.execute(runnable);
    }

    @Override // com.beizi.fusion.InterfaceC6251hb
    /* JADX INFO: renamed from: f */
    public void mo21098f(Runnable runnable) {
        this.f23857d.execute(runnable);
    }

    @Override // com.beizi.fusion.InterfaceC6251hb
    /* JADX INFO: renamed from: a */
    public void mo21091a(Runnable runnable, long j, TimeUnit timeUnit) {
        this.f23862i.schedule(runnable, j, timeUnit);
    }

    /* JADX INFO: renamed from: b */
    public ScheduledExecutorService m21092b() {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC6151dn(5, "T_basic"));
    }

    /* JADX INFO: renamed from: c */
    public ScheduledExecutorService m21094c() {
        return this.f23862i;
    }

    /* JADX INFO: renamed from: a */
    public ScheduledExecutorService m21089a() {
        return this.f23863j;
    }
}
