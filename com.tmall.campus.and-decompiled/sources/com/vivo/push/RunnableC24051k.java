package com.vivo.push;

import com.vivo.push.C24045e;

/* JADX INFO: renamed from: com.vivo.push.k */
/* JADX INFO: compiled from: PushClientManager.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24051k implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f75757a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C24045e f75758b;

    public RunnableC24051k(C24045e c24045e, String str) {
        this.f75758b = c24045e;
        this.f75757a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24045e.a aVarM83507d = this.f75758b.m83507d(this.f75757a);
        if (aVarM83507d != null) {
            aVarM83507d.m83541a(1003, new Object[0]);
        }
    }
}
