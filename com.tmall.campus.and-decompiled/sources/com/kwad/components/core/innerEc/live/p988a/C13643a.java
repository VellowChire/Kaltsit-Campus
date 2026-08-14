package com.kwad.components.core.innerEc.live.p988a;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13643a implements InterfaceC15240a {

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.a$a */
    @KsJson
    public static final class a extends C15131a implements InterfaceC14555b {

        /* JADX INFO: renamed from: TB */
        public String f58862TB;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getMerchantCookie";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            Map<String, String> mapM63463rj = C13637f.m63463rj();
            a aVar = new a();
            if (mapM63463rj == null) {
                aVar.f58862TB = "";
            } else {
                aVar.f58862TB = C15548ac.parseMap2JSON(mapM63463rj).toString();
            }
            interfaceC15242c.mo64925b(aVar);
        } catch (Exception e) {
            interfaceC15242c.onError(-1, e.getMessage());
        }
    }
}
