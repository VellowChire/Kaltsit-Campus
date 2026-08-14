package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.draw.p901a.C13063a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ei */
/* JADX INFO: loaded from: classes5.dex */
public final class C14673ei implements InterfaceC14990d<C13063a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67473a((C13063a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67474b((C13063a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67473a(C13063a c13063a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13063a.renderType = jSONObject.optInt("render_type");
        c13063a.callbackType = jSONObject.optInt("callback_type");
        c13063a.f55090dO = jSONObject.optString("material_url");
        if (JSONObject.NULL.toString().equals(c13063a.f55090dO)) {
            c13063a.f55090dO = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67474b(C13063a c13063a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13063a.renderType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "render_type", i);
        }
        int i2 = c13063a.callbackType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "callback_type", i2);
        }
        String str = c13063a.f55090dO;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "material_url", c13063a.f55090dO);
        }
        return jSONObject;
    }
}
