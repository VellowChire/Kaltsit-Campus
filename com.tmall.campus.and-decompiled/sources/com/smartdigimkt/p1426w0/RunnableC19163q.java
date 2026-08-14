package com.smartdigimkt.p1426w0;

import android.view.Surface;

/* JADX INFO: renamed from: com.smartdigimkt.w0.q */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19163q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Surface f70593a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19165s f70594b;

    public RunnableC19163q(C19165s c19165s, Surface surface) {
        this.f70594b = c19165s;
        this.f70593a = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f70594b.f70598b.mo76675a(this.f70593a);
    }
}
