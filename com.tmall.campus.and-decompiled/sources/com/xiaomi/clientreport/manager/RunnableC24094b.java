package com.xiaomi.clientreport.manager;

import com.xiaomi.clientreport.data.EventClientReport;

/* JADX INFO: renamed from: com.xiaomi.clientreport.manager.b */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24094b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EventClientReport f75885a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24093a f75886a;

    public RunnableC24094b(C24093a c24093a, EventClientReport eventClientReport) {
        this.f75886a = c24093a;
        this.f75885a = eventClientReport;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f75886a.m83740b(this.f75885a);
    }
}
