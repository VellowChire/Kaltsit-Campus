package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.network.p221ks.KSATConst;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.report.C15110h;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14626cp implements InterfaceC14990d<C15110h> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67390a((C15110h) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67391b((C15110h) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67390a(C15110h c15110h, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15110h.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
        c15110h.creativeId = jSONObject.optLong("creative_id");
        c15110h.score = jSONObject.optInt("score");
        c15110h.aVp = jSONObject.optInt("is_bidding");
        c15110h.source = jSONObject.optString("source");
        if (JSONObject.NULL.toString().equals(c15110h.source)) {
            c15110h.source = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67391b(C15110h c15110h, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c15110h.llsid;
        if (j != 0) {
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, j);
        }
        long j2 = c15110h.creativeId;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "creative_id", j2);
        }
        int i = c15110h.score;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "score", i);
        }
        int i2 = c15110h.aVp;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "is_bidding", i2);
        }
        String str = c15110h.source;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "source", c15110h.source);
        }
        return jSONObject;
    }
}
