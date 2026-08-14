package com.kwad.sdk.core.p1104b.p1105a;

import com.ali.user.open.tbauth.TbAuthConstants;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.HttpDnsInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hf */
/* JADX INFO: loaded from: classes5.dex */
public final class C14751hf implements InterfaceC14990d<HttpDnsInfo.IpInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67623a((HttpDnsInfo.IpInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67624b((HttpDnsInfo.IpInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67623a(HttpDnsInfo.IpInfo ipInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ipInfo.f59645ip = jSONObject.optString(TbAuthConstants.f4322IP);
        if (JSONObject.NULL.toString().equals(ipInfo.f59645ip)) {
            ipInfo.f59645ip = "";
        }
        ipInfo.weight = jSONObject.optInt("weight");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67624b(HttpDnsInfo.IpInfo ipInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = ipInfo.f59645ip;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, TbAuthConstants.f4322IP, ipInfo.f59645ip);
        }
        int i = ipInfo.weight;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "weight", i);
        }
        return jSONObject;
    }
}
