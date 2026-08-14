package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jh */
/* JADX INFO: loaded from: classes5.dex */
public final class C14807jh implements InterfaceC14990d<C14027a.c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67735a((C14027a.c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67736b((C14027a.c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67735a(C14027a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.errorCode = jSONObject.optInt("errorCode");
        cVar.apu = jSONObject.optInt("extra");
        cVar.apv = jSONObject.optLong("playDuration");
        cVar.apw = jSONObject.optBoolean("clickRewardDialog");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67736b(C14027a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = cVar.errorCode;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "errorCode", i);
        }
        int i2 = cVar.apu;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "extra", i2);
        }
        long j = cVar.apv;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "playDuration", j);
        }
        boolean z = cVar.apw;
        if (z) {
            C15548ac.putValue(jSONObject, "clickRewardDialog", z);
        }
        return jSONObject;
    }
}
