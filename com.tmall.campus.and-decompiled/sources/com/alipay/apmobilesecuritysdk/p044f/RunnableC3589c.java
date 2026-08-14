package com.alipay.apmobilesecuritysdk.p044f;

import android.os.Process;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.f.c */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3589c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3588b f4813a;

    public RunnableC3589c(C3588b c3588b) {
        this.f4813a = c3588b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Process.setThreadPriority(0);
            while (!this.f4813a.f4812c.isEmpty()) {
                Runnable runnable = (Runnable) this.f4813a.f4812c.get(0);
                this.f4813a.f4812c.remove(0);
                if (runnable != null) {
                    runnable.run();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            C3588b.m2320b(this.f4813a);
            throw th;
        }
        C3588b.m2320b(this.f4813a);
    }
}
