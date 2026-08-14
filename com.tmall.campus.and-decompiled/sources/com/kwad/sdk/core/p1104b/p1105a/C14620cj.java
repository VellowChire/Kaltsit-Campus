package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14135e;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14620cj implements InterfaceC14990d<C14135e> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67378a((C14135e) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67379b((C14135e) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67378a(C14135e c14135e, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14135e.height = jSONObject.optInt("height");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67379b(C14135e c14135e, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14135e.height;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "height", i);
        }
        return jSONObject;
    }
}
