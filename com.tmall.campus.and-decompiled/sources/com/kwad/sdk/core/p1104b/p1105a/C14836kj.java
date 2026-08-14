package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.core.common.inner.p124b.C4691b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.C15141a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14836kj implements InterfaceC14990d<C15141a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67793a((C15141a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67794b((C15141a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67793a(C15141a c15141a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15141a.posId = jSONObject.optLong("posId");
        c15141a.aXF = jSONObject.optInt("adPhotoCountForMedia");
        c15141a.aXG = jSONObject.optBoolean("enablePreload");
        c15141a.aXH = jSONObject.optLong("increaseAdLoadTime", new Long(C4691b.f13847b).longValue());
        c15141a.aXI = jSONObject.optInt("adLoadStrategy");
        c15141a.aXJ = jSONObject.optInt("drawAdForcedWatchTimes", new Integer("3").intValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67794b(C15141a c15141a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c15141a.posId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "posId", j);
        }
        int i = c15141a.aXF;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "adPhotoCountForMedia", i);
        }
        boolean z = c15141a.aXG;
        if (z) {
            C15548ac.putValue(jSONObject, "enablePreload", z);
        }
        C15548ac.putValue(jSONObject, "increaseAdLoadTime", c15141a.aXH);
        int i2 = c15141a.aXI;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "adLoadStrategy", i2);
        }
        C15548ac.putValue(jSONObject, "drawAdForcedWatchTimes", c15141a.aXJ);
        return jSONObject;
    }
}
