package com.smartdigimkt.p1415u1;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.smartdigimkt.u1.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19008h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f70154a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19010j f70155b;

    public RunnableC19008h(C19010j c19010j, Bitmap bitmap) {
        this.f70155b = c19010j;
        this.f70154a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f70155b.f70157a.setBitmapAndResize(this.f70154a, this.f70155b.f70158b.getWidth(), this.f70155b.f70158b.getHeight());
    }
}
