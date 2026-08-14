package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.smallApp.C14496b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lz */
/* JADX INFO: loaded from: classes5.dex */
public final class C14879lz implements InterfaceC14990d<C14496b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67879a((C14496b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67880b((C14496b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67879a(C14496b c14496b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14496b.status = jSONObject.optInt("status");
        c14496b.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14496b.url)) {
            c14496b.url = "";
        }
        c14496b.aJY = jSONObject.optString("url_host");
        if (obj.toString().equals(c14496b.aJY)) {
            c14496b.aJY = "";
        }
        c14496b.aKf = jSONObject.optString("url_path");
        if (obj.toString().equals(c14496b.aKf)) {
            c14496b.aKf = "";
        }
        c14496b.aKD = jSONObject.optString("small_origin_id");
        if (obj.toString().equals(c14496b.aKD)) {
            c14496b.aKD = "";
        }
        c14496b.aKE = jSONObject.optString("small_app_id");
        if (obj.toString().equals(c14496b.aKE)) {
            c14496b.aKE = "";
        }
        c14496b.aKF = jSONObject.optString("jump_from");
        if (obj.toString().equals(c14496b.aKF)) {
            c14496b.aKF = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67880b(C14496b c14496b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14496b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str = c14496b.url;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "url", c14496b.url);
        }
        String str2 = c14496b.aJY;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "url_host", c14496b.aJY);
        }
        String str3 = c14496b.aKf;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "url_path", c14496b.aKf);
        }
        String str4 = c14496b.aKD;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "small_origin_id", c14496b.aKD);
        }
        String str5 = c14496b.aKE;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "small_app_id", c14496b.aKE);
        }
        String str6 = c14496b.aKF;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "jump_from", c14496b.aKF);
        }
        return jSONObject;
    }
}
