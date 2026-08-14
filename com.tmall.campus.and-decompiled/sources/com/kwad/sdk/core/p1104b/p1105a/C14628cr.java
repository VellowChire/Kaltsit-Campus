package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14136f;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cr */
/* JADX INFO: loaded from: classes5.dex */
public final class C14628cr implements InterfaceC14990d<C14136f> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67394a((C14136f) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67395b((C14136f) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67394a(C14136f c14136f, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14136f.aul = jSONObject.optInt("closeDelaySeconds");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67395b(C14136f c14136f, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14136f.aul;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "closeDelaySeconds", i);
        }
        return jSONObject;
    }
}
