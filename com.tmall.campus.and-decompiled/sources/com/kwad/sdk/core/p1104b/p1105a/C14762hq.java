package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.reward.p940c.C13263b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hq */
/* JADX INFO: loaded from: classes5.dex */
public final class C14762hq implements InterfaceC14990d<C13263b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67645a((C13263b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67646b((C13263b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67645a(C13263b c13263b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13263b.f56557vi = jSONObject.optInt("extraRewardType", new Integer("2").intValue());
        c13263b.f56558vj = jSONObject.optInt("extraRewardStatus");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67646b(C13263b c13263b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "extraRewardType", c13263b.f56557vi);
        int i = c13263b.f56558vj;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "extraRewardStatus", i);
        }
        return jSONObject;
    }
}
