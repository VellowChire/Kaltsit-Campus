package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.request.InnerEcLocalLoginInfo;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gq */
/* JADX INFO: loaded from: classes5.dex */
public final class C14735gq implements InterfaceC14990d<InnerEcLocalLoginInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67591a((InnerEcLocalLoginInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67592b((InnerEcLocalLoginInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67591a(InnerEcLocalLoginInfo innerEcLocalLoginInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        innerEcLocalLoginInfo.userId = jSONObject.optLong("userId");
        innerEcLocalLoginInfo.serviceToken = jSONObject.optString("serviceToken");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(innerEcLocalLoginInfo.serviceToken)) {
            innerEcLocalLoginInfo.serviceToken = "";
        }
        innerEcLocalLoginInfo.expire = jSONObject.optLong("expire");
        innerEcLocalLoginInfo.sid = jSONObject.optString("sid");
        if (obj.toString().equals(innerEcLocalLoginInfo.sid)) {
            innerEcLocalLoginInfo.sid = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67592b(InnerEcLocalLoginInfo innerEcLocalLoginInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = innerEcLocalLoginInfo.userId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "userId", j);
        }
        String str = innerEcLocalLoginInfo.serviceToken;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "serviceToken", innerEcLocalLoginInfo.serviceToken);
        }
        long j2 = innerEcLocalLoginInfo.expire;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "expire", j2);
        }
        String str2 = innerEcLocalLoginInfo.sid;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "sid", innerEcLocalLoginInfo.sid);
        }
        return jSONObject;
    }
}
