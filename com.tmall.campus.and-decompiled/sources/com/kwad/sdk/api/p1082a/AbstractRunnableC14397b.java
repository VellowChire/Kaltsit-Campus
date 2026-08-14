package com.kwad.sdk.api.p1082a;

import com.kwad.sdk.api.C14399c;

/* JADX INFO: renamed from: com.kwad.sdk.api.a.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractRunnableC14397b implements Runnable {
    public abstract void doTask();

    @Override // java.lang.Runnable
    public void run() {
        try {
            doTask();
        } catch (Throwable th) {
            C14399c.m66384t(th);
        }
    }
}
