package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.threads.C15165d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ni */
/* JADX INFO: loaded from: classes5.dex */
public final class C14916ni implements InterfaceC14990d<C15165d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67953a((C15165d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67954b((C15165d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67953a(C15165d c15165d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15165d.aYJ = jSONObject.optInt("rate_reciprocal");
        c15165d.aYP = jSONObject.optInt("threshold");
        c15165d.interval = jSONObject.optLong("interval");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67954b(C15165d c15165d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15165d.aYJ;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "rate_reciprocal", i);
        }
        int i2 = c15165d.aYP;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "threshold", i2);
        }
        long j = c15165d.interval;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "interval", j);
        }
        return jSONObject;
    }
}
