package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.adbit.C13023d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ce */
/* JADX INFO: loaded from: classes5.dex */
public final class C14615ce implements InterfaceC14990d<C13023d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67368a((C13023d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67369b((C13023d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67368a(C13023d c13023d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13023d.status = jSONObject.optInt("status");
        c13023d.f54953bG = jSONObject.optInt("common_base_request_used");
        c13023d.f54954bH = jSONObject.optLong("bid_token_get_duration");
        c13023d.f54955bI = jSONObject.optString("bid_version");
        if (JSONObject.NULL.toString().equals(c13023d.f54955bI)) {
            c13023d.f54955bI = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67369b(C13023d c13023d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13023d.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        int i2 = c13023d.f54953bG;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "common_base_request_used", i2);
        }
        long j = c13023d.f54954bH;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "bid_token_get_duration", j);
        }
        String str = c13023d.f54955bI;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "bid_version", c13023d.f54955bI);
        }
        return jSONObject;
    }
}
