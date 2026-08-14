package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.g */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12392g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52678a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12404l f52679b;

    public RunnableC12392g(C12404l c12404l, HonorPushCallback honorPushCallback) {
        this.f52679b = c12404l;
        this.f52678a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        C12418s c12418s = this.f52679b.f52700d;
        c12418s.m56069a(new CallableC12408n(c12418s), this.f52678a);
    }
}
