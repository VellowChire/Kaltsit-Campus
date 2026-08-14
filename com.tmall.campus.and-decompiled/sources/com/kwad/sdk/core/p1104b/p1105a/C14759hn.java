package com.kwad.sdk.core.p1104b.p1105a;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kwad.components.core.webview.jsPublicBridge.p1040a.C14024a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hn */
/* JADX INFO: loaded from: classes5.dex */
public final class C14759hn implements InterfaceC14990d<C14024a.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67639a((C14024a.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67640b((C14024a.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67639a(C14024a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.apb = jSONObject.optInt("platform");
        aVar.apc = jSONObject.optInt("flowSource");
        aVar.apd = jSONObject.optInt("clientId");
        aVar.appVersion = jSONObject.optString("app_version");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.appVersion)) {
            aVar.appVersion = "";
        }
        aVar.netType = jSONObject.optInt(HiAnalyticsConstant.BI_KEY_NET_TYPE);
        aVar.ape = jSONObject.optString("publicKey");
        if (obj.toString().equals(aVar.ape)) {
            aVar.ape = "";
        }
        aVar.apf = jSONObject.optString("sdkgetNumberName");
        if (obj.toString().equals(aVar.apf)) {
            aVar.apf = "";
        }
        aVar.apg = jSONObject.optString("sdkoperJudgeName");
        if (obj.toString().equals(aVar.apg)) {
            aVar.apg = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67640b(C14024a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.apb;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "platform", i);
        }
        int i2 = aVar.apc;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "flowSource", i2);
        }
        int i3 = aVar.apd;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "clientId", i3);
        }
        String str = aVar.appVersion;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "app_version", aVar.appVersion);
        }
        int i4 = aVar.netType;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, HiAnalyticsConstant.BI_KEY_NET_TYPE, i4);
        }
        String str2 = aVar.ape;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "publicKey", aVar.ape);
        }
        String str3 = aVar.apf;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "sdkgetNumberName", aVar.apf);
        }
        String str4 = aVar.apg;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "sdkoperJudgeName", aVar.apg);
        }
        return jSONObject;
    }
}
