package com.kwad.components.core.innerEc.live.p988a;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.innerEc.C13636e;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C13657o implements InterfaceC15240a {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getKwaiUserID";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            a aVar = new a();
            aVar.f58874TM = String.valueOf(C13636e.m63439rf().getUserId());
            interfaceC15242c.mo64925b(aVar);
        } catch (Exception e) {
            interfaceC15242c.onError(-1, e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.o$a */
    @KsJson
    public class a extends C15131a implements InterfaceC14555b {

        /* JADX INFO: renamed from: TM */
        public String f58874TM;

        public a() {
        }
    }
}
