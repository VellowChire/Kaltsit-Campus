package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14132b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bn */
/* JADX INFO: loaded from: classes5.dex */
public final class C14597bn implements InterfaceC14990d<C14132b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67332a((C14132b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67333b((C14132b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67332a(C14132b c14132b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14132b.aui = jSONObject.optInt("hasInstalled");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67333b(C14132b c14132b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14132b.aui;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "hasInstalled", i);
        }
        return jSONObject;
    }
}
