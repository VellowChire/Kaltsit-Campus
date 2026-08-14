package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.interstitial.p924d.C13187a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ha */
/* JADX INFO: loaded from: classes5.dex */
public final class C14746ha implements InterfaceC14990d<C13187a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67613a((C13187a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67614b((C13187a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67613a(C13187a c13187a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13187a.f55939mC = jSONObject.optLong("lastShowCardTimeStamp");
        c13187a.f55940mD = jSONObject.optInt("cardShowCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67614b(C13187a c13187a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c13187a.f55939mC;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastShowCardTimeStamp", j);
        }
        int i = c13187a.f55940mD;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "cardShowCount", i);
        }
        return jSONObject;
    }
}
