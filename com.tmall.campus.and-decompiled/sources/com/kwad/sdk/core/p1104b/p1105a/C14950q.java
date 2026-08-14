package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.p1091d.C14482b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C14950q implements InterfaceC14990d<C14482b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68021a((C14482b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68022b((C14482b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68021a(C14482b c14482b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14482b.aKs = jSONObject.optString("error_name");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14482b.aKs)) {
            c14482b.aKs = "";
        }
        c14482b.aKt = jSONObject.optString("error_data");
        if (obj.toString().equals(c14482b.aKt)) {
            c14482b.aKt = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68022b(C14482b c14482b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14482b.aKs;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "error_name", c14482b.aKs);
        }
        String str2 = c14482b.aKt;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "error_data", c14482b.aKt);
        }
        return jSONObject;
    }
}
