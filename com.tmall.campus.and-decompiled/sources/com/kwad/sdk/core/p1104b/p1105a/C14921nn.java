package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.mobileid.UaidInfo;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.MUSAppMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nn */
/* JADX INFO: loaded from: classes5.dex */
public final class C14921nn implements InterfaceC14990d<UaidInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67963a((UaidInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67964b((UaidInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67963a(UaidInfo uaidInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        uaidInfo.status = jSONObject.optInt("status");
        uaidInfo.canRequest = jSONObject.optString("can_request");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(uaidInfo.canRequest)) {
            uaidInfo.canRequest = "";
        }
        uaidInfo.traceId = jSONObject.optString("trace_id");
        if (obj.toString().equals(uaidInfo.traceId)) {
            uaidInfo.traceId = "";
        }
        uaidInfo.operatorType = jSONObject.optInt("operator_type");
        uaidInfo.networkType = jSONObject.optInt("network_type");
        uaidInfo.dcontrollerEnableNetwork = jSONObject.optBoolean("dcontroller_enable_network");
        uaidInfo.dcontrollerEnablePhoneState = jSONObject.optBoolean("dcontroller_enable_phone_state");
        uaidInfo.imsiNotEmpty = jSONObject.optBoolean("imsi_not_empty");
        uaidInfo.uaid = jSONObject.optString("uaid");
        if (obj.toString().equals(uaidInfo.uaid)) {
            uaidInfo.uaid = "";
        }
        uaidInfo.result = jSONObject.optInt("result");
        uaidInfo.token = jSONObject.optString("token");
        if (obj.toString().equals(uaidInfo.token)) {
            uaidInfo.token = "";
        }
        uaidInfo.errorCode = jSONObject.optString("error_code");
        if (obj.toString().equals(uaidInfo.errorCode)) {
            uaidInfo.errorCode = "";
        }
        uaidInfo.errorMsg = jSONObject.optString(MUSAppMonitor.ERROR_MSG);
        if (obj.toString().equals(uaidInfo.errorMsg)) {
            uaidInfo.errorMsg = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67964b(UaidInfo uaidInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = uaidInfo.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str = uaidInfo.canRequest;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "can_request", uaidInfo.canRequest);
        }
        String str2 = uaidInfo.traceId;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "trace_id", uaidInfo.traceId);
        }
        int i2 = uaidInfo.operatorType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "operator_type", i2);
        }
        int i3 = uaidInfo.networkType;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "network_type", i3);
        }
        boolean z = uaidInfo.dcontrollerEnableNetwork;
        if (z) {
            C15548ac.putValue(jSONObject, "dcontroller_enable_network", z);
        }
        boolean z2 = uaidInfo.dcontrollerEnablePhoneState;
        if (z2) {
            C15548ac.putValue(jSONObject, "dcontroller_enable_phone_state", z2);
        }
        boolean z3 = uaidInfo.imsiNotEmpty;
        if (z3) {
            C15548ac.putValue(jSONObject, "imsi_not_empty", z3);
        }
        String str3 = uaidInfo.uaid;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "uaid", uaidInfo.uaid);
        }
        int i4 = uaidInfo.result;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "result", i4);
        }
        String str4 = uaidInfo.token;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "token", uaidInfo.token);
        }
        String str5 = uaidInfo.errorCode;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "error_code", uaidInfo.errorCode);
        }
        String str6 = uaidInfo.errorMsg;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, MUSAppMonitor.ERROR_MSG, uaidInfo.errorMsg);
        }
        return jSONObject;
    }
}
