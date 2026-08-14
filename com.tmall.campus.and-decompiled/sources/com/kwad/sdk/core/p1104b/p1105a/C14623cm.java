package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15254c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cm */
/* JADX INFO: loaded from: classes5.dex */
public final class C14623cm implements InterfaceC14990d<C15254c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67384a((C15254c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67385b((C15254c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67384a(C15254c c15254c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15254c.f59667x = jSONObject.optDouble("x");
        c15254c.f59668y = jSONObject.optDouble("y");
        c15254c.width = jSONObject.optInt("width");
        c15254c.height = jSONObject.optInt("height");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67385b(C15254c c15254c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        double d = c15254c.f59667x;
        if (d != 0.0d) {
            C15548ac.putValue(jSONObject, "x", d);
        }
        double d2 = c15254c.f59668y;
        if (d2 != 0.0d) {
            C15548ac.putValue(jSONObject, "y", d2);
        }
        int i = c15254c.width;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "width", i);
        }
        int i2 = c15254c.height;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "height", i2);
        }
        return jSONObject;
    }
}
