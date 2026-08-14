package com.beizi.fusion;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.beizi.fusion.de */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6142de extends AbstractC6166eb {
    public AbstractC6142de(Runnable runnable) {
        super(runnable);
    }

    @Override // com.beizi.fusion.AbstractC6166eb
    /* JADX INFO: renamed from: b */
    public ScheduledExecutorService mo19405b() {
        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(null);
        if (interfaceC6251hb instanceof C6178en) {
            return ((C6178en) interfaceC6251hb).m21094c();
        }
        return null;
    }
}
