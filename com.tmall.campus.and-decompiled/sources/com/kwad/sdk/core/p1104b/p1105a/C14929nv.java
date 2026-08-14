package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14154x;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nv */
/* JADX INFO: loaded from: classes5.dex */
public final class C14929nv implements InterfaceC14990d<C14154x> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67979a((C14154x) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67980b((C14154x) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67979a(C14154x c14154x, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14154x.auz = jSONObject.optInt("videoCloseTime", new Integer("0").intValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67980b(C14154x c14154x, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "videoCloseTime", c14154x.auz);
        return jSONObject;
    }
}
