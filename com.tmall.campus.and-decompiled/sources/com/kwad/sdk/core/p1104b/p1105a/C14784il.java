package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.p1095h.C14491a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.il */
/* JADX INFO: loaded from: classes5.dex */
public final class C14784il implements InterfaceC14990d<C14491a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67689a((C14491a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67690b((C14491a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67689a(C14491a c14491a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14491a.aKA = jSONObject.optString("origin_url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14491a.aKA)) {
            c14491a.aKA = "";
        }
        c14491a.aKB = jSONObject.optString("final_url");
        if (obj.toString().equals(c14491a.aKB)) {
            c14491a.aKB = "";
        }
        c14491a.aKs = jSONObject.optString("error_name");
        if (obj.toString().equals(c14491a.aKs)) {
            c14491a.aKs = "";
        }
        c14491a.aKC = jSONObject.optString("macro_type");
        if (obj.toString().equals(c14491a.aKC)) {
            c14491a.aKC = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67690b(C14491a c14491a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14491a.aKA;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "origin_url", c14491a.aKA);
        }
        String str2 = c14491a.aKB;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "final_url", c14491a.aKB);
        }
        String str3 = c14491a.aKs;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "error_name", c14491a.aKs);
        }
        String str4 = c14491a.aKC;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "macro_type", c14491a.aKC);
        }
        return jSONObject;
    }
}
