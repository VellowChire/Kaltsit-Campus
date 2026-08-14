package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.core.common.p119f.C4589n;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.adlog.p1102b.C14549b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ah */
/* JADX INFO: loaded from: classes5.dex */
public final class C14564ah implements InterfaceC14990d<C14549b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67266a((C14549b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67267b((C14549b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67266a(C14549b c14549b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14549b.status = jSONObject.optInt("status");
        c14549b.aKI = jSONObject.optInt("ad_action_type");
        c14549b.retryCount = jSONObject.optInt(C4589n.b.f12144h);
        c14549b.aLP = jSONObject.optInt("retry_error_code");
        c14549b.aLQ = jSONObject.optString("retry_error_msg");
        if (JSONObject.NULL.toString().equals(c14549b.aLQ)) {
            c14549b.aLQ = "";
        }
        c14549b.aMa = jSONObject.optInt("cache_total_num");
        c14549b.aMb = jSONObject.optInt("cache_num");
        c14549b.aMc = jSONObject.optLong("cacheTimeMs");
        c14549b.aLZ = jSONObject.optBoolean("retry_only");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67267b(C14549b c14549b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14549b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        int i2 = c14549b.aKI;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "ad_action_type", i2);
        }
        int i3 = c14549b.retryCount;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, C4589n.b.f12144h, i3);
        }
        int i4 = c14549b.aLP;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "retry_error_code", i4);
        }
        String str = c14549b.aLQ;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "retry_error_msg", c14549b.aLQ);
        }
        int i5 = c14549b.aMa;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "cache_total_num", i5);
        }
        int i6 = c14549b.aMb;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "cache_num", i6);
        }
        long j = c14549b.aMc;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "cacheTimeMs", j);
        }
        boolean z = c14549b.aLZ;
        if (z) {
            C15548ac.putValue(jSONObject, "retry_only", z);
        }
        return jSONObject;
    }
}
