package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.logger.InnerEcEvent;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14734gp implements InterfaceC14990d<InnerEcEvent> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67589a((InnerEcEvent) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67590b((InnerEcEvent) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67589a(InnerEcEvent innerEcEvent, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        innerEcEvent.clickCancelTime = jSONObject.optInt("click_cancel_time", new Integer("0").intValue());
        innerEcEvent.clickLiveCheckEnv = jSONObject.optBoolean("click_live_check_env", new Boolean("false").booleanValue());
        innerEcEvent.clickUserNowCancel = jSONObject.optBoolean("click_user_now_cancel", new Boolean("false").booleanValue());
        innerEcEvent.clickHasInnerecFailed = jSONObject.optBoolean("click_has_innerec_failed", new Boolean("false").booleanValue());
        innerEcEvent.authType = jSONObject.optString("auth_type");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(innerEcEvent.authType)) {
            innerEcEvent.authType = "";
        }
        innerEcEvent.payErrorMsg = jSONObject.optString("pay_error_msg");
        if (obj.toString().equals(innerEcEvent.payErrorMsg)) {
            innerEcEvent.payErrorMsg = "";
        }
        innerEcEvent.payOrderNo = jSONObject.optString("pay_order_no");
        if (obj.toString().equals(innerEcEvent.payOrderNo)) {
            innerEcEvent.payOrderNo = "";
        }
        innerEcEvent.payMerchantId = jSONObject.optString("pay_merchant_id");
        if (obj.toString().equals(innerEcEvent.payMerchantId)) {
            innerEcEvent.payMerchantId = "";
        }
        innerEcEvent.payOriginalResultCode = jSONObject.optInt("pay_original_result_code", new Integer("0").intValue());
        innerEcEvent.payExtData = jSONObject.optString("pay_ext_data");
        if (obj.toString().equals(innerEcEvent.payExtData)) {
            innerEcEvent.payExtData = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67590b(InnerEcEvent innerEcEvent, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "click_cancel_time", innerEcEvent.clickCancelTime);
        C15548ac.putValue(jSONObject, "click_live_check_env", innerEcEvent.clickLiveCheckEnv);
        C15548ac.putValue(jSONObject, "click_user_now_cancel", innerEcEvent.clickUserNowCancel);
        C15548ac.putValue(jSONObject, "click_has_innerec_failed", innerEcEvent.clickHasInnerecFailed);
        String str = innerEcEvent.authType;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "auth_type", innerEcEvent.authType);
        }
        String str2 = innerEcEvent.payErrorMsg;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "pay_error_msg", innerEcEvent.payErrorMsg);
        }
        String str3 = innerEcEvent.payOrderNo;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "pay_order_no", innerEcEvent.payOrderNo);
        }
        String str4 = innerEcEvent.payMerchantId;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "pay_merchant_id", innerEcEvent.payMerchantId);
        }
        C15548ac.putValue(jSONObject, "pay_original_result_code", innerEcEvent.payOriginalResultCode);
        String str5 = innerEcEvent.payExtData;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "pay_ext_data", innerEcEvent.payExtData);
        }
        return jSONObject;
    }
}
