package com.smartdigimkt.p1339i;

import com.smartdigimkt.p1327g.C17892r;

/* JADX INFO: renamed from: com.smartdigimkt.i.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18023b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f66628a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17892r f66629b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f66630c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f66631d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18030i f66632e;

    public RunnableC18023b(long j, long j2, C17892r c17892r, C18030i c18030i, boolean z) {
        this.f66632e = c18030i;
        this.f66628a = z;
        this.f66629b = c17892r;
        this.f66630c = j;
        this.f66631d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f66628a) {
            this.f66632e.m77033a(this.f66629b);
        }
        this.f66632e.m77034a(this.f66629b, this.f66630c, this.f66631d, false);
    }
}
