package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.av */
/* JADX INFO: loaded from: classes5.dex */
public final class C14055av implements InterfaceC15240a {
    private InterfaceC15242c apx;
    private b arp;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.av$a */
    @KsJson
    public static final class a extends C15131a implements InterfaceC14555b {
        public int status;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.av$b */
    public interface b {
        /* JADX INFO: renamed from: uA */
        void mo64280uA();
    }

    public C14055av(b bVar) {
        this.arp = bVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerBackClickListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
        b bVar = this.arp;
        if (bVar != null) {
            bVar.mo64280uA();
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
    }

    /* JADX INFO: renamed from: yw */
    public final void m65083yw() {
        if (this.apx != null) {
            a aVar = new a();
            aVar.status = 1;
            this.apx.mo64925b(aVar);
        }
    }
}
