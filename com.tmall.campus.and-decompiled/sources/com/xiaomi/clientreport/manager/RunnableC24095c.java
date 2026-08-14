package com.xiaomi.clientreport.manager;

import com.xiaomi.clientreport.data.PerfClientReport;

/* JADX INFO: renamed from: com.xiaomi.clientreport.manager.c */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24095c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PerfClientReport f75887a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24093a f75888a;

    public RunnableC24095c(C24093a c24093a, PerfClientReport perfClientReport) {
        this.f75888a = c24093a;
        this.f75887a = perfClientReport;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f75888a.m83741b(this.f75887a);
    }
}
