package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.config.net.C13688a;
import com.kwad.components.core.innerEc.live.config.net.C13689b;
import com.kwad.components.core.innerEc.live.config.net.C13694g;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ig */
/* JADX INFO: loaded from: classes5.dex */
public final class C14779ig implements InterfaceC14990d<C13694g> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67679a((C13694g) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67680b((C13694g) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67679a(C13694g c13694g, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C13689b c13689b = new C13689b();
        c13694g.f59128Ur = c13689b;
        c13689b.parseJson(jSONObject.optJSONObject("startPlayInfoFromLive"));
        C13688a c13688a = new C13688a();
        c13694g.f59129Us = c13688a;
        c13688a.parseJson(jSONObject.optJSONObject("startPlayInfoFromLiveExt"));
        c13694g.f59130Ut = jSONObject.optInt("liveErrorCode");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67680b(C13694g c13694g, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.m70816a(jSONObject, "startPlayInfoFromLive", c13694g.f59128Ur);
        C15548ac.m70816a(jSONObject, "startPlayInfoFromLiveExt", c13694g.f59129Us);
        int i = c13694g.f59130Ut;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "liveErrorCode", i);
        }
        return jSONObject;
    }
}
