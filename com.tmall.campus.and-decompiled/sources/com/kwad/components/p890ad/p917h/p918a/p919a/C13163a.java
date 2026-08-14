package com.kwad.components.p890ad.p917h.p918a.p919a;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.ad.h.a.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13163a implements InterfaceC15240a {

    /* JADX INFO: renamed from: re */
    private InterfaceC15242c f55791re;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerPlayStateResetListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f55791re = interfaceC15242c;
    }

    /* JADX INFO: renamed from: ga */
    public final void m60093ga() {
        InterfaceC15242c interfaceC15242c = this.f55791re;
        if (interfaceC15242c != null) {
            interfaceC15242c.mo64925b(null);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f55791re = null;
    }
}
