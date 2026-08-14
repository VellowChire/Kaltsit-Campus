package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.config.net.C13692e;
import com.kwad.components.core.innerEc.live.config.net.C13693f;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ic */
/* JADX INFO: loaded from: classes5.dex */
public final class C14775ic implements InterfaceC14990d<C13692e> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67671a((C13692e) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67672b((C13692e) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67671a(C13692e c13692e, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13692e.f59126Up = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("playUrls");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C13693f c13693f = new C13693f();
                c13693f.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                c13692e.f59126Up.add(c13693f);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67672b(C13692e c13692e, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "playUrls", c13692e.f59126Up);
        return jSONObject;
    }
}
