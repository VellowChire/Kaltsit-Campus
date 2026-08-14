package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14152v;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.mj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14890mj implements InterfaceC14990d<C14152v> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67901a((C14152v) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67902b((C14152v) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67901a(C14152v c14152v, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14152v.f59495rq = jSONObject.optInt("currentTime");
        c14152v.ajf = jSONObject.optBoolean("finished");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67902b(C14152v c14152v, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14152v.f59495rq;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "currentTime", i);
        }
        boolean z = c14152v.ajf;
        if (z) {
            C15548ac.putValue(jSONObject, "finished", z);
        }
        return jSONObject;
    }
}
