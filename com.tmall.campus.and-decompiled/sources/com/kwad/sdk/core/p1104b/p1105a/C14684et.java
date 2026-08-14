package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.config.net.C13688a;
import com.kwad.components.core.innerEc.live.config.net.C13690c;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.et */
/* JADX INFO: loaded from: classes5.dex */
public final class C14684et implements InterfaceC14990d<C13688a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67495a((C13688a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67496b((C13688a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67495a(C13688a c13688a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C13690c c13690c = new C13690c();
        c13688a.f59116Uf = c13690c;
        c13690c.parseJson(jSONObject.optJSONObject("authorInfo"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67496b(C13688a c13688a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.m70816a(jSONObject, "authorInfo", c13688a.f59116Uf);
        return jSONObject;
    }
}
