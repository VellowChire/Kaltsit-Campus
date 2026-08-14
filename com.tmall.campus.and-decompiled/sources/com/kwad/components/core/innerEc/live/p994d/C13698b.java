package com.kwad.components.core.innerEc.live.p994d;

import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13698b {

    /* JADX INFO: renamed from: Xm */
    private final Set<InterfaceC13697a> f59135Xm = new HashSet();

    /* JADX INFO: renamed from: a */
    public final void m63734a(InterfaceC13697a interfaceC13697a) {
        if (interfaceC13697a == null) {
            return;
        }
        this.f59135Xm.add(interfaceC13697a);
    }

    /* JADX INFO: renamed from: b */
    public final void m63735b(InterfaceC13697a interfaceC13697a) {
        if (interfaceC13697a == null) {
            return;
        }
        this.f59135Xm.remove(interfaceC13697a);
    }

    /* JADX INFO: renamed from: sJ */
    public final void m63737sJ() {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.d.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                Iterator it = C13698b.this.f59135Xm.iterator();
                while (it.hasNext()) {
                    ((InterfaceC13697a) it.next()).mo63572aE();
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m63736b(final TKRenderFailReason tKRenderFailReason) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.d.b.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                Iterator it = C13698b.this.f59135Xm.iterator();
                while (it.hasNext()) {
                    ((InterfaceC13697a) it.next()).mo63573sd();
                }
            }
        });
    }
}
