package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14049ap;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hg */
/* JADX INFO: loaded from: classes5.dex */
public final class C14752hg implements InterfaceC14990d<C14049ap.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67625a((C14049ap.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67626b((C14049ap.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67625a(C14049ap.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aqZ = jSONObject.optString("adTemplate");
        if (JSONObject.NULL.toString().equals(aVar.aqZ)) {
            aVar.aqZ = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67626b(C14049ap.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.aqZ;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "adTemplate", aVar.aqZ);
        }
        return jSONObject;
    }
}
