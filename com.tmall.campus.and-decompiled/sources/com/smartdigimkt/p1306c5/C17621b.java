package com.smartdigimkt.p1306c5;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1411t3.InterfaceRunnableC18964b;

/* JADX INFO: renamed from: com.smartdigimkt.c5.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17621b implements InterfaceRunnableC18964b {

    /* JADX INFO: renamed from: a */
    public final C17620a f65340a;

    /* JADX INFO: renamed from: b */
    public final AbstractC17622c f65341b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC17622c f65342c;

    public C17621b(AbstractC17622c abstractC17622c, C17620a c17620a, AbstractC17622c abstractC17622c2) {
        this.f65342c = abstractC17622c;
        this.f65340a = c17620a;
        this.f65341b = abstractC17622c2;
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceRunnableC18964b
    /* JADX INFO: renamed from: a */
    public final boolean mo76481a() {
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f65340a.f65324e;
        this.f65340a.f65325f.get();
        if (this.f65340a.f65325f.get()) {
            return;
        }
        AbstractC17622c abstractC17622c = this.f65341b;
        if (abstractC17622c != null) {
            abstractC17622c.m76591c(this.f65340a);
        } else {
            this.f65340a.m76588a(AbstractC17996b.m77003a(C4691b.f13854i, "load ad timeout."));
            this.f65342c.m76592d(this.f65340a);
        }
    }
}
