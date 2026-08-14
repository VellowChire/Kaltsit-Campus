package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1163a.C15440b;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jy */
/* JADX INFO: loaded from: classes5.dex */
public final class C14824jy implements InterfaceC14990d<C15440b.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67769a((C15440b.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67770b((C15440b.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67769a(C15440b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bnl = jSONObject.optString("typeStr");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.bnl)) {
            aVar.bnl = "";
        }
        aVar.bnm = jSONObject.optString("valueStr");
        if (obj.toString().equals(aVar.bnm)) {
            aVar.bnm = "";
        }
        aVar.bnn = jSONObject.optString("listValueType");
        if (obj.toString().equals(aVar.bnn)) {
            aVar.bnn = "";
        }
        aVar.bno = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("valueStrList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                aVar.bno.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        aVar.fieldName = jSONObject.optString("fieldName");
        Object obj2 = JSONObject.NULL;
        if (obj2.toString().equals(aVar.fieldName)) {
            aVar.fieldName = "";
        }
        aVar.className = jSONObject.optString("className");
        if (obj2.toString().equals(aVar.className)) {
            aVar.className = "";
        }
        aVar.bnp = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("childParamList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                C15440b.a aVar2 = new C15440b.a();
                aVar2.parseJson(jSONArrayOptJSONArray2.optJSONObject(i2));
                aVar.bnp.add(aVar2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67770b(C15440b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.bnl;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "typeStr", aVar.bnl);
        }
        String str2 = aVar.bnm;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "valueStr", aVar.bnm);
        }
        String str3 = aVar.bnn;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "listValueType", aVar.bnn);
        }
        C15548ac.putValue(jSONObject, "valueStrList", aVar.bno);
        String str4 = aVar.fieldName;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "fieldName", aVar.fieldName);
        }
        String str5 = aVar.className;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "className", aVar.className);
        }
        C15548ac.putValue(jSONObject, "childParamList", aVar.bnp);
        return jSONObject;
    }
}
