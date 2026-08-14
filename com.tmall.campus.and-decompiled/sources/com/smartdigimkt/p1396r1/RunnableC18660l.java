package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.smartdigimkt.r1.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18660l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f68628a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18676n f68629b;

    public RunnableC18660l(C18676n c18676n, Bitmap bitmap) {
        this.f68629b = c18676n;
        this.f68628a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18676n c18676n = this.f68629b;
        c18676n.f68652b.setBitmapAndResize(this.f68628a, c18676n.f68651a.getWidth(), this.f68629b.f68651a.getHeight());
        this.f68629b.f68652b.setVisibility(0);
    }
}
