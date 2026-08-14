package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.p894c.p897c.C13045a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.by */
/* JADX INFO: loaded from: classes5.dex */
public final class C14608by implements InterfaceC14990d<C13045a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67354a((C13045a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67355b((C13045a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67354a(C13045a c13045a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13045a.f55010cO = jSONObject.optInt("call_back_type");
        c13045a.renderType = jSONObject.optInt("render_type");
        c13045a.f55011cP = jSONObject.optInt("expect_render_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67355b(C13045a c13045a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13045a.f55010cO;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "call_back_type", i);
        }
        int i2 = c13045a.renderType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "render_type", i2);
        }
        int i3 = c13045a.f55011cP;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "expect_render_type", i3);
        }
        return jSONObject;
    }
}
