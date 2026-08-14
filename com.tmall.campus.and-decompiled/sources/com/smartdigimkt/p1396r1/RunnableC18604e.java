package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.smartdigimkt.r1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18604e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f68559a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18620g f68560b;

    public RunnableC18604e(C18620g c18620g, Bitmap bitmap) {
        this.f68560b = c18620g;
        this.f68559a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18620g c18620g = this.f68560b;
        c18620g.f68578b.setBitmapAndResize(this.f68559a, c18620g.f68577a.getWidth(), this.f68560b.f68577a.getHeight());
        this.f68560b.f68578b.setVisibility(0);
    }
}
