package com.hihonor.push.sdk;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.hihonor.push.sdk.q */
/* JADX INFO: loaded from: classes4.dex */
public class CallableC12414q implements Callable<Void> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12418s f52714a;

    public CallableC12414q(C12418s c12418s) {
        this.f52714a = c12418s;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f52714a.f52722b.m56019a(false);
        return null;
    }
}
