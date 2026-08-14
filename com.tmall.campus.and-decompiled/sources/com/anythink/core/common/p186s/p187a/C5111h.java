package com.anythink.core.common.p186s.p187a;

import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5111h {

    /* JADX INFO: renamed from: b */
    static volatile Executor f17121b;

    /* JADX INFO: renamed from: a */
    static InterfaceC5104c f17120a = new C5107d();

    /* JADX INFO: renamed from: c */
    static int f17122c = 4096;

    private C5111h() {
    }

    /* JADX INFO: renamed from: a */
    private static void m13764a(int i) {
        if (i < 2048 || i > 65535) {
            return;
        }
        f17122c = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m13765a(InterfaceC5104c interfaceC5104c) {
        f17120a = interfaceC5104c;
    }

    /* JADX INFO: renamed from: a */
    public static void m13766a(Executor executor) {
        if (executor != null) {
            f17121b = executor;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m13763a() {
        if (f17121b == null) {
            synchronized (C5111h.class) {
                try {
                    if (f17121b == null) {
                        f17121b = Executors.newCachedThreadPool();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17121b;
    }
}
