package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14082m;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gv */
/* JADX INFO: loaded from: classes5.dex */
public final class C14740gv implements InterfaceC14990d<C14082m.b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67601a((C14082m.b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67602b((C14082m.b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67601a(C14082m.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.status = jSONObject.optInt("status");
        bVar.progress = jSONObject.optInt("progress");
        bVar.soFarBytes = jSONObject.optLong("soFarBytes");
        bVar.totalBytes = jSONObject.optLong("totalBytes");
        bVar.apI = jSONObject.optInt("realProgress");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67602b(C14082m.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = bVar.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        int i2 = bVar.progress;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "progress", i2);
        }
        long j = bVar.soFarBytes;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "soFarBytes", j);
        }
        long j2 = bVar.totalBytes;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "totalBytes", j2);
        }
        int i3 = bVar.apI;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "realProgress", i3);
        }
        return jSONObject;
    }
}
