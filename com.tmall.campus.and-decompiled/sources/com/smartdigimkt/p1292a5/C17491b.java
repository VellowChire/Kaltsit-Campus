package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1411t3.InterfaceRunnableC18964b;

/* JADX INFO: renamed from: com.smartdigimkt.a5.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17491b implements InterfaceRunnableC18964b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17493c f65030a;

    public C17491b(AbstractC17493c abstractC17493c) {
        this.f65030a = abstractC17493c;
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceRunnableC18964b
    /* JADX INFO: renamed from: a */
    public final boolean mo76481a() {
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f65030a.mHasReturn) {
            return;
        }
        this.f65030a.isAdTimeout = true;
        AbstractC17493c abstractC17493c = this.f65030a;
        abstractC17493c.onTimeout(abstractC17493c.mRequestId);
    }
}
