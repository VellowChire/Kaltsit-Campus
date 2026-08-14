package com.smartdigimkt.p1333h;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.smartdigimkt.h.a */
/* JADX INFO: loaded from: classes6.dex */
public final class ThreadFactoryC17997a implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return Executors.defaultThreadFactory().newThread(runnable);
    }
}
