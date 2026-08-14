package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.base.C13677d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lh */
/* JADX INFO: loaded from: classes5.dex */
public final class C14861lh implements InterfaceC14990d<C13677d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67843a((C13677d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67844b((C13677d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67843a(C13677d c13677d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13677d.f59070Tx = jSONObject.optString("displayLikeCount");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13677d.f59070Tx)) {
            c13677d.f59070Tx = "";
        }
        c13677d.f59071Ty = jSONObject.optString("displayWatchingCount");
        if (obj.toString().equals(c13677d.f59071Ty)) {
            c13677d.f59071Ty = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67844b(C13677d c13677d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13677d.f59070Tx;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "displayLikeCount", c13677d.f59070Tx);
        }
        String str2 = c13677d.f59071Ty;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "displayWatchingCount", c13677d.f59071Ty);
        }
        return jSONObject;
    }
}
