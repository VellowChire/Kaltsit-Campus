package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14147q;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kd */
/* JADX INFO: loaded from: classes5.dex */
public final class C14830kd implements InterfaceC14990d<C14147q> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67781a((C14147q) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67782b((C14147q) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67781a(C14147q c14147q, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14147q.auv = jSONObject.optBoolean("isEnd");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67782b(C14147q c14147q, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = c14147q.auv;
        if (z) {
            C15548ac.putValue(jSONObject, "isEnd", z);
        }
        return jSONObject;
    }
}
