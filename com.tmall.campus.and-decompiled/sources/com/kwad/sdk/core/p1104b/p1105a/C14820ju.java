package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.config.C14968d;
import com.kwad.sdk.utils.C15548ac;
import com.ubixnow.ooooo.o0O0o;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ju */
/* JADX INFO: loaded from: classes5.dex */
public final class C14820ju implements InterfaceC14990d<C14968d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67761a((C14968d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67762b((C14968d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67761a(C14968d c14968d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14968d.aQR = jSONObject.optInt("enableDialog", new Integer("0").intValue());
        c14968d.aQS = jSONObject.optInt("delayTime", new Integer("800").intValue());
        c14968d.aQT = jSONObject.optInt("showTimesPerDay", new Integer("3").intValue());
        c14968d.aQU = jSONObject.optInt("maxShowTimes", new Integer(o0O0o.OooO0O0).intValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67762b(C14968d c14968d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "enableDialog", c14968d.aQR);
        C15548ac.putValue(jSONObject, "delayTime", c14968d.aQS);
        C15548ac.putValue(jSONObject, "showTimesPerDay", c14968d.aQT);
        C15548ac.putValue(jSONObject, "maxShowTimes", c14968d.aQU);
        return jSONObject;
    }
}
