package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.reward.p941d.C13271b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kw */
/* JADX INFO: loaded from: classes5.dex */
public final class C14849kw implements InterfaceC14990d<C13271b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67819a((C13271b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67820b((C13271b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67819a(C13271b c13271b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13271b.f56569kd = jSONObject.optLong("lastShowTimestamp");
        c13271b.f56570vn = jSONObject.optInt("showInteractCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67820b(C13271b c13271b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c13271b.f56569kd;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastShowTimestamp", j);
        }
        int i = c13271b.f56570vn;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "showInteractCount", i);
        }
        return jSONObject;
    }
}
