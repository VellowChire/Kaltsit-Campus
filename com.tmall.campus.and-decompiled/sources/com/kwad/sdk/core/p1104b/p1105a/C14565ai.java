package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.core.common.p119f.C4589n;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.adlog.p1102b.C14551d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ai */
/* JADX INFO: loaded from: classes5.dex */
public final class C14565ai implements InterfaceC14990d<C14551d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67268a((C14551d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67269b((C14551d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67268a(C14551d c14551d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14551d.status = jSONObject.optInt("status");
        c14551d.aKB = jSONObject.optString("final_url");
        if (JSONObject.NULL.toString().equals(c14551d.aKB)) {
            c14551d.aKB = "";
        }
        c14551d.aKI = jSONObject.optInt("ad_action_type");
        c14551d.aMd = jSONObject.optInt("cache_type", new Integer("0").intValue());
        c14551d.retryCount = jSONObject.optInt(C4589n.b.f12144h, new Integer("0").intValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67269b(C14551d c14551d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14551d.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str = c14551d.aKB;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "final_url", c14551d.aKB);
        }
        int i2 = c14551d.aKI;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "ad_action_type", i2);
        }
        C15548ac.putValue(jSONObject, "cache_type", c14551d.aMd);
        C15548ac.putValue(jSONObject, C4589n.b.f12144h, c14551d.retryCount);
        return jSONObject;
    }
}
