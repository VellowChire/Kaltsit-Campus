package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.i */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12398i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52688a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12404l f52689b;

    public RunnableC12398i(C12404l c12404l, HonorPushCallback honorPushCallback) {
        this.f52689b = c12404l;
        this.f52688a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        C12418s c12418s = this.f52689b.f52700d;
        c12418s.m56069a(new CallableC12412p(c12418s), this.f52688a);
    }
}
