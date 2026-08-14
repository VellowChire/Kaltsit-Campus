package com.huawei.hms.framework.network.grs.p851c;

import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12582c;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.k */
/* JADX INFO: loaded from: classes5.dex */
public class CallableC12592k implements Callable<C12587f> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C12582c f53224a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f53225b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C12568c f53226c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C12594m f53227d;

    public CallableC12592k(C12594m c12594m, C12582c c12582c, String str, C12568c c12568c) {
        this.f53227d = c12594m;
        this.f53224a = c12582c;
        this.f53225b = str;
        this.f53226c = c12568c;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public C12587f call() {
        return new C12586e(this.f53224a, this.f53227d.f53236d).m56566a(this.f53227d.f53233a, this.f53225b, this.f53226c);
    }
}
