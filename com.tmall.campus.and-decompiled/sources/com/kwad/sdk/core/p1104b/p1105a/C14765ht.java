package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.p988a.C13657o;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ht */
/* JADX INFO: loaded from: classes5.dex */
public final class C14765ht implements InterfaceC14990d<C13657o.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67651a((C13657o.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67652b((C13657o.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67651a(C13657o.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f58874TM = jSONObject.optString("kwaiUID");
        if (JSONObject.NULL.toString().equals(aVar.f58874TM)) {
            aVar.f58874TM = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67652b(C13657o.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.f58874TM;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "kwaiUID", aVar.f58874TM);
        }
        return jSONObject;
    }
}
