package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bi */
/* JADX INFO: loaded from: classes5.dex */
public final class C14069bi implements InterfaceC15240a {
    private final a arO;

    /* JADX INFO: renamed from: re */
    private InterfaceC15242c f59469re;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bi$a */
    public interface a {
        /* JADX INFO: renamed from: uB */
        void mo64281uB();
    }

    public C14069bi(a aVar) {
        this.arO = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "unregisterBackClickListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f59469re = interfaceC15242c;
        a aVar = this.arO;
        if (aVar != null) {
            aVar.mo64281uB();
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f59469re = null;
    }
}
