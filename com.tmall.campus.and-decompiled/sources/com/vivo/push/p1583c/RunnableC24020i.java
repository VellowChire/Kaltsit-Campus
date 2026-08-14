package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.c.i */
/* JADX INFO: compiled from: OnDelTagsReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24020i implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ int f75685a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ List f75686b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ List f75687c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f75688d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C24019h f75689e;

    public RunnableC24020i(C24019h c24019h, int i, List list, List list2, String str) {
        this.f75689e = c24019h;
        this.f75685a = i;
        this.f75686b = list;
        this.f75687c = list2;
        this.f75688d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24019h c24019h = this.f75689e;
        ((AbstractC24036y) c24019h).f75710b.onDelTags(((AbstractRunnableC24052l) c24019h).f75759a, this.f75685a, this.f75686b, this.f75687c, this.f75688d);
    }
}
