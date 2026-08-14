package com.smartdigimkt.p1303c2;

import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.c2.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17591c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17592d f65245a;

    public RunnableC17591c(AbstractC17592d abstractC17592d) {
        this.f65245a = abstractC17592d;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:4|(1:44)(2:8|(6:48|10|(5:12|38|13|40|14)(3:18|36|19)|23|(3:47|25|53)(3:46|26|52)|49)(1:45))|27|34|28|50|49) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        r0.printStackTrace();
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        while (true) {
            AbstractC17592d abstractC17592d = this.f65245a;
            if (!abstractC17592d.f65255j) {
                return;
            }
            if (abstractC17592d.f65252g != null && (abstractC17592d.mo76574c().getParent() instanceof View)) {
                AbstractC17592d abstractC17592d2 = this.f65245a;
                if (abstractC17592d2.f65260o.m78110a((View) abstractC17592d2.mo76574c().getParent(), this.f65245a.mo76574c(), 50, 0)) {
                    HandlerC17590b handlerC17590b = this.f65245a.f65254i;
                    if (handlerC17590b != null) {
                        try {
                            handlerC17590b.sendEmptyMessage(1);
                        } catch (Throwable unused) {
                        }
                        try {
                            Thread.sleep(200L);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } else {
                        try {
                            Thread.sleep(10L);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    AbstractC17592d abstractC17592d3 = this.f65245a;
                    long j = abstractC17592d3.f65257l;
                    if (j >= abstractC17592d3.f65258m) {
                        abstractC17592d3.f65255j = false;
                        abstractC17592d3.f65256k = null;
                    } else {
                        abstractC17592d3.f65257l = j + 200;
                    }
                }
            }
            Thread.sleep(1000L);
        }
    }
}
