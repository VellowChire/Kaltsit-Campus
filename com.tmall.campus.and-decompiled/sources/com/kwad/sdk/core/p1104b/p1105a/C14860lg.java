package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.base.C13676c;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lg */
/* JADX INFO: loaded from: classes5.dex */
public final class C14860lg implements InterfaceC14990d<C13676c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67841a((C13676c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67842b((C13676c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67841a(C13676c c13676c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13676c.f59068Tv = jSONObject.optString("accumulatedWatchCount");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13676c.f59068Tv)) {
            c13676c.f59068Tv = "";
        }
        c13676c.f59069Tw = jSONObject.optString("liteAccumulatedWatchCount");
        if (obj.toString().equals(c13676c.f59069Tw)) {
            c13676c.f59069Tw = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67842b(C13676c c13676c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13676c.f59068Tv;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "accumulatedWatchCount", c13676c.f59068Tv);
        }
        String str2 = c13676c.f59069Tw;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "liteAccumulatedWatchCount", c13676c.f59069Tw);
        }
        return jSONObject;
    }
}
