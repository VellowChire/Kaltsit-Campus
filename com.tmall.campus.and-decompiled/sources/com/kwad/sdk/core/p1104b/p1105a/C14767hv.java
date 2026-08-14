package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14143m;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hv */
/* JADX INFO: loaded from: classes5.dex */
public final class C14767hv implements InterfaceC14990d<C14143m> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67655a((C14143m) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67656b((C14143m) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67655a(C14143m c14143m, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14143m.aus = jSONObject.optString("landingPageUrl");
        if (JSONObject.NULL.toString().equals(c14143m.aus)) {
            c14143m.aus = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67656b(C14143m c14143m, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14143m.aus;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "landingPageUrl", c14143m.aus);
        }
        return jSONObject;
    }
}
