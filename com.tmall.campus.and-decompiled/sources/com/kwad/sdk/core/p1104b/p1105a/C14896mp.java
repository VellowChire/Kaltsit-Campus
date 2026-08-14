package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.wrapper.C15667l;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.mp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14896mp implements InterfaceC14990d<C15667l.a.C26174a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67913a((C15667l.a.C26174a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67914b((C15667l.a.C26174a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67913a(C15667l.a.C26174a c26174a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c26174a.buh = jSONObject.optString("s_cn");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c26174a.buh)) {
            c26174a.buh = "";
        }
        c26174a.bui = jSONObject.optString("s_mn");
        if (obj.toString().equals(c26174a.bui)) {
            c26174a.bui = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67914b(C15667l.a.C26174a c26174a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c26174a.buh;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "s_cn", c26174a.buh);
        }
        String str2 = c26174a.bui;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "s_mn", c26174a.bui);
        }
        return jSONObject;
    }
}
