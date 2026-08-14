package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.interstitial.p923c.C13184a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gz */
/* JADX INFO: loaded from: classes5.dex */
public final class C14744gz implements InterfaceC14990d<C13184a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67609a((C13184a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67610b((C13184a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67609a(C13184a c13184a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13184a.f55924kd = jSONObject.optLong("lastShowTimestamp");
        c13184a.f55925mz = jSONObject.optInt("aggregateAdShowCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67610b(C13184a c13184a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c13184a.f55924kd;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastShowTimestamp", j);
        }
        int i = c13184a.f55925mz;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "aggregateAdShowCount", i);
        }
        return jSONObject;
    }
}
