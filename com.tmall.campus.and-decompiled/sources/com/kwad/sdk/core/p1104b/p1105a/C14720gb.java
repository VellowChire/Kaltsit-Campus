package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.p1093f.C14489b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gb */
/* JADX INFO: loaded from: classes5.dex */
public final class C14720gb implements InterfaceC14990d<C14489b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67561a((C14489b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67562b((C14489b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67561a(C14489b c14489b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14489b.status = jSONObject.optInt("status");
        c14489b.ads = jSONObject.optInt("landing_page_type");
        c14489b.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14489b.url)) {
            c14489b.url = "";
        }
        c14489b.aJY = jSONObject.optString("url_host");
        if (obj.toString().equals(c14489b.aJY)) {
            c14489b.aJY = "";
        }
        c14489b.aKf = jSONObject.optString("url_path");
        if (obj.toString().equals(c14489b.aKf)) {
            c14489b.aKf = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67562b(C14489b c14489b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14489b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        int i2 = c14489b.ads;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "landing_page_type", i2);
        }
        String str = c14489b.url;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "url", c14489b.url);
        }
        String str2 = c14489b.aJY;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "url_host", c14489b.aJY);
        }
        String str3 = c14489b.aKf;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "url_path", c14489b.aKf);
        }
        return jSONObject;
    }
}
