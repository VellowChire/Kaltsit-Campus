package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.splashscreen.local.C13502a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.mg */
/* JADX INFO: loaded from: classes5.dex */
public final class C14887mg implements InterfaceC14990d<C13502a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67895a((C13502a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67896b((C13502a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67895a(C13502a c13502a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13502a.f57916kd = jSONObject.optLong("lastShowTimestamp");
        c13502a.f57917ke = jSONObject.optInt("currentDailyCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67896b(C13502a c13502a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c13502a.f57916kd;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastShowTimestamp", j);
        }
        int i = c13502a.f57917ke;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "currentDailyCount", i);
        }
        return jSONObject;
    }
}
