package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.video.p1038a.C14000e;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.og */
/* JADX INFO: loaded from: classes5.dex */
public final class C14941og implements InterfaceC14990d<C14000e> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68003a((C14000e) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68004b((C14000e) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68003a(C14000e c14000e, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14000e.aos = jSONObject.optString("vse_msg");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14000e.aos)) {
            c14000e.aos = "";
        }
        c14000e.aot = jSONObject.optString("vse_simple_msg");
        if (obj.toString().equals(c14000e.aot)) {
            c14000e.aot = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68004b(C14000e c14000e, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14000e.aos;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "vse_msg", c14000e.aos);
        }
        String str2 = c14000e.aot;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "vse_simple_msg", c14000e.aot);
        }
        return jSONObject;
    }
}
