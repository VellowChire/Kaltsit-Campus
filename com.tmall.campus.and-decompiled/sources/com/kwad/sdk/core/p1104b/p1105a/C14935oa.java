package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.draw.view.C13092c;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.oa */
/* JADX INFO: loaded from: classes5.dex */
public final class C14935oa implements InterfaceC14990d<C13092c.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67991a((C13092c.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67992b((C13092c.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67991a(C13092c.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.status = jSONObject.optInt("status");
        aVar.f55322gv = jSONObject.optBoolean("controlPlayerStatus");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67992b(C13092c.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        boolean z = aVar.f55322gv;
        if (z) {
            C15548ac.putValue(jSONObject, "controlPlayerStatus", z);
        }
        return jSONObject;
    }
}
