package com.xiaomi.clientreport.manager;

import com.xiaomi.push.C24205bo;

/* JADX INFO: renamed from: com.xiaomi.clientreport.manager.h */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24100h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24093a f75893a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24205bo f75894a;

    public RunnableC24100h(C24093a c24093a, C24205bo c24205bo) {
        this.f75893a = c24093a;
        this.f75894a = c24205bo;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f75894a.run();
    }
}
