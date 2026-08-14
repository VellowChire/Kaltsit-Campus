package com.kwad.components.core.p974c;

import com.kwad.sdk.core.response.model.AdResultData;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.components.core.c.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13579f {

    /* JADX INFO: renamed from: Pv */
    private Map<Integer, AdResultData> f58559Pv = new ConcurrentHashMap();

    /* JADX INFO: renamed from: Pw */
    private AtomicInteger f58560Pw = new AtomicInteger(0);

    /* JADX INFO: renamed from: Px */
    private Map<Integer, InterfaceC13581h> f58561Px = new ConcurrentHashMap();

    /* JADX INFO: renamed from: Py */
    private AtomicInteger f58562Py = new AtomicInteger(0);

    /* JADX INFO: renamed from: com.kwad.components.core.c.f$a */
    public static class a {

        /* JADX INFO: renamed from: Pz */
        static C13579f f58563Pz = new C13579f();
    }

    /* JADX INFO: renamed from: oU */
    public static C13579f m63023oU() {
        return a.f58563Pz;
    }

    /* JADX INFO: renamed from: l */
    public final int m63027l(AdResultData adResultData) {
        if (adResultData == null) {
            return 0;
        }
        int iIncrementAndGet = this.f58560Pw.incrementAndGet();
        this.f58559Pv.put(Integer.valueOf(iIncrementAndGet), adResultData);
        return iIncrementAndGet;
    }

    /* JADX INFO: renamed from: d */
    public final AdResultData m63025d(int i, boolean z) {
        AdResultData adResultData = this.f58559Pv.get(Integer.valueOf(i));
        this.f58559Pv.remove(Integer.valueOf(i));
        return adResultData;
    }

    /* JADX INFO: renamed from: a */
    public final int m63024a(InterfaceC13581h interfaceC13581h) {
        int iIncrementAndGet = this.f58562Py.incrementAndGet();
        this.f58561Px.put(Integer.valueOf(iIncrementAndGet), interfaceC13581h);
        return iIncrementAndGet;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC13581h m63026e(int i, boolean z) {
        InterfaceC13581h interfaceC13581h = this.f58561Px.get(Integer.valueOf(i));
        this.f58561Px.remove(Integer.valueOf(i));
        return interfaceC13581h;
    }
}
