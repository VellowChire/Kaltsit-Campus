package com.kwad.sdk.crash.online.monitor.block;

import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Random;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.block.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15299e {
    private static C15290a bfi;

    /* JADX INFO: renamed from: d */
    public static void m69749d(C15290a c15290a) {
        if (c15290a == null) {
            return;
        }
        try {
            if (c15290a.m69728QF()) {
                C14994c.m68247d("perfMonitor.BlockManager", "allFuncDisable");
                return;
            }
            if (!C15294a.m69730Qw()) {
                C14994c.m68247d("perfMonitor.BlockManager", "!hasBlockMonitor");
                return;
            }
            C15294a.m69732a(c15290a);
            bfi = c15290a;
            boolean zM69733bZ = C15294a.m69733bZ(true);
            C14994c.m68247d("perfMonitor.BlockManager", "hasTenBlockHook:" + zM69733bZ);
            if (c15290a.aJV < new Random().nextFloat()) {
                return;
            }
            C15296b.m69737a(c15290a);
            if (c15290a.m69726QD() && zM69733bZ) {
                C15297c.m69743b(c15290a);
            }
            if (c15290a.m69727QE()) {
                C14994c.m68247d("perfMonitor.BlockManager", "hasOtherBlockMonitor:" + C15294a.m69735ca(false));
            }
        } catch (Throwable th) {
            try {
                ServiceProvider.reportSdkCaughtException(th);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: Qy */
    public static C15290a m69747Qy() {
        return bfi;
    }

    /* JADX INFO: renamed from: Qz */
    public static boolean m69748Qz() {
        C15290a c15290a = bfi;
        return c15290a != null && c15290a.m69725QC();
    }
}
