package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.p1039a.C14016c;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jr */
/* JADX INFO: loaded from: classes5.dex */
public final class C14817jr implements InterfaceC14990d<C14016c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67755a((C14016c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67756b((C14016c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67755a(C14016c c14016c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14016c.apm = jSONObject.optString("originalID");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14016c.apm)) {
            c14016c.apm = "";
        }
        c14016c.apn = jSONObject.optString(FileProvider.ATTR_PATH);
        if (obj.toString().equals(c14016c.apn)) {
            c14016c.apn = "";
        }
        c14016c.apo = jSONObject.optInt("adCacheId");
        c14016c.f59424PC = jSONObject.optString("creativeId");
        if (obj.toString().equals(c14016c.f59424PC)) {
            c14016c.f59424PC = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67756b(C14016c c14016c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14016c.apm;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "originalID", c14016c.apm);
        }
        String str2 = c14016c.apn;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, FileProvider.ATTR_PATH, c14016c.apn);
        }
        int i = c14016c.apo;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "adCacheId", i);
        }
        String str3 = c14016c.f59424PC;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "creativeId", c14016c.f59424PC);
        }
        return jSONObject;
    }
}
