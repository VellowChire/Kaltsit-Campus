package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.FeedSlideConf;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.fc */
/* JADX INFO: loaded from: classes5.dex */
public final class C14694fc implements InterfaceC14990d<FeedSlideConf> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67515a((FeedSlideConf) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67516b((FeedSlideConf) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67515a(FeedSlideConf feedSlideConf, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        feedSlideConf.maxRange = jSONObject.optInt("maxRange");
        feedSlideConf.minRange = jSONObject.optInt("minRange");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67516b(FeedSlideConf feedSlideConf, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = feedSlideConf.maxRange;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "maxRange", i);
        }
        int i2 = feedSlideConf.minRange;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "minRange", i2);
        }
        return jSONObject;
    }
}
