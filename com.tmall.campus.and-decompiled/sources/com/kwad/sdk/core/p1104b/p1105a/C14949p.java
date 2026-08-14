package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdCouponReceiveParam;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C14949p implements InterfaceC14990d<AdCouponReceiveParam> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68019a((AdCouponReceiveParam) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68020b((AdCouponReceiveParam) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68019a(AdCouponReceiveParam adCouponReceiveParam, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        adCouponReceiveParam.receiveToast = jSONObject.optString("receiveToast");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(adCouponReceiveParam.receiveToast)) {
            adCouponReceiveParam.receiveToast = "";
        }
        adCouponReceiveParam.sign = jSONObject.optString("sign");
        if (obj.toString().equals(adCouponReceiveParam.sign)) {
            adCouponReceiveParam.sign = "";
        }
        adCouponReceiveParam.ext = jSONObject.optString("ext");
        if (obj.toString().equals(adCouponReceiveParam.ext)) {
            adCouponReceiveParam.ext = "";
        }
        adCouponReceiveParam.receiveFailToast = jSONObject.optString("receiveFailToast");
        if (obj.toString().equals(adCouponReceiveParam.receiveFailToast)) {
            adCouponReceiveParam.receiveFailToast = "";
        }
        adCouponReceiveParam.flowType = jSONObject.optInt("flowType");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68020b(AdCouponReceiveParam adCouponReceiveParam, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = adCouponReceiveParam.receiveToast;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "receiveToast", adCouponReceiveParam.receiveToast);
        }
        String str2 = adCouponReceiveParam.sign;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "sign", adCouponReceiveParam.sign);
        }
        String str3 = adCouponReceiveParam.ext;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "ext", adCouponReceiveParam.ext);
        }
        String str4 = adCouponReceiveParam.receiveFailToast;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "receiveFailToast", adCouponReceiveParam.receiveFailToast);
        }
        int i = adCouponReceiveParam.flowType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "flowType", i);
        }
        return jSONObject;
    }
}
