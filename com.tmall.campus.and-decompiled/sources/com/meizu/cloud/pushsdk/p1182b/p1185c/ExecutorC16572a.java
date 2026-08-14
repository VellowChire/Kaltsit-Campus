package com.meizu.cloud.pushsdk.p1182b.p1185c;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.c.a */
/* JADX INFO: loaded from: classes5.dex */
public class ExecutorC16572a implements Executor {

    /* JADX INFO: renamed from: a */
    public final ThreadPoolExecutor f61568a;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.c.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static ExecutorC16572a f61569a = new ExecutorC16572a();
    }

    public ExecutorC16572a() {
        this.f61568a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new C16574c().m72432a("io-pool-%d").m72433a());
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorC16572a m72426a() {
        return a.f61569a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f61568a.execute(runnable);
    }
}
