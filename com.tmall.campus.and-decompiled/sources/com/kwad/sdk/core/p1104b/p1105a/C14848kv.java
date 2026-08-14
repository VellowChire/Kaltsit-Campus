package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.reward.p945h.C13296b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kv */
/* JADX INFO: loaded from: classes5.dex */
public final class C14848kv implements InterfaceC14990d<C13296b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67817a((C13296b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67818b((C13296b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67817a(C13296b c13296b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13296b.f56742kd = jSONObject.optLong("lastShowTimestamp");
        c13296b.f56743vN = jSONObject.optInt("jumpDirectCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67818b(C13296b c13296b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c13296b.f56742kd;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastShowTimestamp", j);
        }
        int i = c13296b.f56743vN;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "jumpDirectCount", i);
        }
        return jSONObject;
    }
}
