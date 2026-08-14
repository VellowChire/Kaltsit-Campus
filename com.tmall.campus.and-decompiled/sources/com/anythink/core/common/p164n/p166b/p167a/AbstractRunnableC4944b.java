package com.anythink.core.common.p164n.p166b.p167a;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC4944b implements Runnable {

    /* JADX INFO: renamed from: c */
    protected final String f15571c;

    /* JADX INFO: renamed from: c */
    public abstract void mo11962c();

    public AbstractRunnableC4944b(String str, Object... objArr) {
        this.f15571c = C4955c.m12074a(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f15571c);
        try {
            mo11962c();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
