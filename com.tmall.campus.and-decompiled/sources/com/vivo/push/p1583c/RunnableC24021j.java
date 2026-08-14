package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.c.j */
/* JADX INFO: compiled from: OnDelTagsReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24021j implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ int f75690a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ List f75691b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ List f75692c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f75693d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C24019h f75694e;

    public RunnableC24021j(C24019h c24019h, int i, List list, List list2, String str) {
        this.f75694e = c24019h;
        this.f75690a = i;
        this.f75691b = list;
        this.f75692c = list2;
        this.f75693d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24019h c24019h = this.f75694e;
        ((AbstractC24036y) c24019h).f75710b.onDelAlias(((AbstractRunnableC24052l) c24019h).f75759a, this.f75690a, this.f75691b, this.f75692c, this.f75693d);
    }
}
