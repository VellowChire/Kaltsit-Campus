package com.hihonor.push.sdk;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.hihonor.push.sdk.p */
/* JADX INFO: loaded from: classes4.dex */
public class CallableC12412p implements Callable<Void> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12418s f52712a;

    public CallableC12412p(C12418s c12418s) {
        this.f52712a = c12418s;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f52712a.f52722b.m56019a(true);
        return null;
    }
}
