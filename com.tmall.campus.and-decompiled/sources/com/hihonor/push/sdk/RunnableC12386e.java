package com.hihonor.push.sdk;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.hihonor.push.sdk.e */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12386e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12424v f52662a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12404l f52663b;

    public RunnableC12386e(C12404l c12404l, C12424v c12424v) {
        this.f52663b = c12404l;
        this.f52662a = c12424v;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f52663b.f52698b) {
            return;
        }
        this.f52663b.f52698b = true;
        this.f52663b.getClass();
        this.f52663b.f52697a = new WeakReference<>(this.f52662a.f52738a);
        this.f52663b.f52699c = this.f52662a.f52739b;
        this.f52663b.f52700d = new C12418s(this.f52662a.f52738a);
        if (this.f52663b.f52699c) {
            C12404l c12404l = this.f52663b;
            c12404l.m56064a(new RunnableC12389f(c12404l, null, true), (HonorPushCallback<?>) null);
        }
    }
}
