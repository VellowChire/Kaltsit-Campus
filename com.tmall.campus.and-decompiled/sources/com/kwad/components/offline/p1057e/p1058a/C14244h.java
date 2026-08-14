package com.kwad.components.offline.p1057e.p1058a;

import com.kwad.components.offline.api.p1051tk.IOfflineTKRenderListener;
import com.kwad.sdk.components.InterfaceC14528s;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C14244h implements IOfflineTKRenderListener {
    private final InterfaceC14528s ayw;

    public C14244h(InterfaceC14528s interfaceC14528s) {
        this.ayw = interfaceC14528s;
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineTKRenderListener
    public final void onSuccess() {
        InterfaceC14528s interfaceC14528s = this.ayw;
        if (interfaceC14528s != null) {
            interfaceC14528s.onSuccess();
        }
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineTKRenderListener
    public final void onFailed(Throwable th) {
        InterfaceC14528s interfaceC14528s = this.ayw;
        if (interfaceC14528s != null) {
            interfaceC14528s.onFailed(th);
        }
    }
}
