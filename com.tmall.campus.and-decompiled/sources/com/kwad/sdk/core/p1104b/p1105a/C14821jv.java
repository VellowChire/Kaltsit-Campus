package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14146p;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jv */
/* JADX INFO: loaded from: classes5.dex */
public final class C14821jv implements InterfaceC14990d<C14146p> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67763a((C14146p) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67764b((C14146p) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67763a(C14146p c14146p, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14146p.scene = jSONObject.optInt("scene");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67764b(C14146p c14146p, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14146p.scene;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "scene", i);
        }
        return jSONObject;
    }
}
