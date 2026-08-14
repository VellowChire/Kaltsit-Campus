package com.smartdigimkt.p1328g0;

/* JADX INFO: renamed from: com.smartdigimkt.g0.i */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17917i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f66344a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f66345b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f66346c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17921l f66347d;

    public RunnableC17917i(C17921l c17921l, int i, long j, long j2) {
        this.f66347d = c17921l;
        this.f66344a = i;
        this.f66345b = j;
        this.f66346c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66347d.f66364b.mo76674a(this.f66344a, this.f66345b, this.f66346c);
    }
}
