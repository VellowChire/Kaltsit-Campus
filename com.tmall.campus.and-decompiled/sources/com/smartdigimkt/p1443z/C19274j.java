package com.smartdigimkt.p1443z;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1411t3.InterfaceRunnableC18964b;

/* JADX INFO: renamed from: com.smartdigimkt.z.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C19274j implements InterfaceRunnableC18964b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19277m f71059a;

    public C19274j(C19277m c19277m) {
        this.f71059a = c19277m;
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceRunnableC18964b
    /* JADX INFO: renamed from: a */
    public final boolean mo76481a() {
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19277m c19277m = this.f71059a;
        C17633f c17633f = new C17633f(C4691b.f13842ac, "h5 template load timeout");
        AbstractC18075d abstractC18075d = c19277m.f71070e.f71079f.f66791w;
        c19277m.m78375a(false, c17633f, 7, "h5 template load timeout", 0L, abstractC18075d != null ? abstractC18075d.f66936v1 : "");
    }
}
