package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.p1041a.C14028a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cl */
/* JADX INFO: loaded from: classes5.dex */
public final class C14622cl implements InterfaceC14990d<C14028a.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67382a((C14028a.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67383b((C14028a.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67382a(C14028a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.arX = jSONObject.optString("android");
        if (JSONObject.NULL.toString().equals(aVar.arX)) {
            aVar.arX = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67383b(C14028a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.arX;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "android", aVar.arX);
        }
        return jSONObject;
    }
}
