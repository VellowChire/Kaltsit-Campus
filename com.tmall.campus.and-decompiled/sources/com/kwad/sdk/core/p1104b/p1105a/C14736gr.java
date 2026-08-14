package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.InnerEcUserLoginBindInfo;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gr */
/* JADX INFO: loaded from: classes5.dex */
public final class C14736gr implements InterfaceC14990d<InnerEcUserLoginBindInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67593a((InnerEcUserLoginBindInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67594b((InnerEcUserLoginBindInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67593a(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        innerEcUserLoginBindInfo.userId = jSONObject.optLong("userId");
        innerEcUserLoginBindInfo.userName = jSONObject.optString(DMRequester.KEY_USER_NAME);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(innerEcUserLoginBindInfo.userName)) {
            innerEcUserLoginBindInfo.userName = "";
        }
        innerEcUserLoginBindInfo.serviceToken = jSONObject.optString("serviceToken");
        if (obj.toString().equals(innerEcUserLoginBindInfo.serviceToken)) {
            innerEcUserLoginBindInfo.serviceToken = "";
        }
        innerEcUserLoginBindInfo.expire = jSONObject.optLong("expire");
        innerEcUserLoginBindInfo.sid = jSONObject.optString("sid");
        if (obj.toString().equals(innerEcUserLoginBindInfo.sid)) {
            innerEcUserLoginBindInfo.sid = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67594b(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = innerEcUserLoginBindInfo.userId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "userId", j);
        }
        String str = innerEcUserLoginBindInfo.userName;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, DMRequester.KEY_USER_NAME, innerEcUserLoginBindInfo.userName);
        }
        String str2 = innerEcUserLoginBindInfo.serviceToken;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "serviceToken", innerEcUserLoginBindInfo.serviceToken);
        }
        long j2 = innerEcUserLoginBindInfo.expire;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "expire", j2);
        }
        String str3 = innerEcUserLoginBindInfo.sid;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "sid", innerEcUserLoginBindInfo.sid);
        }
        return jSONObject;
    }
}
