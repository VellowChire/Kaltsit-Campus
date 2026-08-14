package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14156z;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C14120p extends AbstractC14127w {
    private boolean enable = true;

    /* JADX INFO: renamed from: a */
    public final void m65182a(C14156z c14156z) {
        if (this.enable) {
            super.mo61228a((InterfaceC14555b) c14156z);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        super.mo59961a(str, interfaceC15242c);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerVideoProgressListener";
    }
}
