package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.p1171b.C15573a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hs */
/* JADX INFO: loaded from: classes5.dex */
public final class C14764hs implements InterfaceC14990d<C15573a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67649a((C15573a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67650b((C15573a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67649a(C15573a c15573a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15573a.bsH = jSONObject.optInt("put_count");
        c15573a.bsI = jSONObject.optInt("get_failed_count");
        c15573a.bsJ = jSONObject.optInt("get_success_count");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67650b(C15573a c15573a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15573a.bsH;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "put_count", i);
        }
        int i2 = c15573a.bsI;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "get_failed_count", i2);
        }
        int i3 = c15573a.bsJ;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "get_success_count", i3);
        }
        return jSONObject;
    }
}
