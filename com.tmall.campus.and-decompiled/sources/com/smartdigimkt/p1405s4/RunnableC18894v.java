package com.smartdigimkt.p1405s4;

import java.util.Random;

/* JADX INFO: renamed from: com.smartdigimkt.s4.v */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18894v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HandlerC18895w f68948a;

    public RunnableC18894v(HandlerC18895w handlerC18895w) {
        this.f68948a = handlerC18895w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18898z c18898z = this.f68948a.f68949a;
        Random random = C18898z.f68955P;
        synchronized (c18898z) {
            c18898z.mo77647c();
            c18898z.m77701m();
        }
    }
}
