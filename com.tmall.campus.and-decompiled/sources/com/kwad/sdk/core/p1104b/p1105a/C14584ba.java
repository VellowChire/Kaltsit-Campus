package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.p1096i.C14493b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ba */
/* JADX INFO: loaded from: classes5.dex */
public final class C14584ba implements InterfaceC14990d<C14493b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67306a((C14493b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67307b((C14493b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67306a(C14493b c14493b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14493b.status = jSONObject.optInt("status");
        c14493b.aKI = jSONObject.optInt("ad_action_type");
        c14493b.aKA = jSONObject.optString("origin_url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14493b.aKA)) {
            c14493b.aKA = "";
        }
        c14493b.aKB = jSONObject.optString("final_url");
        if (obj.toString().equals(c14493b.aKB)) {
            c14493b.aKB = "";
        }
        c14493b.requestType = jSONObject.optInt("request_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67307b(C14493b c14493b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14493b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        int i2 = c14493b.aKI;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "ad_action_type", i2);
        }
        String str = c14493b.aKA;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "origin_url", c14493b.aKA);
        }
        String str2 = c14493b.aKB;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "final_url", c14493b.aKB);
        }
        int i3 = c14493b.requestType;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "request_type", i3);
        }
        return jSONObject;
    }
}
