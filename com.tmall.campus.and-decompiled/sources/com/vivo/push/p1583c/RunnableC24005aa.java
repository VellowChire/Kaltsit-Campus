package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.c.aa */
/* JADX INFO: compiled from: OnSetTagsReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24005aa implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ int f75670a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ List f75671b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ List f75672c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f75673d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C24037z f75674e;

    public RunnableC24005aa(C24037z c24037z, int i, List list, List list2, String str) {
        this.f75674e = c24037z;
        this.f75670a = i;
        this.f75671b = list;
        this.f75672c = list2;
        this.f75673d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24037z c24037z = this.f75674e;
        ((AbstractC24036y) c24037z).f75710b.onSetTags(((AbstractRunnableC24052l) c24037z).f75759a, this.f75670a, this.f75671b, this.f75672c, this.f75673d);
    }
}
