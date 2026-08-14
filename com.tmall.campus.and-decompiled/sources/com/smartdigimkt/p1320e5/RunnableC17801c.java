package com.smartdigimkt.p1320e5;

import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1332g4.AbstractC17996b;

/* JADX INFO: renamed from: com.smartdigimkt.e5.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17801c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17620a f65908a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17806h f65909b;

    public RunnableC17801c(C17806h c17806h, C17620a c17620a) {
        this.f65909b = c17806h;
        this.f65908a = c17620a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f65909b.f65922d.set(true);
        this.f65908a.m76588a(AbstractC17996b.m77003a("10007", ""));
        this.f65909b.m76592d(this.f65908a);
    }
}
