package com.meizu.cloud.pushsdk.p1182b.p1185c;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class ExecutorC16573b implements Executor {

    /* JADX INFO: renamed from: a */
    public final ThreadPoolExecutor f61570a;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.c.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static ExecutorC16573b f61571a = new ExecutorC16573b();
    }

    public ExecutorC16573b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C16574c().m72431a((Integer) 10).m72432a("message-pool-%d").m72433a());
        this.f61570a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorC16573b m72428a() {
        return a.f61571a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f61570a.execute(runnable);
    }
}
