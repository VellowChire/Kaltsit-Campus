package com.anythink.core.common.p202v.p204b;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.anythink.core.common.v.b.e */
/* JADX INFO: loaded from: classes2.dex */
public final class ThreadFactoryC5186e implements ThreadFactory {
    /* JADX INFO: renamed from: a */
    private static Thread m14413a(Runnable runnable) {
        return Executors.defaultThreadFactory().newThread(runnable);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return Executors.defaultThreadFactory().newThread(runnable);
    }
}
