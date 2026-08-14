package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14053at;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bi */
/* JADX INFO: loaded from: classes5.dex */
public final class C14592bi implements InterfaceC14990d<C14053at.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67322a((C14053at.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67323b((C14053at.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67322a(C14053at.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f59462id = jSONObject.optInt("id");
        aVar.status = jSONObject.optInt("status");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67323b(C14053at.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.f59462id;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "id", i);
        }
        int i2 = aVar.status;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "status", i2);
        }
        return jSONObject;
    }
}
