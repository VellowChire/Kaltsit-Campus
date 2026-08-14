package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.p1004m.C13769a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C14955v implements InterfaceC14990d<C13769a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68031a((C13769a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68032b((C13769a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68031a(C13769a c13769a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13769a.abi = jSONObject.optInt("currentActiveCount");
        c13769a.abj = jSONObject.optLong("lastForceActiveTimestamp");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68032b(C13769a c13769a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13769a.abi;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "currentActiveCount", i);
        }
        long j = c13769a.abj;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastForceActiveTimestamp", j);
        }
        return jSONObject;
    }
}
