package com.kwad.components.core.p1037t;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.core.t.y */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC13982y implements Runnable {
    private WeakReference<Runnable> weakReference;

    public RunnableC13982y(Runnable runnable) {
        this.weakReference = new WeakReference<>(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.weakReference.get();
        if (runnable != null) {
            runnable.run();
        }
    }
}
