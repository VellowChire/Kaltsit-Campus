package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.k */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12402k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52694a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12404l f52695b;

    public RunnableC12402k(C12404l c12404l, HonorPushCallback honorPushCallback) {
        this.f52695b = c12404l;
        this.f52694a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        C12418s c12418s = this.f52695b.f52700d;
        HonorPushCallback honorPushCallback = this.f52694a;
        c12418s.getClass();
        if (honorPushCallback == null) {
            return;
        }
        C12375a1 c12375a1M56027a = C12376b.m56027a(new CallableC12413p0(c12418s.f52721a));
        C12416r c12416r = new C12416r(c12418s, honorPushCallback);
        c12375a1M56027a.getClass();
        c12375a1M56027a.m56020a(new C12421t0(C12411o0.f52709c.f52710a, c12416r));
    }
}
