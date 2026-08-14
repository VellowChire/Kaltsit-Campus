package com.kwad.sdk.utils;

import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15524b;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;

/* JADX INFO: renamed from: com.kwad.sdk.utils.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C15632t {
    private static boolean boQ;
    private static boolean boR;

    /* JADX INFO: renamed from: ct */
    public static synchronized void m71430ct(boolean z) {
        if (boR) {
            return;
        }
        boR = true;
        boQ = true;
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.t.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ((InterfaceC15524b) ServiceProvider.get(InterfaceC15524b.class)).mo70102Fq();
            }
        });
    }

    /* JADX INFO: renamed from: UG */
    public static boolean m71421UG() {
        return (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(2L)) & boQ;
    }

    /* JADX INFO: renamed from: UH */
    public static boolean m71422UH() {
        return (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(4L)) & boQ;
    }

    /* JADX INFO: renamed from: UI */
    public static boolean m71423UI() {
        return (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(2048L)) & boQ;
    }

    /* JADX INFO: renamed from: UJ */
    public static boolean m71424UJ() {
        return ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70128FG() && boQ;
    }

    /* JADX INFO: renamed from: UK */
    public static boolean m71425UK() {
        return (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(16L)) & boQ;
    }

    /* JADX INFO: renamed from: UL */
    public static boolean m71426UL() {
        return (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(4096L)) & boQ;
    }

    /* JADX INFO: renamed from: UM */
    public static boolean m71427UM() {
        return (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(1L)) & boQ;
    }

    /* JADX INFO: renamed from: UN */
    public static boolean m71428UN() {
        return (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(128L)) & boQ;
    }

    /* JADX INFO: renamed from: UO */
    public static boolean m71429UO() {
        return (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(128L)) & boQ;
    }
}
