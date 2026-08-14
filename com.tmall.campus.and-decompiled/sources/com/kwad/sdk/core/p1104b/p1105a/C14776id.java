package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.config.net.C13693f;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.id */
/* JADX INFO: loaded from: classes5.dex */
public final class C14776id implements InterfaceC14990d<C13693f> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67673a((C13693f) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67674b((C13693f) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67673a(C13693f c13693f, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13693f.f59127Uq = jSONObject.optBoolean("freeTrafficCdn");
        c13693f.cdn = jSONObject.optString("cdn");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13693f.cdn)) {
            c13693f.cdn = "";
        }
        c13693f.url = jSONObject.optString("url");
        if (obj.toString().equals(c13693f.url)) {
            c13693f.url = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67674b(C13693f c13693f, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = c13693f.f59127Uq;
        if (z) {
            C15548ac.putValue(jSONObject, "freeTrafficCdn", z);
        }
        String str = c13693f.cdn;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "cdn", c13693f.cdn);
        }
        String str2 = c13693f.url;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "url", c13693f.url);
        }
        return jSONObject;
    }
}
