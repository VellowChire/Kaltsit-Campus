package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14058ay;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.oh */
/* JADX INFO: loaded from: classes5.dex */
public final class C14942oh implements InterfaceC14990d<C14058ay.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68005a((C14058ay.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68006b((C14058ay.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68005a(C14058ay.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aru = jSONObject.optString("windowFocusEvent");
        if (JSONObject.NULL.toString().equals(aVar.aru)) {
            aVar.aru = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68006b(C14058ay.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.aru;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "windowFocusEvent", aVar.aru);
        }
        return jSONObject;
    }
}
