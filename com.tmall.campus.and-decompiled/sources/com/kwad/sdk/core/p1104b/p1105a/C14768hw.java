package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.config.net.C13690c;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hw */
/* JADX INFO: loaded from: classes5.dex */
public final class C14768hw implements InterfaceC14990d<C13690c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67657a((C13690c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67658b((C13690c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67657a(C13690c c13690c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13690c.name = jSONObject.optString("name");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13690c.name)) {
            c13690c.name = "";
        }
        c13690c.f59120Uj = jSONObject.optString("hearIcon");
        if (obj.toString().equals(c13690c.f59120Uj)) {
            c13690c.f59120Uj = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67658b(C13690c c13690c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13690c.name;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "name", c13690c.name);
        }
        String str2 = c13690c.f59120Uj;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "hearIcon", c13690c.f59120Uj);
        }
        return jSONObject;
    }
}
