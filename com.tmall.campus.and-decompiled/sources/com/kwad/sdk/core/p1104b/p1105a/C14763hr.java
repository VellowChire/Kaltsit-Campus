package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.p973b.C13572b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hr */
/* JADX INFO: loaded from: classes5.dex */
public final class C14763hr implements InterfaceC14990d<C13572b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67647a((C13572b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67648b((C13572b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67647a(C13572b c13572b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13572b.title = jSONObject.optString("title");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13572b.title)) {
            c13572b.title = "";
        }
        c13572b.f58538Pc = jSONObject.optString("titleTextColor");
        if (obj.toString().equals(c13572b.f58538Pc)) {
            c13572b.f58538Pc = "";
        }
        c13572b.f58539Pd = jSONObject.optString("titleBackgroundColor");
        if (obj.toString().equals(c13572b.f58539Pd)) {
            c13572b.f58539Pd = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67648b(C13572b c13572b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13572b.title;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "title", c13572b.title);
        }
        String str2 = c13572b.f58538Pc;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "titleTextColor", c13572b.f58538Pc);
        }
        String str3 = c13572b.f58539Pd;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "titleBackgroundColor", c13572b.f58539Pd);
        }
        return jSONObject;
    }
}
