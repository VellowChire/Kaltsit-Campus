package com.smartdigimkt.p1315e0;

import android.util.Log;

/* JADX INFO: renamed from: com.smartdigimkt.e0.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17765l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17752e0 f65727a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17772p f65728b;

    public RunnableC17765l(C17772p c17772p, C17752e0 c17752e0) {
        this.f65728b = c17772p;
        this.f65727a = c17752e0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C17772p c17772p = this.f65728b;
            C17752e0 c17752e0 = this.f65727a;
            c17772p.getClass();
            C17772p.m76714a(c17752e0);
        } catch (C17755g e) {
            Log.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }
}
