package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.reward.model.C13344b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bs */
/* JADX INFO: loaded from: classes5.dex */
public final class C14602bs implements InterfaceC14990d<C13344b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67342a((C13344b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67343b((C13344b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67342a(C13344b c13344b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13344b.f56846mC = jSONObject.optLong("lastShowCardTimeStamp");
        c13344b.f56847mD = jSONObject.optInt("cardShowCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67343b(C13344b c13344b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c13344b.f56846mC;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastShowCardTimeStamp", j);
        }
        int i = c13344b.f56847mD;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "cardShowCount", i);
        }
        return jSONObject;
    }
}
