package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.request.model.C13952b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bq */
/* JADX INFO: loaded from: classes5.dex */
public final class C14600bq implements InterfaceC14990d<C13952b.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67338a((C13952b.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67339b((C13952b.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67338a(C13952b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.streamType = jSONObject.optInt("streamType");
        aVar.ako = jSONObject.optInt("maxVolume");
        aVar.akp = jSONObject.optInt("minVolume");
        aVar.akq = jSONObject.optInt("currentVolume");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67339b(C13952b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.streamType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "streamType", i);
        }
        int i2 = aVar.ako;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "maxVolume", i2);
        }
        int i3 = aVar.akp;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "minVolume", i3);
        }
        int i4 = aVar.akq;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "currentVolume", i4);
        }
        return jSONObject;
    }
}
