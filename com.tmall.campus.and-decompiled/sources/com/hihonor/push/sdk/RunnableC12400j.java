package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.j */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12400j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52692a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12404l f52693b;

    public RunnableC12400j(C12404l c12404l, HonorPushCallback honorPushCallback) {
        this.f52693b = c12404l;
        this.f52692a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        C12418s c12418s = this.f52693b.f52700d;
        c12418s.m56069a(new CallableC12414q(c12418s), this.f52692a);
    }
}
