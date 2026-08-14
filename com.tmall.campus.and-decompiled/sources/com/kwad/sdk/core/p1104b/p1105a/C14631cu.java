package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14137g;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cu */
/* JADX INFO: loaded from: classes5.dex */
public final class C14631cu implements InterfaceC14990d<C14137g> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67400a((C14137g) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67401b((C14137g) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67400a(C14137g c14137g, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14137g.f59494QY = jSONObject.optString("payload");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14137g.f59494QY)) {
            c14137g.f59494QY = "";
        }
        c14137g.actionType = jSONObject.optInt("actionType");
        c14137g.apo = jSONObject.optInt("adCacheId");
        c14137g.f59493PC = jSONObject.optString("creativeId");
        if (obj.toString().equals(c14137g.f59493PC)) {
            c14137g.f59493PC = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67401b(C14137g c14137g, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14137g.f59494QY;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "payload", c14137g.f59494QY);
        }
        int i = c14137g.actionType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "actionType", i);
        }
        int i2 = c14137g.apo;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "adCacheId", i2);
        }
        String str2 = c14137g.f59493PC;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "creativeId", c14137g.f59493PC);
        }
        return jSONObject;
    }
}
