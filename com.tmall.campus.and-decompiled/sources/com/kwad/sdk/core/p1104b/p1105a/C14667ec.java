package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.p988a.C13655m;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ec */
/* JADX INFO: loaded from: classes5.dex */
public final class C14667ec implements InterfaceC14990d<C13655m.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67461a((C13655m.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67462b((C13655m.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67461a(C13655m.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f58871x = jSONObject.optDouble("x");
        aVar.f58872y = jSONObject.optDouble("y");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67462b(C13655m.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        double d = aVar.f58871x;
        if (d != 0.0d) {
            C15548ac.putValue(jSONObject, "x", d);
        }
        double d2 = aVar.f58872y;
        if (d2 != 0.0d) {
            C15548ac.putValue(jSONObject, "y", d2);
        }
        return jSONObject;
    }
}
