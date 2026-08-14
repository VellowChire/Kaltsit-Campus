package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.network.C15089i;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jm */
/* JADX INFO: loaded from: classes5.dex */
public final class C14812jm implements InterfaceC14990d<C15089i> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67745a((C15089i) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67746b((C15089i) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67745a(C15089i c15089i, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15089i.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15089i.url)) {
            c15089i.url = "";
        }
        c15089i.host = jSONObject.optString("host");
        if (obj.toString().equals(c15089i.host)) {
            c15089i.host = "";
        }
        c15089i.httpCode = jSONObject.optInt("http_code");
        c15089i.aTv = jSONObject.optString("req_type");
        if (obj.toString().equals(c15089i.aTv)) {
            c15089i.aTv = "";
        }
        c15089i.aTw = jSONObject.optInt("use_ip");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67746b(C15089i c15089i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15089i.url;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "url", c15089i.url);
        }
        String str2 = c15089i.host;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "host", c15089i.host);
        }
        int i = c15089i.httpCode;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "http_code", i);
        }
        String str3 = c15089i.aTv;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "req_type", c15089i.aTv);
        }
        int i2 = c15089i.aTw;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "use_ip", i2);
        }
        return jSONObject;
    }
}
