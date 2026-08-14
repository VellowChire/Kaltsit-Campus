package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.p917h.p918a.p919a.C13164b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14917nj implements InterfaceC14990d<C13164b.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67955a((C13164b.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67956b((C13164b.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67955a(C13164b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f55801rn = jSONObject.optInt("timerName");
        aVar.f55802ro = jSONObject.optInt("time");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67956b(C13164b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.f55801rn;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "timerName", i);
        }
        int i2 = aVar.f55802ro;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "time", i2);
        }
        return jSONObject;
    }
}
