package com.kwad.components.core.webview.tachikoma;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14104b implements InterfaceC15240a {
    private a asf;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b$a */
    public interface a {
        /* JADX INFO: renamed from: eU */
        void mo60320eU();
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14104b(a aVar) {
        this.asf = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "cardImpression";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        a aVar = this.asf;
        if (aVar != null) {
            aVar.mo60320eU();
        }
    }
}
