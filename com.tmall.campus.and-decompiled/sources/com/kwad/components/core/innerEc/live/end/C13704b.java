package com.kwad.components.core.innerEc.live.end;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.end.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13704b implements InterfaceC13703a {

    /* JADX INFO: renamed from: WZ */
    private final List<InterfaceC13705c> f59144WZ = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: Xa */
    private boolean f59145Xa;

    @Override // com.kwad.components.core.innerEc.live.end.InterfaceC13703a
    /* JADX INFO: renamed from: sD */
    public final boolean mo63745sD() {
        return this.f59145Xa;
    }

    @Override // com.kwad.components.core.innerEc.live.end.InterfaceC13703a
    /* JADX INFO: renamed from: a */
    public final void mo63743a(@NonNull InterfaceC13705c interfaceC13705c) {
        this.f59144WZ.add(interfaceC13705c);
    }

    @Override // com.kwad.components.core.innerEc.live.end.InterfaceC13703a
    /* JADX INFO: renamed from: b */
    public final void mo63744b(@NonNull InterfaceC13705c interfaceC13705c) {
        this.f59144WZ.remove(interfaceC13705c);
    }

    @Override // com.kwad.components.core.innerEc.live.end.InterfaceC13703a
    /* JADX INFO: renamed from: a */
    public final void mo63742a(@NonNull LiveAudienceEndReason liveAudienceEndReason) {
        this.f59145Xa = true;
        Iterator<InterfaceC13705c> it = this.f59144WZ.iterator();
        while (it.hasNext()) {
            it.next().mo63603sg();
        }
    }
}
