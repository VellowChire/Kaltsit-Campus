package com.kwad.components.core.request;

import com.kwad.sdk.service.ServiceProvider;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.request.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13939b {
    private final List<a> ajE;

    /* JADX INFO: renamed from: com.kwad.components.core.request.b$a */
    public interface a {
        /* JADX INFO: renamed from: vS */
        void mo64624vS();
    }

    public /* synthetic */ C13939b(byte b2) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.request.b$b */
    public static class b {
        private static final C13939b ajF = new C13939b(0);
    }

    /* JADX INFO: renamed from: vQ */
    public static C13939b m64620vQ() {
        return b.ajF;
    }

    private C13939b() {
        this.ajE = new CopyOnWriteArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m64621a(a aVar) {
        this.ajE.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m64622b(a aVar) {
        this.ajE.remove(aVar);
    }

    /* JADX INFO: renamed from: vR */
    public final void m64623vR() {
        for (a aVar : this.ajE) {
            if (aVar != null) {
                try {
                    aVar.mo64624vS();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }
    }
}
