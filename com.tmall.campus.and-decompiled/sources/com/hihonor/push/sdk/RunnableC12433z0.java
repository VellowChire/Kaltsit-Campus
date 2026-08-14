package com.hihonor.push.sdk;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.hihonor.push.sdk.z0 */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC12433z0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12409n0 f52764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Callable f52765b;

    public RunnableC12433z0(C12409n0 c12409n0, Callable callable) {
        this.f52764a = c12409n0;
        this.f52765b = callable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f52764a.m56067a(this.f52765b.call());
        } catch (Exception e) {
            this.f52764a.m56066a(e);
        }
    }
}
