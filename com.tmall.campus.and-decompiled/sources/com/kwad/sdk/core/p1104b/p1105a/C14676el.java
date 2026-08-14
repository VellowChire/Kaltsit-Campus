package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.draw.p901a.C13067e;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.el */
/* JADX INFO: loaded from: classes5.dex */
public final class C14676el implements InterfaceC14990d<C13067e> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67479a((C13067e) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67480b((C13067e) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67479a(C13067e c13067e, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13067e.status = jSONObject.optInt("status");
        c13067e.materialType = jSONObject.optInt("material_type");
        c13067e.materialUrl = jSONObject.optString("material_url");
        if (JSONObject.NULL.toString().equals(c13067e.materialUrl)) {
            c13067e.materialUrl = "";
        }
        c13067e.f55093dP = jSONObject.optLong("resource_load_time_ms");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67480b(C13067e c13067e, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13067e.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        int i2 = c13067e.materialType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "material_type", i2);
        }
        String str = c13067e.materialUrl;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "material_url", c13067e.materialUrl);
        }
        long j = c13067e.f55093dP;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "resource_load_time_ms", j);
        }
        return jSONObject;
    }
}
