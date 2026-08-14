package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.p996f.C13706a;
import com.kwad.components.core.innerEc.live.p996f.C13707b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lt */
/* JADX INFO: loaded from: classes5.dex */
public final class C14873lt implements InterfaceC14990d<C13706a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67867a((C13706a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67868b((C13706a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67867a(C13706a c13706a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13706a.f59146Xt = jSONObject.optString("sellerId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13706a.f59146Xt)) {
            c13706a.f59146Xt = "";
        }
        c13706a.liveStreamId = jSONObject.optString("liveStreamId");
        if (obj.toString().equals(c13706a.liveStreamId)) {
            c13706a.liveStreamId = "";
        }
        c13706a.f59147Xu = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pendantInfoList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C13707b c13707b = new C13707b();
                c13707b.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                c13706a.f59147Xu.add(c13707b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67868b(C13706a c13706a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13706a.f59146Xt;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "sellerId", c13706a.f59146Xt);
        }
        String str2 = c13706a.liveStreamId;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "liveStreamId", c13706a.liveStreamId);
        }
        C15548ac.putValue(jSONObject, "pendantInfoList", c13706a.f59147Xu);
        return jSONObject;
    }
}
