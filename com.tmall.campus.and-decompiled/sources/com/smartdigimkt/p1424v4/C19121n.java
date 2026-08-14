package com.smartdigimkt.p1424v4;

import com.smartdigimkt.p1411t3.InterfaceRunnableC18964b;
import com.smartdigimkt.p1430w4.C19185e;

/* JADX INFO: renamed from: com.smartdigimkt.v4.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C19121n implements InterfaceRunnableC18964b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19185e f70429a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19122o f70430b;

    public C19121n(C19122o c19122o, C19185e c19185e) {
        this.f70430b = c19122o;
        this.f70429a = c19185e;
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceRunnableC18964b
    /* JADX INFO: renamed from: a */
    public final boolean mo76481a() {
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f70430b.f70435e.set(true);
        this.f70430b.mo76792a(this.f70429a);
    }
}
