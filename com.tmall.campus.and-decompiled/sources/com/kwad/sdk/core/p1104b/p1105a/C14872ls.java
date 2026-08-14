package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14150t;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ls */
/* JADX INFO: loaded from: classes5.dex */
public final class C14872ls implements InterfaceC14990d<C14150t> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67865a((C14150t) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67866b((C14150t) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67865a(C14150t c14150t, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14150t.message = jSONObject.optString("message");
        if (JSONObject.NULL.toString().equals(c14150t.message)) {
            c14150t.message = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67866b(C14150t c14150t, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14150t.message;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "message", c14150t.message);
        }
        return jSONObject;
    }
}
