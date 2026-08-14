package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14148r;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14869lp implements InterfaceC14990d<C14148r> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67859a((C14148r) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67860b((C14148r) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67859a(C14148r c14148r, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14148r.auw = jSONObject.optBoolean("userForce");
        c14148r.type = jSONObject.optInt("type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67860b(C14148r c14148r, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = c14148r.auw;
        if (z) {
            C15548ac.putValue(jSONObject, "userForce", z);
        }
        int i = c14148r.type;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "type", i);
        }
        return jSONObject;
    }
}
