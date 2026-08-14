package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.p1091d.C14483c;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C14951r implements InterfaceC14990d<C14483c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68023a((C14483c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68024b((C14483c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68023a(C14483c c14483c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14483c.aKu = jSONObject.optString("imp_ad_info");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14483c.aKu)) {
            c14483c.aKu = "";
        }
        c14483c.aKv = jSONObject.optString("final_imp_ad_info");
        if (obj.toString().equals(c14483c.aKv)) {
            c14483c.aKv = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68024b(C14483c c14483c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14483c.aKu;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "imp_ad_info", c14483c.aKu);
        }
        String str2 = c14483c.aKv;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "final_imp_ad_info", c14483c.aKv);
        }
        return jSONObject;
    }
}
