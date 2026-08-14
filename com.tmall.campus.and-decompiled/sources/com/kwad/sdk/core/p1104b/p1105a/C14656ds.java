package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14138h;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ds */
/* JADX INFO: loaded from: classes5.dex */
public final class C14656ds implements InterfaceC14990d<C14138h> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67439a((C14138h) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67440b((C14138h) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67439a(C14138h c14138h, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14138h.aum = jSONObject.optInt("hasDeepReward");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67440b(C14138h c14138h, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14138h.aum;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "hasDeepReward", i);
        }
        return jSONObject;
    }
}
