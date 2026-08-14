package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14842kp implements InterfaceC14990d<AdGlobalConfigInfo.RefreshToken> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67805a((AdGlobalConfigInfo.RefreshToken) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67806b((AdGlobalConfigInfo.RefreshToken) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67805a(AdGlobalConfigInfo.RefreshToken refreshToken, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        refreshToken.userId = jSONObject.optLong("userId");
        refreshToken.serviceToken = jSONObject.optString("serviceToken");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(refreshToken.serviceToken)) {
            refreshToken.serviceToken = "";
        }
        refreshToken.userName = jSONObject.optString(DMRequester.KEY_USER_NAME);
        if (obj.toString().equals(refreshToken.userName)) {
            refreshToken.userName = "";
        }
        refreshToken.expire = jSONObject.optLong("expire");
        refreshToken.sid = jSONObject.optString("sid");
        if (obj.toString().equals(refreshToken.sid)) {
            refreshToken.sid = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67806b(AdGlobalConfigInfo.RefreshToken refreshToken, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = refreshToken.userId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "userId", j);
        }
        String str = refreshToken.serviceToken;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "serviceToken", refreshToken.serviceToken);
        }
        String str2 = refreshToken.userName;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, DMRequester.KEY_USER_NAME, refreshToken.userName);
        }
        long j2 = refreshToken.expire;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "expire", j2);
        }
        String str3 = refreshToken.sid;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "sid", refreshToken.sid);
        }
        return jSONObject;
    }
}
