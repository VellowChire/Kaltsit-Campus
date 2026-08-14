package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gd */
/* JADX INFO: loaded from: classes5.dex */
public final class C14722gd implements InterfaceC14990d<LiveInfo.User.HeadUrl> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67565a((LiveInfo.User.HeadUrl) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67566b((LiveInfo.User.HeadUrl) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67565a(LiveInfo.User.HeadUrl headUrl, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        headUrl.cdn = jSONObject.optString("cdn");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(headUrl.cdn)) {
            headUrl.cdn = "";
        }
        headUrl.url = jSONObject.optString("url");
        if (obj.toString().equals(headUrl.url)) {
            headUrl.url = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67566b(LiveInfo.User.HeadUrl headUrl, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = headUrl.cdn;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "cdn", headUrl.cdn);
        }
        String str2 = headUrl.url;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "url", headUrl.url);
        }
        return jSONObject;
    }
}
