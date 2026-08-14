package com.smartdigimkt.p1417u3;

import android.content.Context;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.smartdigimkt.u3.k */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19032k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19033l f70198a;

    public RunnableC19032k(C19033l c19033l) {
        this.f70198a = c19033l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        try {
            Context context = this.f70198a.f70205f;
            if (context == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - AbstractC19261y.m78363a(context, "sdm_adx_rp_sdk", "LOG_SEND_TIME");
            C19033l c19033l = this.f70198a;
            if (jCurrentTimeMillis > c19033l.f70202c || ((atomicInteger2 = c19033l.f70207h) != null && atomicInteger2.get() >= this.f70198a.f70200a)) {
                C19033l c19033l2 = this.f70198a;
                if (c19033l2.f70208i || (atomicInteger = c19033l2.f70207h) == null || atomicInteger.get() <= 0) {
                    return;
                }
                this.f70198a.m77950b();
            }
        } catch (Throwable unused) {
        }
    }
}
