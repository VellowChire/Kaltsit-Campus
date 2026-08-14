package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.p1041a.C14032e;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lm */
/* JADX INFO: loaded from: classes5.dex */
public final class C14866lm implements InterfaceC14990d<C14032e.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67853a((C14032e.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67854b((C14032e.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67853a(C14032e.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.asc = jSONObject.optString("base64String");
        if (JSONObject.NULL.toString().equals(aVar.asc)) {
            aVar.asc = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67854b(C14032e.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.asc;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "base64String", aVar.asc);
        }
        return jSONObject;
    }
}
