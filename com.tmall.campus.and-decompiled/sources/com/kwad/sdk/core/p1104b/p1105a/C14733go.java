package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.logger.InnerEcError;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.go */
/* JADX INFO: loaded from: classes5.dex */
public final class C14733go implements InterfaceC14990d<InnerEcError> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67587a((InnerEcError) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67588b((InnerEcError) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67587a(InnerEcError innerEcError, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        innerEcError.errorUrl = jSONObject.optString("errorUrl");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(innerEcError.errorUrl)) {
            innerEcError.errorUrl = "";
        }
        innerEcError.payOrderNo = jSONObject.optString("pay_order_no");
        if (obj.toString().equals(innerEcError.payOrderNo)) {
            innerEcError.payOrderNo = "";
        }
        innerEcError.payErrorMsg = jSONObject.optString("pay_error_msg");
        if (obj.toString().equals(innerEcError.payErrorMsg)) {
            innerEcError.payErrorMsg = "";
        }
        innerEcError.payMerchantId = jSONObject.optString("pay_merchant_id");
        if (obj.toString().equals(innerEcError.payMerchantId)) {
            innerEcError.payMerchantId = "";
        }
        innerEcError.payOriginalResultCode = jSONObject.optInt("pay_original_result_code", new Integer("0").intValue());
        innerEcError.payExtData = jSONObject.optString("pay_ext_data");
        if (obj.toString().equals(innerEcError.payExtData)) {
            innerEcError.payExtData = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67588b(InnerEcError innerEcError, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = innerEcError.errorUrl;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "errorUrl", innerEcError.errorUrl);
        }
        String str2 = innerEcError.payOrderNo;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "pay_order_no", innerEcError.payOrderNo);
        }
        String str3 = innerEcError.payErrorMsg;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "pay_error_msg", innerEcError.payErrorMsg);
        }
        String str4 = innerEcError.payMerchantId;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "pay_merchant_id", innerEcError.payMerchantId);
        }
        C15548ac.putValue(jSONObject, "pay_original_result_code", innerEcError.payOriginalResultCode);
        String str5 = innerEcError.payExtData;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "pay_ext_data", innerEcError.payExtData);
        }
        return jSONObject;
    }
}
