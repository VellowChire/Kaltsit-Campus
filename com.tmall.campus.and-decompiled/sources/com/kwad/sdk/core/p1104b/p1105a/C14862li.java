package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.base.C13678e;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.li */
/* JADX INFO: loaded from: classes5.dex */
public final class C14862li implements InterfaceC14990d<C13678e> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67845a((C13678e) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67846b((C13678e) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67845a(C13678e c13678e, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13678e.f59073Tz = jSONObject.optBoolean("showYellowCart");
        c13678e.f59072TA = jSONObject.optInt("onSaleCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67846b(C13678e c13678e, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = c13678e.f59073Tz;
        if (z) {
            C15548ac.putValue(jSONObject, "showYellowCart", z);
        }
        int i = c13678e.f59072TA;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "onSaleCount", i);
        }
        return jSONObject;
    }
}
