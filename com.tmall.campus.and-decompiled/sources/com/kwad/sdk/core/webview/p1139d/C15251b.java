package com.kwad.sdk.core.webview.p1139d;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.request.C15259b;
import com.kwad.sdk.core.webview.request.WebCardGetDataResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15251b implements InterfaceC15240a {
    private InterfaceC15242c bde;

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.d.b$a */
    @KsJson
    public static final class a extends C15131a implements InterfaceC14555b {
        public String method;
        public String params;
        public String url;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "requestData";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.bde = interfaceC15242c;
        a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(str));
            m69580a(aVar);
        } catch (JSONException e) {
            InterfaceC15242c interfaceC15242c2 = this.bde;
            if (interfaceC15242c2 != null) {
                interfaceC15242c2.onError(-1, "data parse json error.");
            }
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m69580a(a aVar) {
        new C15259b().m69585a(aVar, new C15259b.a() { // from class: com.kwad.sdk.core.webview.d.b.1
            @Override // com.kwad.sdk.core.webview.request.C15259b.a
            public final void onError(int i, String str) {
                if (C15251b.this.bde != null) {
                    C15251b.this.bde.onError(i, str);
                }
            }

            @Override // com.kwad.sdk.core.webview.request.C15259b.a
            /* JADX INFO: renamed from: a */
            public final void mo69581a(@NonNull WebCardGetDataResponse webCardGetDataResponse) {
                if (C15251b.this.bde != null) {
                    C15251b.this.bde.mo64925b(webCardGetDataResponse);
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.bde = null;
    }
}
