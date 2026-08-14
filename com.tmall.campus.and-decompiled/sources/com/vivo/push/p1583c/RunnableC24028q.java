package com.vivo.push.p1583c;

import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.model.UnvarnishedMessage;

/* JADX INFO: renamed from: com.vivo.push.c.q */
/* JADX INFO: compiled from: OnMessageReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24028q implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UnvarnishedMessage f75699a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C24027p f75700b;

    public RunnableC24028q(C24027p c24027p, UnvarnishedMessage unvarnishedMessage) {
        this.f75700b = c24027p;
        this.f75699a = unvarnishedMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24027p c24027p = this.f75700b;
        ((AbstractC24036y) c24027p).f75710b.onTransmissionMessage(((AbstractRunnableC24052l) c24027p).f75759a, this.f75699a);
    }
}
