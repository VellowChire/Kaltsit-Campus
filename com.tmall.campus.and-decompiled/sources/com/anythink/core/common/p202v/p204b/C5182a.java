package com.anythink.core.common.p202v.p204b;

import com.anythink.core.common.p115b.C4541e;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.v.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5182a {

    /* JADX INFO: renamed from: a */
    private static final String f17590a = "a";

    /* JADX INFO: renamed from: b */
    private static C5182a f17591b;

    /* JADX INFO: renamed from: c */
    private C5183b f17592c;

    /* JADX INFO: renamed from: a */
    public static C5182a m14379a() {
        if (f17591b == null) {
            synchronized (C5185d.class) {
                try {
                    if (f17591b == null) {
                        f17591b = new C5182a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17591b;
    }

    public C5182a() {
        int iM7973a = C4541e.m7973a();
        this.f17592c = new C5183b(iM7973a, iM7973a, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(200), new ThreadFactory() { // from class: com.anythink.core.common.v.b.a.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "anythink_l_t_p");
                thread.setDaemon(true);
                return thread;
            }
        }, new ThreadPoolExecutor.CallerRunsPolicy());
    }

    /* JADX INFO: renamed from: a */
    public final void m14381a(Runnable runnable) {
        C5183b c5183b = this.f17592c;
        if (c5183b != null) {
            try {
                c5183b.execute(runnable);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14382b() {
        if (this.f17592c != null) {
            int iM7973a = C4541e.m7973a();
            this.f17592c.setCorePoolSize(iM7973a);
            this.f17592c.setMaximumPoolSize(iM7973a);
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m14380c() {
        return C4541e.m7973a();
    }
}
