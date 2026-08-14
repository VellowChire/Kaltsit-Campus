package com.hihonor.push.sdk;

import com.hihonor.push.sdk.C12432z;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: renamed from: com.hihonor.push.sdk.y */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12430y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12432z.a f52752b;

    public RunnableC12430y(C12432z.a aVar, int i) {
        this.f52752b = aVar;
        this.f52751a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f52752b.m56076a(HonorPushErrorEnum.fromCode(this.f52751a));
    }
}
