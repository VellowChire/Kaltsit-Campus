package com.smartdigimkt.p1360l2;

import com.smartdigimkt.sdk.basead.p1406ui.simpleview.SimplePlayer;

/* JADX INFO: renamed from: com.smartdigimkt.l2.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18186c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SimplePlayer f67586a;

    public RunnableC18186c(SimplePlayer simplePlayer) {
        this.f67586a = simplePlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimplePlayer simplePlayer = this.f67586a;
        if (simplePlayer.f69836i) {
            return;
        }
        simplePlayer.m77843a();
    }
}
