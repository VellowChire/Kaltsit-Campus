package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14134d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bt */
/* JADX INFO: loaded from: classes5.dex */
public final class C14603bt implements InterfaceC14990d<C14134d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67344a((C14134d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67345b((C14134d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67344a(C14134d c14134d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14134d.auk = jSONObject.optBoolean("autoPlay");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67345b(C14134d c14134d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = c14134d.auk;
        if (z) {
            C15548ac.putValue(jSONObject, "autoPlay", z);
        }
        return jSONObject;
    }
}
