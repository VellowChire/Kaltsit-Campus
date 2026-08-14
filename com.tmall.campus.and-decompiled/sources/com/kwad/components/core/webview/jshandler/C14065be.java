package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.be */
/* JADX INFO: loaded from: classes5.dex */
public final class C14065be implements InterfaceC15240a {
    private InterfaceC15242c apx;
    private a arH = new a();

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.be$a */
    @KsJson
    public static final class a extends C15131a implements InterfaceC14555b {
        public int status;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerVideoListener";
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

    /* JADX INFO: renamed from: cf */
    public final void m65105cf(int i) {
        InterfaceC15242c interfaceC15242c = this.apx;
        if (interfaceC15242c != null) {
            a aVar = this.arH;
            aVar.status = i;
            interfaceC15242c.mo64925b(aVar);
        }
    }
}
