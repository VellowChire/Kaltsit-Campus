package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.reward.p940c.C13266e;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.eu */
/* JADX INFO: loaded from: classes5.dex */
public final class C14685eu implements InterfaceC14990d<C13266e.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67497a((C13266e.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67498b((C13266e.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67497a(C13266e.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f56560vk = jSONObject.optString("dialogEvent");
        if (JSONObject.NULL.toString().equals(aVar.f56560vk)) {
            aVar.f56560vk = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67498b(C13266e.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.f56560vk;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "dialogEvent", aVar.f56560vk);
        }
        return jSONObject;
    }
}
