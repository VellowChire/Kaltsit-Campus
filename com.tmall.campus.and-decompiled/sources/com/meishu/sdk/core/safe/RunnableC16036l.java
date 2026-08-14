package com.meishu.sdk.core.safe;

import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.l */
/* JADX INFO: compiled from: SafeRunnable.java */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC16036l implements Runnable {
    public void notifyRunnableCatch(Throwable th) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            safeRun();
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
            try {
                notifyRunnableCatch(th);
            } catch (Exception unused) {
            }
        }
    }

    public void safeRun() {
    }
}
