package com.anythink.core.common.p191u.p192a.p194b.p195a.p198c;

import com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5147a<T extends AbstractC5142b> {

    /* JADX INFO: renamed from: c */
    private final a<T> f17339c;

    /* JADX INFO: renamed from: d */
    private final float f17340d = 1.5f;

    /* JADX INFO: renamed from: e */
    private final int f17341e = 20;

    /* JADX INFO: renamed from: f */
    private final AtomicInteger f17342f = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    private int f17338b = 5;

    /* JADX INFO: renamed from: a */
    private final Queue<T> f17337a = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.c.a$a */
    public interface a<T extends AbstractC5142b> {
        /* JADX INFO: renamed from: a */
        T mo13967a();
    }

    public C5147a(a<T> aVar) {
        this.f17339c = aVar;
    }

    /* JADX INFO: renamed from: b */
    private void m13989b() {
        int iMin;
        synchronized (this) {
            try {
                double d = this.f17342f.get();
                int i = this.f17338b;
                if (d > ((double) i) * 0.8d && (iMin = Math.min((int) (i * 1.5f), 20)) > this.f17338b) {
                    this.f17338b = iMin;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final T m13990a() {
        int iMin;
        T tPoll = this.f17337a.poll();
        if (tPoll == null) {
            tPoll = (T) this.f17339c.mo13967a();
        }
        this.f17342f.incrementAndGet();
        synchronized (this) {
            try {
                double d = this.f17342f.get();
                int i = this.f17338b;
                if (d > ((double) i) * 0.8d && (iMin = Math.min((int) (i * 1.5f), 20)) > this.f17338b) {
                    this.f17338b = iMin;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tPoll;
    }

    /* JADX INFO: renamed from: a */
    public final void m13991a(T t) {
        if (t != null) {
            t.mo13973c();
            if (this.f17337a.size() < this.f17338b) {
                t.mo13973c();
                this.f17337a.offer(t);
            }
            this.f17342f.decrementAndGet();
        }
    }
}
