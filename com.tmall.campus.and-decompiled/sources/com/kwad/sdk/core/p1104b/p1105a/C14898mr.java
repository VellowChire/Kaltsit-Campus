package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15446d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.mr */
/* JADX INFO: loaded from: classes5.dex */
public final class C14898mr implements InterfaceC14990d<C15446d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67917a((C15446d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67918b((C15446d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67917a(C15446d c15446d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15446d.name = jSONObject.optString("name");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15446d.name)) {
            c15446d.name = "";
        }
        c15446d.bnC = jSONObject.optString("detect_info");
        if (obj.toString().equals(c15446d.bnC)) {
            c15446d.bnC = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67918b(C15446d c15446d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15446d.name;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "name", c15446d.name);
        }
        String str2 = c15446d.bnC;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "detect_info", c15446d.bnC);
        }
        return jSONObject;
    }
}
