package com.anythink.core.common.p202v.p204b;

/* JADX INFO: renamed from: com.anythink.core.common.v.b.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC5187f implements Runnable {

    /* JADX INFO: renamed from: d */
    public static final int f17629d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f17630e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f17631f = 3;

    /* JADX INFO: renamed from: h */
    protected InterfaceC5188g f17635h;

    /* JADX INFO: renamed from: g */
    protected boolean f17634g = true;

    /* JADX INFO: renamed from: i */
    protected int f17636i = 1;

    /* JADX INFO: renamed from: a */
    private long f17632a = 0;

    /* JADX INFO: renamed from: b */
    private String f17633b = "anythink_default_thread";

    /* JADX INFO: renamed from: a */
    public abstract void mo11641a();

    /* JADX INFO: renamed from: a */
    public final void m14417a(long j) {
        this.f17632a = j;
    }

    /* JADX INFO: renamed from: b */
    private long m14415b() {
        return this.f17632a;
    }

    /* JADX INFO: renamed from: a */
    private void m14414a(InterfaceC5188g interfaceC5188g) {
        this.f17635h = interfaceC5188g;
    }

    /* JADX INFO: renamed from: a */
    public final void m14418a(String str) {
        this.f17633b = str;
    }

    /* JADX INFO: renamed from: c */
    private String m14416c() {
        return this.f17633b;
    }

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setName(this.f17633b);
        mo11641a();
    }
}
