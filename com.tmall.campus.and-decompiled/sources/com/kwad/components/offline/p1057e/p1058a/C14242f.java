package com.kwad.components.offline.p1057e.p1058a;

import com.kwad.components.offline.api.p1051tk.jsbridge.IOfflineCompoTKBridgeHandler;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15246g;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C14242f implements IOfflineCompoTKBridgeHandler {
    private final InterfaceC15246g ayu;

    public C14242f(InterfaceC15246g interfaceC15246g) {
        this.ayu = interfaceC15246g;
    }

    @Override // com.kwad.components.offline.api.p1051tk.jsbridge.IOfflineCompoTKBridgeHandler
    public final void callTKBridge(String str) {
        InterfaceC15246g interfaceC15246g = this.ayu;
        if (interfaceC15246g != null) {
            interfaceC15246g.callTKBridge(str);
        }
    }
}
