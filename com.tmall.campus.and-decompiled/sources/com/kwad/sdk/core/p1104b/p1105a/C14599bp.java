package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1043b.C14128x;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14599bp implements InterfaceC14990d<C14128x.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67336a((C14128x.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67337b((C14128x.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67336a(C14128x.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.auc = jSONObject.optBoolean("hasLoseAudioFocus");
        aVar.aud = jSONObject.optInt("audioFocusStatus");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67337b(C14128x.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = aVar.auc;
        if (z) {
            C15548ac.putValue(jSONObject, "hasLoseAudioFocus", z);
        }
        int i = aVar.aud;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "audioFocusStatus", i);
        }
        return jSONObject;
    }
}
