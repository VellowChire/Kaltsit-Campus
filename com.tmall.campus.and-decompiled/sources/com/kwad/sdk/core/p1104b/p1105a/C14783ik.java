package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15254c;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15255d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ik */
/* JADX INFO: loaded from: classes5.dex */
public final class C14783ik implements InterfaceC14990d<C15255d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67687a((C15255d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67688b((C15255d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67687a(C15255d c15255d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15255d.convertType = jSONObject.optInt("convertType");
        c15255d.f59669QY = jSONObject.optString("payload");
        if (JSONObject.NULL.toString().equals(c15255d.f59669QY)) {
            c15255d.f59669QY = "";
        }
        C15254c c15254c = new C15254c();
        c15255d.bdk = c15254c;
        c15254c.parseJson(jSONObject.optJSONObject("clickInfo"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67688b(C15255d c15255d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15255d.convertType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "convertType", i);
        }
        String str = c15255d.f59669QY;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "payload", c15255d.f59669QY);
        }
        C15548ac.m70816a(jSONObject, "clickInfo", c15255d.bdk);
        return jSONObject;
    }
}
