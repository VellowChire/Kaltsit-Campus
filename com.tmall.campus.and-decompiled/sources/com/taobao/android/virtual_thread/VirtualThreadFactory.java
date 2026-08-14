package com.taobao.android.virtual_thread;

import androidx.annotation.NonNull;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VirtualThreadFactory implements ThreadFactory {
    @NonNull
    public abstract VirtualThread newVirtualThread(Runnable runnable);

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(Runnable runnable) {
        return newVirtualThread(runnable);
    }
}
