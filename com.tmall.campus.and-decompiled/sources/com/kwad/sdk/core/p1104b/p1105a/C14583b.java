package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.C15449d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14583b implements InterfaceC14990d<C15449d.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67304a((C15449d.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67305b((C15449d.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67304a(C15449d.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bmT = jSONObject.optString("originalActStr");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.bmT)) {
            aVar.bmT = "";
        }
        aVar.bmU = jSONObject.optString("targetField");
        if (obj.toString().equals(aVar.bmU)) {
            aVar.bmU = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67305b(C15449d.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.bmT;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "originalActStr", aVar.bmT);
        }
        String str2 = aVar.bmU;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "targetField", aVar.bmU);
        }
        return jSONObject;
    }
}
