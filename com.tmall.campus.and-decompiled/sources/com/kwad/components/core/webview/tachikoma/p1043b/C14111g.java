package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14142l;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14111g implements InterfaceC15240a {
    private C14142l atK;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14111g(C14142l c14142l) {
        this.atK = c14142l;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getKsAdExtraData";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14142l c14142l = this.atK;
        if (c14142l != null) {
            interfaceC15242c.mo64925b(c14142l);
        }
    }
}
