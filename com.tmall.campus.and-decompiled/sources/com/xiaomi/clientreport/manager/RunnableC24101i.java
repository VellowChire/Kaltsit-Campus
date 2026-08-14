package com.xiaomi.clientreport.manager;

import com.xiaomi.push.C24206bp;

/* JADX INFO: renamed from: com.xiaomi.clientreport.manager.i */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24101i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24093a f75895a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24206bp f75896a;

    public RunnableC24101i(C24093a c24093a, C24206bp c24206bp) {
        this.f75895a = c24093a;
        this.f75896a = c24206bp;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f75896a.run();
    }
}
