package com.kwad.framework.filedownloader.p1068f;

import com.kwad.sdk.core.threads.C15164c;
import com.kwad.sdk.core.threads.p1126a.C15161b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.b */
/* JADX INFO: loaded from: classes5.dex */
public class C14290b {
    private static volatile ThreadPoolExecutor aDo;

    @Deprecated
    /* JADX INFO: renamed from: cj */
    public static ThreadPoolExecutor m65865cj(String str) {
        if (m65862Dv()) {
            return m65863Dw();
        }
        C15161b c15161b = new C15161b(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new SynchronousQueue(), new a(str));
        C15164c.m69248a(c15161b, "ksad-" + str);
        return c15161b;
    }

    /* JADX INFO: renamed from: Dv */
    private static boolean m65862Dv() {
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (interfaceC15530h != null) {
            return interfaceC15530h.mo70126Dv();
        }
        return false;
    }

    /* JADX INFO: renamed from: Dw */
    private static ThreadPoolExecutor m65863Dw() {
        if (aDo == null) {
            synchronized (C14290b.class) {
                try {
                    if (aDo == null) {
                        C15161b c15161b = new C15161b(5, 5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(""));
                        aDo = c15161b;
                        C15164c.m69248a(c15161b, "ksad-filedownload-default");
                    }
                } finally {
                }
            }
        }
        return aDo;
    }

    @Deprecated
    /* JADX INFO: renamed from: w */
    public static ThreadPoolExecutor m65866w(int i, String str) {
        if (m65862Dv()) {
            return m65863Dw();
        }
        return m65864a(i, new LinkedBlockingQueue(), str);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m65864a(int i, LinkedBlockingQueue<Runnable> linkedBlockingQueue, String str) {
        if (m65862Dv()) {
            return m65863Dw();
        }
        C15161b c15161b = new C15161b(i, i, 15L, TimeUnit.SECONDS, linkedBlockingQueue, new a(str));
        C15164c.m69248a(c15161b, "ksad-" + str);
        c15161b.allowCoreThreadTimeOut(true);
        return c15161b;
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.b$a */
    public static class a implements ThreadFactory {
        private static final AtomicInteger aDp = new AtomicInteger(1);
        private final String namePrefix;
        private final AtomicInteger threadNumber = new AtomicInteger(1);
        private final ThreadGroup group = Thread.currentThread().getThreadGroup();

        public a(String str) {
            this.namePrefix = C14294f.m65912cp(str);
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.group, runnable, "ksad-" + this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }
}
