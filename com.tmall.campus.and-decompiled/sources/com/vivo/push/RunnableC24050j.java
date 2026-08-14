package com.vivo.push;

import com.vivo.push.p1582b.C23978b;

/* JADX INFO: renamed from: com.vivo.push.j */
/* JADX INFO: compiled from: PushClientManager.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24050j implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23978b f75754a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f75755b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C24045e f75756c;

    public RunnableC24050j(C24045e c24045e, C23978b c23978b, String str) {
        this.f75756c = c24045e;
        this.f75754a = c23978b;
        this.f75755b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f75756c.m83515a(this.f75754a);
        this.f75756c.m83509e(this.f75755b);
    }
}
