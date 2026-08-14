package com.amap.api.col.p0933l;

import com.amap.api.col.p0933l.ThreadFactoryC4045iz;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.amap.api.col.3l.ja */
/* JADX INFO: compiled from: ThreadPool.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4047ja extends AbstractC4049jc {

    /* JADX INFO: renamed from: c */
    public static C4047ja f7490c = new C4047ja(new ThreadFactoryC4045iz.a().m5137a("amap-global-threadPool").m5139b());

    /* JADX INFO: renamed from: a */
    public static C4047ja m5149a() {
        return f7490c;
    }

    /* JADX INFO: renamed from: a */
    public static C4047ja m5150a(ThreadFactoryC4045iz threadFactoryC4045iz) {
        return new C4047ja(threadFactoryC4045iz);
    }

    public C4047ja(ThreadFactoryC4045iz threadFactoryC4045iz) {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(threadFactoryC4045iz.m5118a(), threadFactoryC4045iz.m5119b(), threadFactoryC4045iz.m5121d(), TimeUnit.SECONDS, threadFactoryC4045iz.m5120c(), threadFactoryC4045iz);
            this.f7492a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static synchronized C4047ja m5151b() {
        try {
            if (f7490c == null) {
                f7490c = new C4047ja(new ThreadFactoryC4045iz.a().m5139b());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7490c;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static C4047ja m5152c() {
        return new C4047ja(new ThreadFactoryC4045iz.a().m5139b());
    }
}
