package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.C4936a;
import com.anythink.core.common.p164n.p166b.C4999aa;
import com.anythink.core.common.p164n.p166b.C5006ah;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4954j;
import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4950f {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ boolean f15625c = true;

    /* JADX INFO: renamed from: d */
    private static final Executor f15626d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C4955c.m12081a(C4999aa.f16108a + " ConnectionPool", true));

    /* JADX INFO: renamed from: b */
    boolean f15628b;

    /* JADX INFO: renamed from: e */
    private final int f15629e;

    /* JADX INFO: renamed from: f */
    private final long f15630f;

    /* JADX INFO: renamed from: g */
    private final Runnable f15631g = new Runnable() { // from class: com.anythink.core.common.n.b.a.b.f.1
        @Override // java.lang.Runnable
        public final void run() {
            while (true) {
                long jM12024a = C4950f.this.m12024a(System.nanoTime());
                if (jM12024a == -1) {
                    return;
                }
                if (jM12024a > 0) {
                    long j = jM12024a / C11367C.MICROS_PER_SECOND;
                    long j2 = jM12024a - (C11367C.MICROS_PER_SECOND * j);
                    synchronized (C4950f.this) {
                        try {
                            C4950f.this.wait(j, (int) j2);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    };

    /* JADX INFO: renamed from: h */
    private final Deque<C4949e> f15632h = new ArrayDeque();

    /* JADX INFO: renamed from: a */
    final C4951g f15627a = new C4951g();

    public C4950f(int i, TimeUnit timeUnit) {
        this.f15629e = i;
        this.f15630f = timeUnit.toNanos(5L);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m12023a() {
        int i;
        Iterator<C4949e> it = this.f15632h.iterator();
        i = 0;
        while (it.hasNext()) {
            if (it.next().f15611e.isEmpty()) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m12027b() {
        return this.f15632h.size();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12026a(C4936a c4936a, C4954j c4954j, List<C5006ah> list, boolean z) {
        if (!f15625c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (C4949e c4949e : this.f15632h) {
            if (!z || c4949e.m12020g()) {
                if (c4949e.m12012a(c4936a, list)) {
                    c4954j.m12053a(c4949e);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m12025a(C4949e c4949e) {
        if (!f15625c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.f15628b) {
            this.f15628b = true;
            f15626d.execute(this.f15631g);
        }
        this.f15632h.add(c4949e);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12028b(C4949e c4949e) {
        if (!f15625c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (c4949e.f15608b || this.f15629e == 0) {
            this.f15632h.remove(c4949e);
            return true;
        }
        notifyAll();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m12029c() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<C4949e> it = this.f15632h.iterator();
                while (it.hasNext()) {
                    C4949e next = it.next();
                    if (next.f15611e.isEmpty()) {
                        next.f15608b = true;
                        arrayList.add(next);
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C4955c.m12087a(((C4949e) it2.next()).mo12015b());
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m12024a(long j) {
        synchronized (this) {
            try {
                C4949e c4949e = null;
                long j2 = Long.MIN_VALUE;
                int i = 0;
                int i2 = 0;
                for (C4949e c4949e2 : this.f15632h) {
                    List<Reference<C4954j>> list = c4949e2.f15611e;
                    int i3 = 0;
                    while (true) {
                        if (i3 < list.size()) {
                            Reference<C4954j> reference = list.get(i3);
                            if (reference.get() == null) {
                                C4986c.m12420e().mo12404a("A connection to " + c4949e2.mo12007a().m12606a().m11874a() + " was leaked. Did you forget to close a response body?", ((C4954j.a) reference).f15664a);
                                list.remove(i3);
                                c4949e2.f15608b = true;
                                if (list.isEmpty()) {
                                    c4949e2.f15612f = j - this.f15630f;
                                    break;
                                }
                            } else {
                                i3++;
                            }
                        } else if (list.size() > 0) {
                            i2++;
                        }
                    }
                    i++;
                    long j3 = j - c4949e2.f15612f;
                    if (j3 > j2) {
                        c4949e = c4949e2;
                        j2 = j3;
                    }
                }
                long j4 = this.f15630f;
                if (j2 < j4 && i <= this.f15629e) {
                    if (i > 0) {
                        return j4 - j2;
                    }
                    if (i2 > 0) {
                        return j4;
                    }
                    this.f15628b = false;
                    return -1L;
                }
                this.f15632h.remove(c4949e);
                C4955c.m12087a(c4949e.mo12015b());
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private int m12021a(C4949e c4949e, long j) {
        List<Reference<C4954j>> list = c4949e.f15611e;
        int i = 0;
        while (i < list.size()) {
            Reference<C4954j> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                C4986c.m12420e().mo12404a("A connection to " + c4949e.mo12007a().m12606a().m11874a() + " was leaked. Did you forget to close a response body?", ((C4954j.a) reference).f15664a);
                list.remove(i);
                c4949e.f15608b = true;
                if (list.isEmpty()) {
                    c4949e.f15612f = j - this.f15630f;
                    return 0;
                }
            }
        }
        return list.size();
    }

    /* JADX INFO: renamed from: a */
    private void m12022a(C5006ah c5006ah, IOException iOException) {
        if (c5006ah.m12607b().type() != Proxy.Type.DIRECT) {
            C4936a c4936aM12606a = c5006ah.m12606a();
            c4936aM12606a.m11881g().connectFailed(c4936aM12606a.m11874a().m12871a(), c5006ah.m12607b().address(), iOException);
        }
        this.f15627a.m12030a(c5006ah);
    }
}
