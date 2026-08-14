package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.p1039a.C14015b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14815jp implements InterfaceC14990d<C14015b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67751a((C14015b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67752b((C14015b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67751a(C14015b c14015b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14015b.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14015b.url)) {
            c14015b.url = "";
        }
        c14015b.title = jSONObject.optString("title");
        if (obj.toString().equals(c14015b.title)) {
            c14015b.title = "";
        }
        c14015b.params = jSONObject.optString("params");
        if (obj.toString().equals(c14015b.params)) {
            c14015b.params = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67752b(C14015b c14015b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14015b.url;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "url", c14015b.url);
        }
        String str2 = c14015b.title;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "title", c14015b.title);
        }
        String str3 = c14015b.params;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "params", c14015b.params);
        }
        return jSONObject;
    }
}
