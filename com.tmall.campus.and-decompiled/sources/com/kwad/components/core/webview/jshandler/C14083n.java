package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C14083n implements InterfaceC15240a {
    C15229b apJ;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14083n(C15229b c15229b) {
        this.apJ = c15229b;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "cancelAppDownloadForAd";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            C15003a.m68352ew(C15136e.m69168eO(m65132a(aVar)).adConversionInfo.appDownloadUrl);
            interfaceC15242c.mo64925b(null);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            interfaceC15242c.onError(-1, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private AdTemplate m65132a(a aVar) {
        AdTemplate adTemplate = aVar.adTemplate;
        return adTemplate != null ? adTemplate : this.apJ.m69503dU(aVar.f59480PC);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.n$a */
    public static class a implements InterfaceC14555b {

        /* JADX INFO: renamed from: PC */
        public String f59480PC;
        public AdTemplate adTemplate;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f59480PC = jSONObject.optString("creativeId");
            try {
                if (jSONObject.has("adTemplate")) {
                    String string = jSONObject.getString("adTemplate");
                    if (this.adTemplate == null) {
                        this.adTemplate = new AdTemplate();
                    }
                    this.adTemplate.parseJson(new JSONObject(string));
                }
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.m70816a(jSONObject, "adTemplate", this.adTemplate);
            C15548ac.putValue(jSONObject, "creativeId", this.f59480PC);
            return jSONObject;
        }
    }
}
