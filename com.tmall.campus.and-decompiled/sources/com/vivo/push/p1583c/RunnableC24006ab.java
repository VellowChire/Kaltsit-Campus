package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.c.ab */
/* JADX INFO: compiled from: OnSetTagsReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24006ab implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ int f75675a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ List f75676b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ List f75677c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f75678d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C24037z f75679e;

    public RunnableC24006ab(C24037z c24037z, int i, List list, List list2, String str) {
        this.f75679e = c24037z;
        this.f75675a = i;
        this.f75676b = list;
        this.f75677c = list2;
        this.f75678d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24037z c24037z = this.f75679e;
        ((AbstractC24036y) c24037z).f75710b.onSetAlias(((AbstractRunnableC24052l) c24037z).f75759a, this.f75675a, this.f75676b, this.f75677c, this.f75678d);
    }
}
