package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.dn */
/* JADX INFO: loaded from: classes5.dex */
public final class C14651dn implements InterfaceC14990d<LiveInfo.CoverUrlCdn> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67429a((LiveInfo.CoverUrlCdn) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67430b((LiveInfo.CoverUrlCdn) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67429a(LiveInfo.CoverUrlCdn coverUrlCdn, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        coverUrlCdn.coverUrlCdn = jSONObject.optString("url");
        if (JSONObject.NULL.toString().equals(coverUrlCdn.coverUrlCdn)) {
            coverUrlCdn.coverUrlCdn = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67430b(LiveInfo.CoverUrlCdn coverUrlCdn, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = coverUrlCdn.coverUrlCdn;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "url", coverUrlCdn.coverUrlCdn);
        }
        return jSONObject;
    }
}
