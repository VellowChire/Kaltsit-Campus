package com.smartdigimkt.p1435x3;

import com.smartdigimkt.p1440y2.C19229g;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.smartdigimkt.x3.f */
/* JADX INFO: loaded from: classes6.dex */
public final class ThreadFactoryC19203f implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
        C19229g.m78213f().getClass();
        return threadNewThread;
    }
}
