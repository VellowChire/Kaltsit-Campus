package com.kwad.components.core.innerEc.live.p988a;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C13656n implements InterfaceC15240a {

    /* JADX INFO: renamed from: TL */
    private final a f58873TL;

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.n$a */
    public interface a {
        /* JADX INFO: renamed from: rx */
        void mo63489rx();
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C13656n(a aVar) {
        this.f58873TL = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "showSoftInput";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        a aVar = this.f58873TL;
        if (aVar != null) {
            aVar.mo63489rx();
        }
    }
}
