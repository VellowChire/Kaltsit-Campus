package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1163a.C15440b;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nb */
/* JADX INFO: loaded from: classes5.dex */
public final class C14909nb implements InterfaceC14990d<C15440b.b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67939a((C15440b.b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67940b((C15440b.b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67939a(C15440b.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.name = jSONObject.optString("name");
        if (JSONObject.NULL.toString().equals(bVar.name)) {
            bVar.name = "";
        }
        bVar.bns = jSONObject.optBoolean("isStatic");
        bVar.bnt = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("paramList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C15440b.a aVar = new C15440b.a();
                aVar.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                bVar.bnt.add(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67940b(C15440b.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = bVar.name;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "name", bVar.name);
        }
        boolean z = bVar.bns;
        if (z) {
            C15548ac.putValue(jSONObject, "isStatic", z);
        }
        C15548ac.putValue(jSONObject, "paramList", bVar.bnt);
        return jSONObject;
    }
}
