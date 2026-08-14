package com.alipay.apmobilesecuritysdk.p044f;

import java.util.LinkedList;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3588b {

    /* JADX INFO: renamed from: a */
    public static C3588b f4810a = new C3588b();

    /* JADX INFO: renamed from: b */
    public Thread f4811b = null;

    /* JADX INFO: renamed from: c */
    public LinkedList<Runnable> f4812c = new LinkedList<>();

    /* JADX INFO: renamed from: a */
    public static C3588b m2318a() {
        return f4810a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Thread m2320b(C3588b c3588b) {
        c3588b.f4811b = null;
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m2321a(Runnable runnable) {
        this.f4812c.add(runnable);
        if (this.f4811b == null) {
            Thread thread = new Thread(new RunnableC3589c(this));
            this.f4811b = thread;
            thread.start();
        }
    }
}
