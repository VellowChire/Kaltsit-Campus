package com.kwad.sdk.core.network;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.h */
/* JADX INFO: loaded from: classes5.dex */
public class C15088h {
    private static volatile C15088h aTu;
    private List<a> aTt = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.kwad.sdk.core.network.h$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo60548a(InterfaceC15086f interfaceC15086f, int i);
    }

    /* JADX INFO: renamed from: Mg */
    public static C15088h m68625Mg() {
        if (aTu == null) {
            synchronized (C15088h.class) {
                try {
                    if (aTu == null) {
                        aTu = new C15088h();
                    }
                } finally {
                }
            }
        }
        return aTu;
    }

    private C15088h() {
    }

    /* JADX INFO: renamed from: a */
    public final void m68626a(a aVar) {
        this.aTt.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m68627b(InterfaceC15086f interfaceC15086f, int i) {
        Iterator<a> it = this.aTt.iterator();
        while (it.hasNext()) {
            it.next().mo60548a(interfaceC15086f, i);
        }
    }
}
