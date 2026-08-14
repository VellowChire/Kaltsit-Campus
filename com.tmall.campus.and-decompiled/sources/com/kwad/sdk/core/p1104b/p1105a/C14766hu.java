package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.page.p1024c.C13852a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hu */
/* JADX INFO: loaded from: classes5.dex */
public final class C14766hu implements InterfaceC14990d<C13852a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67653a((C13852a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67654b((C13852a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67653a(C13852a c13852a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13852a.adStyle = jSONObject.optInt("ad_style");
        c13852a.adJ = jSONObject.optInt("neo_tk_render_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67654b(C13852a c13852a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13852a.adStyle;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "ad_style", i);
        }
        int i2 = c13852a.adJ;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "neo_tk_render_type", i2);
        }
        return jSONObject;
    }
}
