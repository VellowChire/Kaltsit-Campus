package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import com.kwad.sdk.crash.online.monitor.p1144a.C15292c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ix */
/* JADX INFO: loaded from: classes5.dex */
public final class C14796ix implements InterfaceC14990d<C15292c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67713a((C15292c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67714b((C15292c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67713a(C15292c c15292c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C15290a c15290a = new C15290a();
        c15292c.bfC = c15290a;
        c15290a.parseJson(jSONObject.optJSONObject("blockConfig"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67714b(C15292c c15292c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.m70816a(jSONObject, "blockConfig", c15292c.bfC);
        return jSONObject;
    }
}
