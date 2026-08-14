package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.followuser.C13639b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ff */
/* JADX INFO: loaded from: classes5.dex */
public final class C14697ff implements InterfaceC14990d<C13639b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67521a((C13639b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67522b((C13639b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67521a(C13639b c13639b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13639b.f58850Ti = jSONObject.optString("userId");
        if (JSONObject.NULL.toString().equals(c13639b.f58850Ti)) {
            c13639b.f58850Ti = "";
        }
        c13639b.f58851Tj = jSONObject.optBoolean("following");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67522b(C13639b c13639b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13639b.f58850Ti;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "userId", c13639b.f58850Ti);
        }
        boolean z = c13639b.f58851Tj;
        if (z) {
            C15548ac.putValue(jSONObject, "following", z);
        }
        return jSONObject;
    }
}
