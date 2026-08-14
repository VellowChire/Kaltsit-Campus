package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14145o;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jq */
/* JADX INFO: loaded from: classes5.dex */
public final class C14816jq implements InterfaceC14990d<C14145o> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67753a((C14145o) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67754b((C14145o) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67753a(C14145o c14145o, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14145o.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14145o.url)) {
            c14145o.url = "";
        }
        c14145o.title = jSONObject.optString("title");
        if (obj.toString().equals(c14145o.title)) {
            c14145o.title = "";
        }
        c14145o.auu = jSONObject.optBoolean("showConfirmDialog");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67754b(C14145o c14145o, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14145o.url;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "url", c14145o.url);
        }
        String str2 = c14145o.title;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "title", c14145o.title);
        }
        boolean z = c14145o.auu;
        if (z) {
            C15548ac.putValue(jSONObject, "showConfirmDialog", z);
        }
        return jSONObject;
    }
}
