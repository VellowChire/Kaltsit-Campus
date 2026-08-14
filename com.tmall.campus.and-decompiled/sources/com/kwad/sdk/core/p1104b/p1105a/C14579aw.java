package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.network.p221ks.KSATConst;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15253b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.aw */
/* JADX INFO: loaded from: classes5.dex */
public final class C14579aw implements InterfaceC14990d<C15253b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67296a((C15253b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67297b((C15253b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67296a(C15253b c15253b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        AdTemplate adTemplate = new AdTemplate();
        c15253b.adTemplate = adTemplate;
        adTemplate.parseJson(jSONObject.optJSONObject("adTemplate"));
        c15253b.llsid = jSONObject.optString(KSATConst.KS_LLS_ID);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15253b.llsid)) {
            c15253b.llsid = "";
        }
        c15253b.extra = jSONObject.optString("extra");
        if (obj.toString().equals(c15253b.extra)) {
            c15253b.extra = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67297b(C15253b c15253b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.m70816a(jSONObject, "adTemplate", c15253b.adTemplate);
        String str = c15253b.llsid;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, c15253b.llsid);
        }
        String str2 = c15253b.extra;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "extra", c15253b.extra);
        }
        return jSONObject;
    }
}
