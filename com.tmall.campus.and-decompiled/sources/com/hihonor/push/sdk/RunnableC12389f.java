package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.f */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12389f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52665a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f52666b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12404l f52667c;

    public RunnableC12389f(C12404l c12404l, HonorPushCallback honorPushCallback, boolean z) {
        this.f52667c = c12404l;
        this.f52665a = honorPushCallback;
        this.f52666b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C12418s c12418s = this.f52667c.f52700d;
        c12418s.m56069a(new CallableC12406m(c12418s, this.f52666b), this.f52665a);
    }
}
