package com.amap.api.col.p094s;

import com.amap.api.col.p094s.ThreadFactoryC4241er;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.amap.api.col.s.es */
/* JADX INFO: compiled from: ThreadPool.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4242es extends AbstractC4244eu {

    /* JADX INFO: renamed from: c */
    public static C4242es f8970c = new C4242es(new ThreadFactoryC4241er.a().m6578a("amap-global-threadPool").m6579a());

    /* JADX INFO: renamed from: a */
    public static C4242es m6581a() {
        return f8970c;
    }

    public C4242es(ThreadFactoryC4241er threadFactoryC4241er) {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(threadFactoryC4241er.m6561a(), threadFactoryC4241er.m6562b(), threadFactoryC4241er.m6564d(), TimeUnit.SECONDS, threadFactoryC4241er.m6563c(), threadFactoryC4241er);
            this.f8972a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            C4198da.m6321c(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }
}
