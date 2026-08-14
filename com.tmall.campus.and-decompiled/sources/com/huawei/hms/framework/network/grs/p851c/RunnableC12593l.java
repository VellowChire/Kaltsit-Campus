package com.huawei.hms.framework.network.grs.p851c;

import com.huawei.hms.framework.network.grs.InterfaceC12569b;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12582c;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.l */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC12593l implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C12582c f53228a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f53229b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C12568c f53230c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ InterfaceC12569b f53231d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C12594m f53232e;

    public RunnableC12593l(C12594m c12594m, C12582c c12582c, String str, C12568c c12568c, InterfaceC12569b interfaceC12569b) {
        this.f53232e = c12594m;
        this.f53228a = c12582c;
        this.f53229b = str;
        this.f53230c = c12568c;
        this.f53231d = interfaceC12569b;
    }

    @Override // java.lang.Runnable
    public void run() {
        C12594m c12594m = this.f53232e;
        c12594m.m56602a(c12594m.m56605a(this.f53228a, this.f53229b, this.f53230c), this.f53231d);
    }
}
