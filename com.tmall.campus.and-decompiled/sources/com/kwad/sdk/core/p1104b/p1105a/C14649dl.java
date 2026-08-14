package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14047an;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15255d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.dl */
/* JADX INFO: loaded from: classes5.dex */
public final class C14649dl implements InterfaceC14990d<C14047an.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67425a((C14047an.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67426b((C14047an.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67425a(C14047an.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aqY = jSONObject.optBoolean("clickActionButton");
        aVar.aqZ = jSONObject.optString("adTemplate");
        if (JSONObject.NULL.toString().equals(aVar.aqZ)) {
            aVar.aqZ = "";
        }
        aVar.ara = jSONObject.optInt("area");
        C15255d c15255d = new C15255d();
        aVar.arb = c15255d;
        c15255d.parseJson(jSONObject.optJSONObject("logParam"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67426b(C14047an.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = aVar.aqY;
        if (z) {
            C15548ac.putValue(jSONObject, "clickActionButton", z);
        }
        String str = aVar.aqZ;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "adTemplate", aVar.aqZ);
        }
        int i = aVar.ara;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "area", i);
        }
        C15548ac.m70816a(jSONObject, "logParam", aVar.arb);
        return jSONObject;
    }
}
