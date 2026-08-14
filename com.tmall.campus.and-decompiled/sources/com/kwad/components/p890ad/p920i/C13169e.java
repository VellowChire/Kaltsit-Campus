package com.kwad.components.p890ad.p920i;

import com.kwad.components.p890ad.p892b.p893a.InterfaceC13028b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.ad.i.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13169e {

    /* JADX INFO: renamed from: rR */
    private final AtomicBoolean f55838rR;

    /* JADX INFO: renamed from: rS */
    private final List<InterfaceC13028b> f55839rS;

    public /* synthetic */ C13169e(byte b) {
        this();
    }

    private C13169e() {
        this.f55838rR = new AtomicBoolean();
        this.f55839rS = new CopyOnWriteArrayList();
    }

    /* JADX INFO: renamed from: X */
    public final boolean m60143X() {
        return this.f55838rR.get();
    }

    /* JADX INFO: renamed from: a */
    public final void m60144a(InterfaceC13028b interfaceC13028b) {
        if (interfaceC13028b != null) {
            this.f55839rS.add(interfaceC13028b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m60145b(InterfaceC13028b interfaceC13028b) {
        if (interfaceC13028b != null) {
            this.f55839rS.remove(interfaceC13028b);
        }
    }

    /* JADX INFO: renamed from: gm */
    public final void m60146gm() {
        this.f55838rR.set(true);
        Iterator<InterfaceC13028b> it = this.f55839rS.iterator();
        while (it.hasNext()) {
            it.next().mo59041Y();
        }
    }

    /* JADX INFO: renamed from: go */
    public final void m60147go() {
        this.f55838rR.set(false);
        Iterator<InterfaceC13028b> it = this.f55839rS.iterator();
        while (it.hasNext()) {
            it.next().mo59042Z();
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.i.e$a */
    public static class a {

        /* JADX INFO: renamed from: rT */
        private static final C13169e f55840rT = new C13169e(0);
    }

    /* JADX INFO: renamed from: gq */
    public static C13169e m60142gq() {
        return a.f55840rT;
    }
}
