package com.smartdigimkt.p1426w0;

/* JADX INFO: renamed from: com.smartdigimkt.w0.m */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19159m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70579a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f70580b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f70581c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19165s f70582d;

    public RunnableC19159m(C19165s c19165s, String str, long j, long j2) {
        this.f70582d = c19165s;
        this.f70579a = str;
        this.f70580b = j;
        this.f70581c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f70582d.f70598b.mo76683b(this.f70579a, this.f70580b, this.f70581c);
    }
}
