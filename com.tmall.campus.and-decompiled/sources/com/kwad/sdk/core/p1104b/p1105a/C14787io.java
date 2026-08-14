package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.feed.monitor.FeedPageInfo;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.io */
/* JADX INFO: loaded from: classes5.dex */
public final class C14787io implements InterfaceC14990d<FeedPageInfo.C13113a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67695a((FeedPageInfo.C13113a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67696b((FeedPageInfo.C13113a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67695a(FeedPageInfo.C13113a c13113a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13113a.materialType = jSONObject.optInt("material_type");
        c13113a.materialUrl = jSONObject.optString("material_url");
        if (JSONObject.NULL.toString().equals(c13113a.materialUrl)) {
            c13113a.materialUrl = "";
        }
        c13113a.creativeId = jSONObject.optLong("creative_id");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67696b(FeedPageInfo.C13113a c13113a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13113a.materialType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "material_type", i);
        }
        String str = c13113a.materialUrl;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "material_url", c13113a.materialUrl);
        }
        long j = c13113a.creativeId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "creative_id", j);
        }
        return jSONObject;
    }
}
