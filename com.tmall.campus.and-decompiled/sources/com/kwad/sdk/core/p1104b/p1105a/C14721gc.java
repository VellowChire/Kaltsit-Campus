package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1148f.p1149a.p1150a.C15339a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gc */
/* JADX INFO: loaded from: classes5.dex */
public final class C14721gc implements InterfaceC14990d<C15339a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67563a((C15339a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67564b((C15339a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67563a(C15339a c15339a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15339a.bgw = jSONObject.optInt("apiLevel");
        c15339a.bgx = jSONObject.optInt("colorModeSupport");
        c15339a.bgy = jSONObject.optInt("screenHdrAvailable");
        c15339a.bgz = jSONObject.optInt("hdrSupport");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67564b(C15339a c15339a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15339a.bgw;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "apiLevel", i);
        }
        int i2 = c15339a.bgx;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "colorModeSupport", i2);
        }
        int i3 = c15339a.bgy;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "screenHdrAvailable", i3);
        }
        int i4 = c15339a.bgz;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "hdrSupport", i4);
        }
        return jSONObject;
    }
}
