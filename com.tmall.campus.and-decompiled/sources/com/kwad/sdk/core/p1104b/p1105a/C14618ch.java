package com.kwad.sdk.core.p1104b.p1105a;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.online.monitor.block.C15298d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ch */
/* JADX INFO: loaded from: classes5.dex */
public final class C14618ch implements InterfaceC14990d<C15298d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67374a((C15298d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67375b((C15298d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67374a(C15298d c15298d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15298d.bff = jSONObject.optString("printerName");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15298d.bff)) {
            c15298d.bff = "";
        }
        c15298d.errorMsg = jSONObject.optString(MediationConstant.KEY_ERROR_MSG);
        if (obj.toString().equals(c15298d.errorMsg)) {
            c15298d.errorMsg = "";
        }
        c15298d.bfg = jSONObject.optBoolean("isDisable");
        c15298d.bfh = jSONObject.optBoolean("hasMatrix");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67375b(C15298d c15298d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15298d.bff;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "printerName", c15298d.bff);
        }
        String str2 = c15298d.errorMsg;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, MediationConstant.KEY_ERROR_MSG, c15298d.errorMsg);
        }
        boolean z = c15298d.bfg;
        if (z) {
            C15548ac.putValue(jSONObject, "isDisable", z);
        }
        boolean z2 = c15298d.bfh;
        if (z2) {
            C15548ac.putValue(jSONObject, "hasMatrix", z2);
        }
        return jSONObject;
    }
}
