package com.smartdigimkt.p1328g0;

/* JADX INFO: renamed from: com.smartdigimkt.g0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17913g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f66303a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f66304b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f66305c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17921l f66306d;

    public RunnableC17913g(C17921l c17921l, String str, long j, long j2) {
        this.f66306d = c17921l;
        this.f66303a = str;
        this.f66304b = j;
        this.f66305c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66306d.f66364b.mo76679a(this.f66303a, this.f66304b, this.f66305c);
    }
}
