package com.amap.api.col.p0933l;

import com.amap.api.col.p0933l.AbstractRunnableC4048jb;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.amap.api.col.3l.jc */
/* JADX INFO: compiled from: BasePool.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4049jc {

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor f7492a;

    /* JADX INFO: renamed from: c */
    public ConcurrentHashMap<AbstractRunnableC4048jb, Future<?>> f7494c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public AbstractRunnableC4048jb.a f7493b = new AbstractRunnableC4048jb.a() { // from class: com.amap.api.col.3l.jc.1
        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb.a
        /* JADX INFO: renamed from: a */
        public final void mo5153a(AbstractRunnableC4048jb abstractRunnableC4048jb) {
            AbstractC4049jc.this.m5158a(abstractRunnableC4048jb, false);
        }

        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb.a
        /* JADX INFO: renamed from: b */
        public final void mo5154b(AbstractRunnableC4048jb abstractRunnableC4048jb) {
            AbstractC4049jc.this.m5158a(abstractRunnableC4048jb, true);
        }
    };

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m5159b(AbstractRunnableC4048jb abstractRunnableC4048jb) {
        boolean zContainsKey;
        try {
            zContainsKey = this.f7494c.containsKey(abstractRunnableC4048jb);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "TPool", AtomString.ATOM_EXT_contain);
            th.printStackTrace();
            zContainsKey = false;
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5157a(AbstractRunnableC4048jb abstractRunnableC4048jb, Future<?> future) {
        try {
            this.f7494c.put(abstractRunnableC4048jb, future);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "TPool", "addQueue");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5158a(AbstractRunnableC4048jb abstractRunnableC4048jb, boolean z) {
        try {
            Future<?> futureRemove = this.f7494c.remove(abstractRunnableC4048jb);
            if (z && futureRemove != null) {
                futureRemove.cancel(true);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5156a(AbstractRunnableC4048jb abstractRunnableC4048jb) {
        ThreadPoolExecutor threadPoolExecutor;
        if (m5159b(abstractRunnableC4048jb) || (threadPoolExecutor = this.f7492a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        abstractRunnableC4048jb.f7491f = this.f7493b;
        try {
            Future<?> futureSubmit = this.f7492a.submit(abstractRunnableC4048jb);
            if (futureSubmit == null) {
                return;
            }
            m5157a(abstractRunnableC4048jb, futureSubmit);
        } catch (RejectedExecutionException e) {
            C3987gv.m4789b(e, "TPool", "addTask");
        }
    }

    /* JADX INFO: renamed from: d */
    public final Executor m5160d() {
        return this.f7492a;
    }

    /* JADX INFO: renamed from: a */
    public final void m5155a(long j, TimeUnit timeUnit) {
        try {
            ThreadPoolExecutor threadPoolExecutor = this.f7492a;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.awaitTermination(j, timeUnit);
            }
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5161e() {
        try {
            Iterator<Map.Entry<AbstractRunnableC4048jb, Future<?>>> it = this.f7494c.entrySet().iterator();
            while (it.hasNext()) {
                Future<?> future = this.f7494c.get(it.next().getKey());
                if (future != null) {
                    try {
                        future.cancel(true);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            this.f7494c.clear();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "TPool", "destroy");
            th.printStackTrace();
        }
        ThreadPoolExecutor threadPoolExecutor = this.f7492a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
    }
}
