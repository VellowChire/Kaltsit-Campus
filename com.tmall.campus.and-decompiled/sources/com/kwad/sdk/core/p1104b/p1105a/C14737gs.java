package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.config.item.C14980k;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gs */
/* JADX INFO: loaded from: classes5.dex */
public final class C14737gs implements InterfaceC14990d<C14980k.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67595a((C14980k.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67596b((C14980k.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67595a(C14980k.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aRb = jSONObject.optInt("horizontalShowDuration", new Integer("180000").intValue());
        aVar.aRc = jSONObject.optInt("verticalShowDuration", new Integer("90000").intValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67596b(C14980k.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "horizontalShowDuration", aVar.aRb);
        C15548ac.putValue(jSONObject, "verticalShowDuration", aVar.aRc);
        return jSONObject;
    }
}
