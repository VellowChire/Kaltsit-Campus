package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.config.item.C14978i;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gk */
/* JADX INFO: loaded from: classes5.dex */
public final class C14729gk implements InterfaceC14990d<C14978i.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67579a((C14978i.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67580b((C14978i.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67579a(C14978i.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aQZ = jSONObject.optString("imei");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.aQZ)) {
            aVar.aQZ = "";
        }
        aVar.aRa = jSONObject.optString("oaid");
        if (obj.toString().equals(aVar.aRa)) {
            aVar.aRa = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67580b(C14978i.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.aQZ;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "imei", aVar.aQZ);
        }
        String str2 = aVar.aRa;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "oaid", aVar.aRa);
        }
        return jSONObject;
    }
}
