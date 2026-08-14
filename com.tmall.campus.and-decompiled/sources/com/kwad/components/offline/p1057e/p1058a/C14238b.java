package com.kwad.components.offline.p1057e.p1058a;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.p1051tk.jsbridge.IOfflineCompoBridgeHandler;
import com.kwad.components.offline.api.p1051tk.jsbridge.IOfflineCompoCallBackFunction;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.utils.C15571az;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14238b implements IOfflineCompoBridgeHandler {
    private final InterfaceC15240a ayn;

    public C14238b(InterfaceC15240a interfaceC15240a) {
        C15571az.checkNotNull(interfaceC15240a);
        this.ayn = interfaceC15240a;
    }

    @Override // com.kwad.components.offline.api.p1051tk.jsbridge.IOfflineCompoBridgeHandler
    @NonNull
    public final String getKey() {
        return this.ayn.getKey();
    }

    @Override // com.kwad.components.offline.api.p1051tk.jsbridge.IOfflineCompoBridgeHandler
    public final void handleJsCall(String str, @NonNull IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction) {
        this.ayn.mo59961a(str, new C14237a(iOfflineCompoCallBackFunction));
    }

    @Override // com.kwad.components.offline.api.p1051tk.jsbridge.IOfflineCompoBridgeHandler
    public final void onDestroy() {
        this.ayn.onDestroy();
    }
}
