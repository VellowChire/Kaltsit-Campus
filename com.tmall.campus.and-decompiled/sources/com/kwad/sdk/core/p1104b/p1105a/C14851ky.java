package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.core.common.p119f.C4582g;
import com.kwad.components.p890ad.reward.retryReward.C13456c;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.MUSAppMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ky */
/* JADX INFO: loaded from: classes5.dex */
public final class C14851ky implements InterfaceC14990d<C13456c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67823a((C13456c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67824b((C13456c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67823a(C13456c c13456c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13456c.status = jSONObject.optInt("status");
        c13456c.f57664Bz = jSONObject.optString("convert_url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13456c.f57664Bz)) {
            c13456c.f57664Bz = "";
        }
        c13456c.convertType = jSONObject.optInt("convert_type");
        c13456c.f57663BA = jSONObject.optString("ad_desc");
        if (obj.toString().equals(c13456c.f57663BA)) {
            c13456c.f57663BA = "";
        }
        c13456c.productName = jSONObject.optString("product_name");
        if (obj.toString().equals(c13456c.productName)) {
            c13456c.productName = "";
        }
        c13456c.f57665tT = jSONObject.optString(C4582g.a.f12064p);
        if (obj.toString().equals(c13456c.f57665tT)) {
            c13456c.f57665tT = "";
        }
        c13456c.errorCode = jSONObject.optInt("error_code");
        c13456c.errorMsg = jSONObject.optString(MUSAppMonitor.ERROR_MSG);
        if (obj.toString().equals(c13456c.errorMsg)) {
            c13456c.errorMsg = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67824b(C13456c c13456c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13456c.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str = c13456c.f57664Bz;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "convert_url", c13456c.f57664Bz);
        }
        int i2 = c13456c.convertType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "convert_type", i2);
        }
        String str2 = c13456c.f57663BA;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "ad_desc", c13456c.f57663BA);
        }
        String str3 = c13456c.productName;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "product_name", c13456c.productName);
        }
        String str4 = c13456c.f57665tT;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, C4582g.a.f12064p, c13456c.f57665tT);
        }
        int i3 = c13456c.errorCode;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "error_code", i3);
        }
        String str5 = c13456c.errorMsg;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, MUSAppMonitor.ERROR_MSG, c13456c.errorMsg);
        }
        return jSONObject;
    }
}
