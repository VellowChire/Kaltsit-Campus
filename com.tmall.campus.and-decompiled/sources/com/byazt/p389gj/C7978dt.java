package com.byazt.p389gj;

import com.byazt.p378fv.AbstractC7891dt;
import com.byazt.p389gj.C7982vf;
import com.byazt.p403ha.C8097dt;
import com.byazt.p403ha.C8099t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.gj.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 57, 71})
public class C7978dt extends AbstractC7891dt {

    /* JADX INFO: renamed from: vf */
    public ExecutorService f34482vf;

    /* JADX INFO: renamed from: a */
    public final Deque<C7982vf.vf> f34478a = new ArrayDeque();

    /* JADX INFO: renamed from: t */
    public final Deque<C7982vf.vf> f34481t = new ArrayDeque();

    /* JADX INFO: renamed from: dt */
    public final Deque<C7982vf> f34479dt = new ArrayDeque();

    /* JADX INFO: renamed from: i */
    public AtomicInteger f34480i = new AtomicInteger(64);

    @Override // com.byazt.p378fv.AbstractC7891dt
    /* JADX INFO: renamed from: a */
    public void mo34901a(int i) {
    }

    public C7978dt() {
        if (this.f34482vf == null) {
            this.f34482vf = new C8097dt(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.byazt.gj.dt.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    C8099t c8099t = new C8099t(runnable, "systemHttp Dispatcher");
                    c8099t.setDaemon(false);
                    c8099t.setPriority(10);
                    return c8099t;
                }
            });
        }
    }

    @Override // com.byazt.p378fv.AbstractC7891dt
    /* JADX INFO: renamed from: a */
    public ExecutorService mo34900a() {
        return this.f34482vf;
    }

    @Override // com.byazt.p378fv.AbstractC7891dt
    /* JADX INFO: renamed from: vf */
    public void mo34903vf(int i) {
        this.f34480i.set(i);
    }

    @Override // com.byazt.p378fv.AbstractC7891dt
    /* JADX INFO: renamed from: vf */
    public int mo34902vf() {
        return this.f34480i.get();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m35666vf(C7982vf.vf vfVar) {
        try {
            if (this.f34481t.size() < mo34902vf()) {
                this.f34481t.add(vfVar);
                if (vfVar != null) {
                    vfVar.m35678vf();
                }
                mo34900a().submit(vfVar);
                return;
            }
            this.f34478a.add(vfVar);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m35667vf(C7982vf c7982vf) {
        this.f34479dt.add(c7982vf);
    }

    /* JADX INFO: renamed from: a */
    public void m35664a(C7982vf.vf vfVar) {
        m35663vf(this.f34481t, vfVar, true);
    }

    /* JADX INFO: renamed from: a */
    public void m35665a(C7982vf c7982vf) {
        m35663vf(this.f34479dt, c7982vf, false);
    }

    /* JADX INFO: renamed from: vf */
    private <T> void m35663vf(Deque<T> deque, T t, boolean z) {
        synchronized (this) {
            try {
                deque.remove(t);
                if (z) {
                    m35662t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m35662t() {
        if (this.f34481t.size() < mo34902vf() && !this.f34478a.isEmpty()) {
            Iterator<C7982vf.vf> it = this.f34478a.iterator();
            while (it.hasNext()) {
                C7982vf.vf next = it.next();
                it.remove();
                this.f34481t.add(next);
                if (next != null) {
                    next.m35678vf();
                }
                mo34900a().submit(next);
                if (this.f34481t.size() >= mo34902vf()) {
                    return;
                }
            }
        }
    }
}
