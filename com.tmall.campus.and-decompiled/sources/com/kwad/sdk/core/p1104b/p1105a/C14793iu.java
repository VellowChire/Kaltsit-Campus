package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.p988a.C13643a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.iu */
/* JADX INFO: loaded from: classes5.dex */
public final class C14793iu implements InterfaceC14990d<C13643a.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67707a((C13643a.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67708b((C13643a.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67707a(C13643a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f58862TB = jSONObject.optString("mCookieJson");
        if (JSONObject.NULL.toString().equals(aVar.f58862TB)) {
            aVar.f58862TB = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67708b(C13643a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.f58862TB;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "mCookieJson", aVar.f58862TB);
        }
        return jSONObject;
    }
}
