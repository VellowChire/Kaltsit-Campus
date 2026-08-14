package com.taobao.android.virtual_thread.rxjava.schedulers;

import androidx.annotation.NonNull;
import com.taobao.android.virtual_thread.VirtualThread;
import com.taobao.android.virtual_thread.VirtualThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class RxVirtualThreadFactory extends VirtualThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;
    private final AtomicLong atomicLong;
    final String prefix;
    final int priority;

    public RxVirtualThreadFactory(String str) {
        this(str, 5);
    }

    public RxVirtualThreadFactory(String str, int i) {
        this.atomicLong = new AtomicLong(0L);
        this.prefix = str;
        this.priority = i;
    }

    public String toString() {
        return "RxThreadFactory[" + this.prefix + "]";
    }

    @Override // com.taobao.android.virtual_thread.VirtualThreadFactory
    @NonNull
    public VirtualThread newVirtualThread(Runnable runnable) {
        VirtualThread virtualThread = new VirtualThread(runnable, this.prefix + '-' + this.atomicLong.incrementAndGet());
        virtualThread.setPriority(this.priority);
        virtualThread.setDaemon(true);
        return virtualThread;
    }
}
