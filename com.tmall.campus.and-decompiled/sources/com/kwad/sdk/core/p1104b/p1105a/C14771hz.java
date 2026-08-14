package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.p988a.C13646d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hz */
/* JADX INFO: loaded from: classes5.dex */
public final class C14771hz implements InterfaceC14990d<C13646d.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67663a((C13646d.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67664b((C13646d.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67663a(C13646d.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f58865TE = jSONObject.optBoolean("liveEnd");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67664b(C13646d.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = aVar.f58865TE;
        if (z) {
            C15548ac.putValue(jSONObject, "liveEnd", z);
        }
        return jSONObject;
    }
}
