package com.kwad.components.core.p976e.p981e;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.e.e.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13618g {

    /* JADX INFO: renamed from: RR */
    private final List<InterfaceC13617f> f58759RR;

    public /* synthetic */ C13618g(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.e.e.g$a */
    public static class a {

        /* JADX INFO: renamed from: RS */
        private static final C13618g f58760RS = new C13618g(0);
    }

    private C13618g() {
        this.f58759RR = new CopyOnWriteArrayList();
    }

    /* JADX INFO: renamed from: qK */
    public static C13618g m63360qK() {
        return a.f58760RS;
    }

    /* JADX INFO: renamed from: a */
    public final void m63361a(InterfaceC13617f interfaceC13617f) {
        this.f58759RR.add(interfaceC13617f);
    }

    /* JADX INFO: renamed from: b */
    public final void m63362b(InterfaceC13617f interfaceC13617f) {
        if (interfaceC13617f != null) {
            this.f58759RR.remove(interfaceC13617f);
        }
    }

    /* JADX INFO: renamed from: qL */
    public final void m63363qL() {
        Iterator<InterfaceC13617f> it = this.f58759RR.iterator();
        while (it.hasNext()) {
            it.next().show();
        }
    }

    /* JADX INFO: renamed from: qM */
    public final void m63364qM() {
        Iterator<InterfaceC13617f> it = this.f58759RR.iterator();
        while (it.hasNext()) {
            it.next().dismiss();
        }
    }
}
