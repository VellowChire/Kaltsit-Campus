package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.p1582b.C23994r;

/* JADX INFO: renamed from: com.vivo.push.c.x */
/* JADX INFO: compiled from: OnPublishReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24035x implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23994r f75708a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C24034w f75709b;

    public RunnableC24035x(C24034w c24034w, C23994r c23994r) {
        this.f75709b = c24034w;
        this.f75708a = c23994r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24034w c24034w = this.f75709b;
        ((AbstractC24036y) c24034w).f75710b.onPublish(((AbstractRunnableC24052l) c24034w).f75759a, this.f75708a.m83429h(), this.f75708a.m83428g());
    }
}
