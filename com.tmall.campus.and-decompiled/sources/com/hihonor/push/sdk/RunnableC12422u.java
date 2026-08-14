package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.u */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12422u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorPushCallback f52733a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f52734b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f52735c;

    public RunnableC12422u(C12418s c12418s, HonorPushCallback honorPushCallback, int i, String str) {
        this.f52733a = honorPushCallback;
        this.f52734b = i;
        this.f52735c = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        HonorPushCallback honorPushCallback = this.f52733a;
        if (honorPushCallback != null) {
            honorPushCallback.onFailure(this.f52734b, this.f52735c);
        }
    }
}
