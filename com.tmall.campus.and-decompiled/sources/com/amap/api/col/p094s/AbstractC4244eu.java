package com.amap.api.col.p094s;

import com.amap.api.col.p094s.AbstractRunnableC4243et;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.amap.api.col.s.eu */
/* JADX INFO: compiled from: BasePool.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4244eu {

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor f8972a;

    /* JADX INFO: renamed from: c */
    public ConcurrentHashMap<AbstractRunnableC4243et, Future<?>> f8974c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public AbstractRunnableC4243et.a f8973b = new AbstractRunnableC4243et.a() { // from class: com.amap.api.col.s.eu.1
        @Override // com.amap.api.col.p094s.AbstractRunnableC4243et.a
        /* JADX INFO: renamed from: a */
        public final void mo6582a(AbstractRunnableC4243et abstractRunnableC4243et) {
            AbstractC4244eu.this.m6583a(abstractRunnableC4243et);
        }
    };

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m6586c(AbstractRunnableC4243et abstractRunnableC4243et) {
        boolean zContainsKey;
        try {
            zContainsKey = this.f8974c.containsKey(abstractRunnableC4243et);
        } catch (Throwable th) {
            C4198da.m6321c(th, "TPool", AtomString.ATOM_EXT_contain);
            th.printStackTrace();
            zContainsKey = false;
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m6584a(AbstractRunnableC4243et abstractRunnableC4243et, Future<?> future) {
        try {
            this.f8974c.put(abstractRunnableC4243et, future);
        } catch (Throwable th) {
            C4198da.m6321c(th, "TPool", "addQueue");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m6583a(AbstractRunnableC4243et abstractRunnableC4243et) {
        try {
            this.f8974c.remove(abstractRunnableC4243et);
        } catch (Throwable th) {
            C4198da.m6321c(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6585b(AbstractRunnableC4243et abstractRunnableC4243et) {
        ThreadPoolExecutor threadPoolExecutor;
        if (m6586c(abstractRunnableC4243et) || (threadPoolExecutor = this.f8972a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        abstractRunnableC4243et.f8971e = this.f8973b;
        try {
            Future<?> futureSubmit = this.f8972a.submit(abstractRunnableC4243et);
            if (futureSubmit == null) {
                return;
            }
            m6584a(abstractRunnableC4243et, futureSubmit);
        } catch (RejectedExecutionException e) {
            C4198da.m6321c(e, "TPool", "addTask");
        }
    }
}
