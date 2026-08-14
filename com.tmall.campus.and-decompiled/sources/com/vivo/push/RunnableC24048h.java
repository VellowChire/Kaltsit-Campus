package com.vivo.push;

import com.vivo.push.p1582b.C23978b;

/* JADX INFO: renamed from: com.vivo.push.h */
/* JADX INFO: compiled from: PushClientManager.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24048h implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23978b f75750a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f75751b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C24045e f75752c;

    public RunnableC24048h(C24045e c24045e, C23978b c23978b, String str) {
        this.f75752c = c24045e;
        this.f75750a = c23978b;
        this.f75751b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f75752c.m83515a(this.f75750a);
        this.f75752c.m83509e(this.f75751b);
    }
}
