package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.fullscreen.p911b.C13141b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ij */
/* JADX INFO: loaded from: classes5.dex */
public final class C14782ij implements InterfaceC14990d<C13141b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67685a((C13141b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67686b((C13141b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67685a(C13141b c13141b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13141b.f55683kd = jSONObject.optLong("lastShowTimestamp");
        c13141b.f55684ke = jSONObject.optInt("currentDailyCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67686b(C13141b c13141b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c13141b.f55683kd;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastShowTimestamp", j);
        }
        int i = c13141b.f55684ke;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "currentDailyCount", i);
        }
        return jSONObject;
    }
}
