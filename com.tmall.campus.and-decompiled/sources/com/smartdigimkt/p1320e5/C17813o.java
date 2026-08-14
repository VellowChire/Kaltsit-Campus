package com.smartdigimkt.p1320e5;

import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.SDMSDK;

/* JADX INFO: renamed from: com.smartdigimkt.e5.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C17813o implements SDMSDK.InitCallBack {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC17814p f65929a;

    public C17813o(RunnableC17814p runnableC17814p) {
        this.f65929a = runnableC17814p;
    }

    @Override // com.smartdigimkt.sdk.api.SDMSDK.InitCallBack
    public final void fail(String str) {
        this.f65929a.f65931b.m76588a(AbstractC17996b.m77003a("10010", str));
        RunnableC17814p runnableC17814p = this.f65929a;
        runnableC17814p.f65932c.m76592d(runnableC17814p.f65931b);
    }

    @Override // com.smartdigimkt.sdk.api.SDMSDK.InitCallBack
    public final void success() {
        this.f65929a.f65930a.m78232l();
        RunnableC17814p runnableC17814p = this.f65929a;
        runnableC17814p.f65932c.m76589a(runnableC17814p.f65931b);
    }
}
