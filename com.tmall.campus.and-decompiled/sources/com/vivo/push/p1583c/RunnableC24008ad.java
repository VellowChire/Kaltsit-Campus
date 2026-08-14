package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.p1582b.C23985i;

/* JADX INFO: renamed from: com.vivo.push.c.ad */
/* JADX INFO: compiled from: OnUnBindAppReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24008ad implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23985i f75680a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C24007ac f75681b;

    public RunnableC24008ad(C24007ac c24007ac, C23985i c23985i) {
        this.f75681b = c24007ac;
        this.f75680a = c23985i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24007ac c24007ac = this.f75681b;
        ((AbstractC24036y) c24007ac).f75710b.onUnBind(((AbstractRunnableC24052l) c24007ac).f75759a, this.f75680a.m83429h(), this.f75680a.m83408d());
    }
}
