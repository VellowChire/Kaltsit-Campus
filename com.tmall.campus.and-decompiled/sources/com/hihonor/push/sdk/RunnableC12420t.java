package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.t */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12420t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52728a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f52729b;

    public RunnableC12420t(C12418s c12418s, HonorPushCallback honorPushCallback, Object obj) {
        this.f52728a = honorPushCallback;
        this.f52729b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        HonorPushCallback honorPushCallback = this.f52728a;
        if (honorPushCallback != null) {
            honorPushCallback.onSuccess(this.f52729b);
        }
    }
}
