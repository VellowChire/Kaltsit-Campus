package com.smartdigimkt.p1420v0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.smartdigimkt.v0.s */
/* JADX INFO: loaded from: classes6.dex */
public final class ThreadFactoryC19099s implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70364a = "Loader:ExtractorMediaPeriod";

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f70364a);
    }
}
