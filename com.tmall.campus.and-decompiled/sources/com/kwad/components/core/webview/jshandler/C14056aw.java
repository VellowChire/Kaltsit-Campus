package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.aw */
/* JADX INFO: loaded from: classes5.dex */
public final class C14056aw implements InterfaceC15240a {
    private InterfaceC15242c apx;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerDeeplinkListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
    }

    public final void onSuccess() {
        InterfaceC15242c interfaceC15242c = this.apx;
        if (interfaceC15242c != null) {
            interfaceC15242c.mo64925b(null);
        }
    }

    public final void onFailed() {
        InterfaceC15242c interfaceC15242c = this.apx;
        if (interfaceC15242c != null) {
            interfaceC15242c.onError(-1, "deep link error");
        }
    }
}
