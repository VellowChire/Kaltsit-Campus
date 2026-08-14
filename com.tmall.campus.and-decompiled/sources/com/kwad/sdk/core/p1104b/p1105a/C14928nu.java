package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.request.model.C15130g;
import com.kwad.sdk.utils.C15548ac;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nu */
/* JADX INFO: loaded from: classes5.dex */
public final class C14928nu implements InterfaceC14990d<C15130g> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67977a((C15130g) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67978b((C15130g) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67977a(C15130g c15130g, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15130g.aXy = jSONObject.optString("thirdUserId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15130g.aXy)) {
            c15130g.aXy = "";
        }
        c15130g.aXz = jSONObject.optString("thirdUserName");
        if (obj.toString().equals(c15130g.aXz)) {
            c15130g.aXz = "";
        }
        c15130g.thirdAge = jSONObject.optInt("thirdAge");
        c15130g.thirdGender = jSONObject.optInt("thirdGender");
        c15130g.thirdInterest = jSONObject.optString("thirdInterest");
        if (obj.toString().equals(c15130g.thirdInterest)) {
            c15130g.thirdInterest = "";
        }
        c15130g.aXA = jSONObject.optString(SignConstants.MIDDLE_PARAM_AUTHCODE);
        if (obj.toString().equals(c15130g.aXA)) {
            c15130g.aXA = "";
        }
        c15130g.serviceToken = jSONObject.optString("serviceToken");
        if (obj.toString().equals(c15130g.serviceToken)) {
            c15130g.serviceToken = "";
        }
        c15130g.aXB = jSONObject.optString("authAppId");
        if (obj.toString().equals(c15130g.aXB)) {
            c15130g.aXB = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67978b(C15130g c15130g, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15130g.aXy;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "thirdUserId", c15130g.aXy);
        }
        String str2 = c15130g.aXz;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "thirdUserName", c15130g.aXz);
        }
        int i = c15130g.thirdAge;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "thirdAge", i);
        }
        int i2 = c15130g.thirdGender;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "thirdGender", i2);
        }
        String str3 = c15130g.thirdInterest;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "thirdInterest", c15130g.thirdInterest);
        }
        String str4 = c15130g.aXA;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, SignConstants.MIDDLE_PARAM_AUTHCODE, c15130g.aXA);
        }
        String str5 = c15130g.serviceToken;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "serviceToken", c15130g.serviceToken);
        }
        String str6 = c15130g.aXB;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "authAppId", c15130g.aXB);
        }
        return jSONObject;
    }
}
