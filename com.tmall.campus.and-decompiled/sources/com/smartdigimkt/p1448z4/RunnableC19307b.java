package com.smartdigimkt.p1448z4;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.smartdigimkt.z4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19307b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f71130a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC19308c f71131b;

    public RunnableC19307b(RunnableC19308c runnableC19308c, Bitmap bitmap) {
        this.f71131b = runnableC19308c;
        this.f71130a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC19309d interfaceC19309d = this.f71131b.f71134c;
        if (interfaceC19309d != null) {
            Bitmap bitmap = this.f71130a;
            if (bitmap != null) {
                interfaceC19309d.mo77550a(bitmap);
            } else {
                interfaceC19309d.mo77549a();
            }
        }
    }
}
