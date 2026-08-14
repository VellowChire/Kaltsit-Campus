package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C14077h implements InterfaceC15240a {

    /* JADX INFO: renamed from: HJ */
    private int f59477HJ;
    private InterfaceC15242c apx;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.h$a */
    @KsJson
    public static class a extends C15131a {
        public int loadType;
    }

    public C14077h(int i) {
        this.f59477HJ = i;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getLoadInfo";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
        m65119cc(this.f59477HJ);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
    }

    /* JADX INFO: renamed from: cc */
    private void m65119cc(int i) {
        if (this.apx == null) {
            return;
        }
        a aVar = new a();
        aVar.loadType = i;
        this.apx.mo64925b(aVar);
    }
}
