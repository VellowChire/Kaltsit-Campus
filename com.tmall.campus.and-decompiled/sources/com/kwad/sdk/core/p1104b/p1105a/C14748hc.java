package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.interstitial.p923c.C13185b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hc */
/* JADX INFO: loaded from: classes5.dex */
public final class C14748hc implements InterfaceC14990d<C13185b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67617a((C13185b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67618b((C13185b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67617a(C13185b c13185b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13185b.f55927kd = jSONObject.optLong("lastShowTimestamp");
        c13185b.f55928mA = jSONObject.optInt("currentDailyAdShowCount");
        c13185b.f55929mB = jSONObject.optInt("currentDailyRetainShowCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67618b(C13185b c13185b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c13185b.f55927kd;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastShowTimestamp", j);
        }
        int i = c13185b.f55928mA;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "currentDailyAdShowCount", i);
        }
        int i2 = c13185b.f55929mB;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "currentDailyRetainShowCount", i2);
        }
        return jSONObject;
    }
}
