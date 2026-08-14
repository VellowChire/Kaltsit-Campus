package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.InterfaceC14332x;
import com.kwad.framework.filedownloader.message.C14309e;
import com.kwad.framework.filedownloader.p1068f.C14290b;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.q */
/* JADX INFO: loaded from: classes5.dex */
final class C14316q {
    private final b aAd = new b();

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.q$a */
    public static class a {
        private static final C14316q aAe = new C14316q();

        static {
            C14309e.m65976CR().m65977a(new C14258aa());
        }
    }

    /* JADX INFO: renamed from: BE */
    public static C14316q m66008BE() {
        return a.aAe;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66009a(InterfaceC14332x.b bVar) {
        this.aAd.m66013c(bVar);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m66010b(InterfaceC14332x.b bVar) {
        this.aAd.m66012b(bVar);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.q$b */
    public static class b {
        private ThreadPoolExecutor aAf;
        private LinkedBlockingQueue<Runnable> aAg;

        public b() {
            init();
        }

        /* JADX INFO: renamed from: c */
        public final void m66013c(InterfaceC14332x.b bVar) {
            this.aAf.execute(new c(bVar));
        }

        /* JADX INFO: renamed from: b */
        public final void m66012b(InterfaceC14332x.b bVar) {
            this.aAg.remove(bVar);
        }

        private void init() {
            LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue<>();
            this.aAg = linkedBlockingQueue;
            this.aAf = C14290b.m65864a(3, linkedBlockingQueue, "LauncherTask");
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.q$c */
    public static class c implements Runnable {
        private final InterfaceC14332x.b aAh;
        private boolean aAi = false;

        public c(InterfaceC14332x.b bVar) {
            this.aAh = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.aAi) {
                return;
            }
            this.aAh.start();
        }

        public final boolean equals(Object obj) {
            return super.equals(obj) || obj == this.aAh;
        }
    }
}
