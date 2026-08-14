package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14156z;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.od */
/* JADX INFO: loaded from: classes5.dex */
public final class C14938od implements InterfaceC14990d<C14156z> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67997a((C14156z) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67998b((C14156z) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67997a(C14156z c14156z, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14156z.f59497rq = jSONObject.optInt("currentTime");
        c14156z.auB = jSONObject.optBoolean("failed");
        c14156z.ajf = jSONObject.optBoolean("finished");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67998b(C14156z c14156z, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14156z.f59497rq;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "currentTime", i);
        }
        boolean z = c14156z.auB;
        if (z) {
            C15548ac.putValue(jSONObject, "failed", z);
        }
        boolean z2 = c14156z.ajf;
        if (z2) {
            C15548ac.putValue(jSONObject, "finished", z2);
        }
        return jSONObject;
    }
}
