package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.config.net.C13696i;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.oj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14944oj implements InterfaceC14990d<C13696i> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68009a((C13696i) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68010b((C13696i) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68009a(C13696i c13696i, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13696i.f59133Uw = jSONObject.optString("serverGroupPath");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13696i.f59133Uw)) {
            c13696i.f59133Uw = "";
        }
        c13696i.f59134Ux = jSONObject.optString("enableWss");
        if (obj.toString().equals(c13696i.f59134Ux)) {
            c13696i.f59134Ux = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68010b(C13696i c13696i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13696i.f59133Uw;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "serverGroupPath", c13696i.f59133Uw);
        }
        String str2 = c13696i.f59134Ux;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "enableWss", c13696i.f59134Ux);
        }
        return jSONObject;
    }
}
