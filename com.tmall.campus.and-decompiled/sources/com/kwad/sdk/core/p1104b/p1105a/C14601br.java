package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14133c;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.br */
/* JADX INFO: loaded from: classes5.dex */
public final class C14601br implements InterfaceC14990d<C14133c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67340a((C14133c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67341b((C14133c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67340a(C14133c c14133c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14133c.auj = jSONObject.optInt("showCount", new Integer("0").intValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67341b(C14133c c14133c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "showCount", c14133c.auj);
        return jSONObject;
    }
}
