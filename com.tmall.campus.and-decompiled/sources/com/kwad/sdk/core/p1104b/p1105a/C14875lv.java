package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lv */
/* JADX INFO: loaded from: classes5.dex */
public final class C14875lv implements InterfaceC14990d<C14151u> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67871a((C14151u) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67872b((C14151u) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67871a(C14151u c14151u, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14151u.aux = jSONObject.optBoolean("needPromopt");
        c14151u.needReport = jSONObject.optBoolean("needReport");
        c14151u.showTime = jSONObject.optInt("showTime");
        c14151u.apv = jSONObject.optLong("playDuration");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67872b(C14151u c14151u, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = c14151u.aux;
        if (z) {
            C15548ac.putValue(jSONObject, "needPromopt", z);
        }
        boolean z2 = c14151u.needReport;
        if (z2) {
            C15548ac.putValue(jSONObject, "needReport", z2);
        }
        int i = c14151u.showTime;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "showTime", i);
        }
        long j = c14151u.apv;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "playDuration", j);
        }
        return jSONObject;
    }
}
