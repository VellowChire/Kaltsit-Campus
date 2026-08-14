package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.C5001ac;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5024p {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f16427a = true;

    /* JADX INFO: renamed from: d */
    private Runnable f16430d;

    /* JADX INFO: renamed from: e */
    private ExecutorService f16431e;

    /* JADX INFO: renamed from: b */
    private int f16428b = 64;

    /* JADX INFO: renamed from: c */
    private int f16429c = 5;

    /* JADX INFO: renamed from: f */
    private final Deque<C5001ac.a> f16432f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    private final Deque<C5001ac.a> f16433g = new ArrayDeque();

    /* JADX INFO: renamed from: h */
    private final Deque<C5001ac> f16434h = new ArrayDeque();

    public C5024p(ExecutorService executorService) {
        this.f16431e = executorService;
    }

    public C5024p() {
    }

    /* JADX INFO: renamed from: a */
    private synchronized ExecutorService m12749a() {
        try {
            if (this.f16431e == null) {
                this.f16431e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C4955c.m12081a(C4999aa.f16108a + "-HttpDispatcher", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f16431e;
    }

    /* JADX INFO: renamed from: a */
    private void m12750a(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("max < 1: ".concat(String.valueOf(i)));
        }
        synchronized (this) {
            this.f16428b = i;
        }
        m12757e();
    }

    /* JADX INFO: renamed from: b */
    private synchronized int m12753b() {
        return this.f16428b;
    }

    /* JADX INFO: renamed from: b */
    private void m12754b(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("max < 1: ".concat(String.valueOf(i)));
        }
        synchronized (this) {
            this.f16429c = i;
        }
        m12757e();
    }

    /* JADX INFO: renamed from: c */
    private synchronized int m12755c() {
        return this.f16429c;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m12751a(Runnable runnable) {
        this.f16430d = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final void m12762a(C5001ac.a aVar) {
        C5001ac.a next;
        synchronized (this) {
            try {
                this.f16432f.add(aVar);
                if (!C5001ac.this.f16119c) {
                    String strM12515b = aVar.m12515b();
                    Iterator<C5001ac.a> it = this.f16433g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next.m12515b().equals(strM12515b)) {
                                break;
                            }
                        } else {
                            Iterator<C5001ac.a> it2 = this.f16432f.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it2.next();
                                    if (next.m12515b().equals(strM12515b)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (next != null) {
                        aVar.m12513a(next);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m12757e();
    }

    /* JADX INFO: renamed from: a */
    private C5001ac.a m12748a(String str) {
        for (C5001ac.a aVar : this.f16433g) {
            if (aVar.m12515b().equals(str)) {
                return aVar;
            }
        }
        for (C5001ac.a aVar2 : this.f16432f) {
            if (aVar2.m12515b().equals(str)) {
                return aVar2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m12756d() {
        try {
            Iterator<C5001ac.a> it = this.f16432f.iterator();
            while (it.hasNext()) {
                C5001ac.this.mo12502c();
            }
            Iterator<C5001ac.a> it2 = this.f16433g.iterator();
            while (it2.hasNext()) {
                C5001ac.this.mo12502c();
            }
            Iterator<C5001ac> it3 = this.f16434h.iterator();
            while (it3.hasNext()) {
                it3.next().mo12502c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m12757e() {
        int i;
        boolean z;
        if (!f16427a && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<C5001ac.a> it = this.f16432f.iterator();
                while (it.hasNext()) {
                    C5001ac.a next = it.next();
                    if (this.f16433g.size() >= this.f16428b) {
                        break;
                    }
                    if (next.m12512a().get() < this.f16429c) {
                        it.remove();
                        next.m12512a().incrementAndGet();
                        arrayList.add(next);
                        this.f16433g.add(next);
                    }
                }
                z = m12761i() > 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((C5001ac.a) arrayList.get(i)).m12514a(m12749a());
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12763a(C5001ac c5001ac) {
        this.f16434h.add(c5001ac);
    }

    /* JADX INFO: renamed from: b */
    public final void m12764b(C5001ac.a aVar) {
        aVar.m12512a().decrementAndGet();
        m12752a(this.f16433g, aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m12765b(C5001ac c5001ac) {
        m12752a(this.f16434h, c5001ac);
    }

    /* JADX INFO: renamed from: a */
    private <T> void m12752a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f16430d;
        }
        if (m12757e() || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: f */
    private synchronized List<InterfaceC5013e> m12758f() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator<C5001ac.a> it = this.f16432f.iterator();
            while (it.hasNext()) {
                arrayList.add(C5001ac.this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: g */
    private synchronized List<InterfaceC5013e> m12759g() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            arrayList.addAll(this.f16434h);
            Iterator<C5001ac.a> it = this.f16433g.iterator();
            while (it.hasNext()) {
                arrayList.add(C5001ac.this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: h */
    private synchronized int m12760h() {
        return this.f16432f.size();
    }

    /* JADX INFO: renamed from: i */
    private synchronized int m12761i() {
        return this.f16433g.size() + this.f16434h.size();
    }
}
