package com.byazt.p384gb;

import com.byazt.p403ha.C8099t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.gb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 988, 16})
public class ThreadFactoryC7958vf implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f34315a;

    /* JADX INFO: renamed from: t */
    public final boolean f34316t;

    /* JADX INFO: renamed from: vf */
    public final String f34317vf;

    public ThreadFactoryC7958vf(String str) {
        this(str, false);
    }

    public ThreadFactoryC7958vf(String str, boolean z) {
        this.f34315a = new AtomicInteger();
        this.f34317vf = str;
        this.f34316t = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        C8099t c8099t = new C8099t(runnable, this.f34317vf + "-" + this.f34315a.incrementAndGet());
        if (!this.f34316t) {
            if (c8099t.isDaemon()) {
                c8099t.setDaemon(false);
            }
            if (c8099t.getPriority() != 5) {
                c8099t.setPriority(5);
            }
        }
        return c8099t;
    }
}
