package com.smartdigimkt.p1426w0;

/* JADX INFO: renamed from: com.smartdigimkt.w0.p */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19162p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70588a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f70589b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f70590c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f70591d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19165s f70592e;

    public RunnableC19162p(C19165s c19165s, int i, int i2, int i3, float f) {
        this.f70592e = c19165s;
        this.f70588a = i;
        this.f70589b = i2;
        this.f70590c = i3;
        this.f70591d = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f70592e.f70598b.mo76672a(this.f70588a, this.f70589b, this.f70590c, this.f70591d);
    }
}
