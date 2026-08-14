package com.huawei.hms.framework.network.grs.p851c;

import com.huawei.hms.framework.network.grs.p849a.C12568c;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.d */
/* JADX INFO: loaded from: classes5.dex */
public class CallableC12585d implements Callable<C12587f> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ExecutorService f53184a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f53185b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C12568c f53186c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C12586e f53187d;

    public CallableC12585d(C12586e c12586e, ExecutorService executorService, String str, C12568c c12568c) {
        this.f53187d = c12586e;
        this.f53184a = executorService;
        this.f53185b = str;
        this.f53186c = c12568c;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public C12587f call() {
        return this.f53187d.m56562b(this.f53184a, this.f53185b, this.f53186c);
    }
}
