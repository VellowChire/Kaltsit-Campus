package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.adlog.p1101a.C14546c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ak */
/* JADX INFO: loaded from: classes5.dex */
public final class C14567ak implements InterfaceC14990d<C14546c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67272a((C14546c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67273b((C14546c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67272a(C14546c c14546c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14546c.aLV = jSONObject.optBoolean("retrySwitch");
        c14546c.aLW = jSONObject.optInt("retryCountConfig", new Integer("1").intValue());
        c14546c.aLX = jSONObject.optLong("cacheExpireTime", new Long("600").longValue());
        c14546c.aLY = jSONObject.optInt("retryQueueSize", new Integer("10").intValue());
        c14546c.aLZ = jSONObject.optBoolean("retryCountFeeOnly");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67273b(C14546c c14546c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = c14546c.aLV;
        if (z) {
            C15548ac.putValue(jSONObject, "retrySwitch", z);
        }
        C15548ac.putValue(jSONObject, "retryCountConfig", c14546c.aLW);
        C15548ac.putValue(jSONObject, "cacheExpireTime", c14546c.aLX);
        C15548ac.putValue(jSONObject, "retryQueueSize", c14546c.aLY);
        boolean z2 = c14546c.aLZ;
        if (z2) {
            C15548ac.putValue(jSONObject, "retryCountFeeOnly", z2);
        }
        return jSONObject;
    }
}
