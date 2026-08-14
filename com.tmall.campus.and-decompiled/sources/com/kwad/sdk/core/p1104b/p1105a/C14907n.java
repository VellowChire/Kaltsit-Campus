package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.convert.C14476b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C14907n implements InterfaceC14990d<C14476b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67935a((C14476b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67936b((C14476b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67935a(C14476b c14476b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14476b.methodName = jSONObject.optString("method_name");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14476b.methodName)) {
            c14476b.methodName = "";
        }
        c14476b.aKo = jSONObject.optBoolean("is_convert");
        c14476b.adNum = jSONObject.optInt("ad_num");
        c14476b.aKp = jSONObject.optBoolean("is_api_native");
        c14476b.aKq = jSONObject.optString("ad_request_type");
        if (obj.toString().equals(c14476b.aKq)) {
            c14476b.aKq = "";
        }
        c14476b.adSource = jSONObject.optString("ad_require_source");
        if (obj.toString().equals(c14476b.adSource)) {
            c14476b.adSource = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67936b(C14476b c14476b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14476b.methodName;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "method_name", c14476b.methodName);
        }
        boolean z = c14476b.aKo;
        if (z) {
            C15548ac.putValue(jSONObject, "is_convert", z);
        }
        int i = c14476b.adNum;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "ad_num", i);
        }
        boolean z2 = c14476b.aKp;
        if (z2) {
            C15548ac.putValue(jSONObject, "is_api_native", z2);
        }
        String str2 = c14476b.aKq;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "ad_request_type", c14476b.aKq);
        }
        String str3 = c14476b.adSource;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "ad_require_source", c14476b.adSource);
        }
        return jSONObject;
    }
}
