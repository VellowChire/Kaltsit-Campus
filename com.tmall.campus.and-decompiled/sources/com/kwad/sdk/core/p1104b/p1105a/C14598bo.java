package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.p1089b.C14470b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bo */
/* JADX INFO: loaded from: classes5.dex */
public final class C14598bo implements InterfaceC14990d<C14470b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67334a((C14470b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67335b((C14470b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67334a(C14470b c14470b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14470b.status = jSONObject.optInt("status");
        c14470b.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14470b.url)) {
            c14470b.url = "";
        }
        c14470b.aJY = jSONObject.optString("url_host");
        if (obj.toString().equals(c14470b.aJY)) {
            c14470b.aJY = "";
        }
        c14470b.aKf = jSONObject.optString("url_path");
        if (obj.toString().equals(c14470b.aKf)) {
            c14470b.aKf = "";
        }
        c14470b.aKg = jSONObject.optString("market_pkg_name");
        if (obj.toString().equals(c14470b.aKg)) {
            c14470b.aKg = "";
        }
        c14470b.aKh = jSONObject.optInt("store_type");
        c14470b.aKi = jSONObject.optInt("launch_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67335b(C14470b c14470b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14470b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str = c14470b.url;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "url", c14470b.url);
        }
        String str2 = c14470b.aJY;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "url_host", c14470b.aJY);
        }
        String str3 = c14470b.aKf;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "url_path", c14470b.aKf);
        }
        String str4 = c14470b.aKg;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "market_pkg_name", c14470b.aKg);
        }
        int i2 = c14470b.aKh;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "store_type", i2);
        }
        int i3 = c14470b.aKi;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "launch_type", i3);
        }
        return jSONObject;
    }
}
