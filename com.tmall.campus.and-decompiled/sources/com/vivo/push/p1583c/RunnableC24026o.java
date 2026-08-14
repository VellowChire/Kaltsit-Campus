package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.p1582b.C23990n;

/* JADX INFO: renamed from: com.vivo.push.c.o */
/* JADX INFO: compiled from: OnLogReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24026o implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23990n f75697a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C24025n f75698b;

    public RunnableC24026o(C24025n c24025n, C23990n c23990n) {
        this.f75698b = c24025n;
        this.f75697a = c23990n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24025n c24025n = this.f75698b;
        ((AbstractC24036y) c24025n).f75710b.onLog(((AbstractRunnableC24052l) c24025n).f75759a, this.f75697a.m83418d(), this.f75697a.m83419e(), this.f75697a.m83420f());
    }
}
