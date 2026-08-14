package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.p1582b.C23989m;

/* JADX INFO: renamed from: com.vivo.push.c.m */
/* JADX INFO: compiled from: OnListTagReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24024m implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23989m f75695a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C24023l f75696b;

    public RunnableC24024m(C24023l c24023l, C23989m c23989m) {
        this.f75696b = c24023l;
        this.f75695a = c23989m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24023l c24023l = this.f75696b;
        ((AbstractC24036y) c24023l).f75710b.onListTags(((AbstractRunnableC24052l) c24023l).f75759a, this.f75695a.m83429h(), this.f75695a.m83414d(), this.f75695a.m83428g());
    }
}
