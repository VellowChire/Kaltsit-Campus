package com.kwad.components.offline.p1057e.p1058a;

import com.kwad.components.offline.api.p1051tk.IOfflineTKCallHandler;
import com.kwad.sdk.components.InterfaceC14526q;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14243g implements IOfflineTKCallHandler {
    private final InterfaceC14526q ayv;

    public C14243g(InterfaceC14526q interfaceC14526q) {
        this.ayv = interfaceC14526q;
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineTKCallHandler
    public final void callJS(String str) {
        InterfaceC14526q interfaceC14526q = this.ayv;
        if (interfaceC14526q != null) {
            interfaceC14526q.callJS(str);
        }
    }
}
