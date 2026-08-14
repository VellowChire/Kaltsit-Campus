package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.reward.p948k.C13314f;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ct */
/* JADX INFO: loaded from: classes5.dex */
public final class C14630ct implements InterfaceC14990d<C13314f.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67398a((C13314f.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67399b((C13314f.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67398a(C13314f.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f56777BY = jSONObject.optBoolean("forceClose");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67399b(C13314f.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = aVar.f56777BY;
        if (z) {
            C15548ac.putValue(jSONObject, "forceClose", z);
        }
        return jSONObject;
    }
}
