package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15566au;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C14091v implements InterfaceC15240a {

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.v$b */
    @KsJson
    public static class b extends C15131a {
        public String packageName;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "startApp";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        b bVar = new b();
        try {
            bVar.parseJson(new JSONObject(str));
        } catch (Exception unused) {
        }
        a aVar = new a();
        aVar.apQ = C15566au.m71038az(ServiceProvider.getContext(), bVar.packageName);
        interfaceC15242c.mo64925b(aVar);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.v$a */
    public static class a extends C15131a {
        public boolean apQ;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "isStarted", this.apQ);
            return jSONObject;
        }
    }
}
