package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.followuser.C13638a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.fe */
/* JADX INFO: loaded from: classes5.dex */
public final class C14696fe implements InterfaceC14990d<C13638a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67519a((C13638a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67520b((C13638a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67519a(C13638a c13638a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13638a.f58848Tg = jSONObject.optString("toUserId");
        if (JSONObject.NULL.toString().equals(c13638a.f58848Tg)) {
            c13638a.f58848Tg = "";
        }
        c13638a.f58849Th = jSONObject.optInt("fType");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67520b(C13638a c13638a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13638a.f58848Tg;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "toUserId", c13638a.f58848Tg);
        }
        int i = c13638a.f58849Th;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "fType", i);
        }
        return jSONObject;
    }
}
