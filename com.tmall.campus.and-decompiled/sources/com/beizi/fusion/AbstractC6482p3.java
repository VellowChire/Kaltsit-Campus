package com.beizi.fusion;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.beizi.fusion.p3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6482p3 {

    /* JADX INFO: renamed from: a */
    private final Object[] f25616a;

    /* JADX INFO: renamed from: b */
    private final int f25617b;

    /* JADX INFO: renamed from: c */
    private final AtomicInteger f25618c = new AtomicInteger(0);

    public AbstractC6482p3(int i) {
        this.f25617b = i;
        this.f25616a = new Object[i];
    }

    /* JADX INFO: renamed from: a */
    public void m23567a(int i, Object obj) {
        if (i < 0 || i >= this.f25617b) {
            return;
        }
        synchronized (this) {
            try {
                Object[] objArr = this.f25616a;
                if (objArr[i] == null) {
                    objArr[i] = obj;
                    this.f25618c.incrementAndGet();
                } else {
                    objArr[i] = obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m23569b() {
        return this.f25617b;
    }

    /* JADX INFO: renamed from: a */
    public boolean m23568a() {
        return this.f25618c.get() == this.f25617b;
    }

    /* JADX INFO: renamed from: a */
    public Object m23566a(int i) {
        Object obj;
        if (i < 0 || i >= this.f25617b) {
            return null;
        }
        synchronized (this) {
            obj = this.f25616a[i];
        }
        return obj;
    }
}
