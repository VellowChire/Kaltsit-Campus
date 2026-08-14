package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14149s;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lr */
/* JADX INFO: loaded from: classes5.dex */
public final class C14871lr implements InterfaceC14990d<C14149s> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67863a((C14149s) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67864b((C14149s) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67863a(C14149s c14149s, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14149s.templateId = jSONObject.optString("templateId");
        if (JSONObject.NULL.toString().equals(c14149s.templateId)) {
            c14149s.templateId = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67864b(C14149s c14149s, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14149s.templateId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "templateId", c14149s.templateId);
        }
        return jSONObject;
    }
}
