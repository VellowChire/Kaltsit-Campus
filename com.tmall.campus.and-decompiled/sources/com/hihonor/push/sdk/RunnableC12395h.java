package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.h */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12395h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52683a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12404l f52684b;

    public RunnableC12395h(C12404l c12404l, HonorPushCallback honorPushCallback) {
        this.f52684b = c12404l;
        this.f52683a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        C12418s c12418s = this.f52684b.f52700d;
        c12418s.m56069a(new CallableC12410o(c12418s), this.f52683a);
    }
}
