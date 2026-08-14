package com.smartdigimkt.p1405s4;

import com.smartdigimkt.p1412t4.InterfaceC18970a;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.smartdigimkt.s4.s */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18891s {

    /* JADX INFO: renamed from: a */
    public static InterfaceC18970a f68943a = new C18885m();

    /* JADX INFO: renamed from: b */
    public static volatile Executor f68944b;

    /* JADX INFO: renamed from: a */
    public static Executor m77687a() {
        if (f68944b == null) {
            synchronized (AbstractC18891s.class) {
                try {
                    if (f68944b == null) {
                        f68944b = Executors.newCachedThreadPool();
                    }
                } finally {
                }
            }
        }
        return f68944b;
    }
}
