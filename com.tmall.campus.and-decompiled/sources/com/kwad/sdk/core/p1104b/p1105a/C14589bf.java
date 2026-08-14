package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1163a.C15439a;
import com.kwad.sdk.p1162m.p1163a.C15440b;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bf */
/* JADX INFO: loaded from: classes5.dex */
public final class C14589bf implements InterfaceC14990d<C15439a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67316a((C15439a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67317b((C15439a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67316a(C15439a c15439a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15439a.bmZ = jSONObject.optInt("aggregationType");
        c15439a.bna = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sdkCheckList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                c15439a.bna.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        C15440b c15440b = new C15440b();
        c15439a.bnb = c15440b;
        c15440b.parseJson(jSONObject.optJSONObject("anchorNode"));
        c15439a.bnc = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("stackCheckList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                c15439a.bnc.add((String) jSONArrayOptJSONArray2.opt(i2));
            }
        }
        c15439a.bnd = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("callStackList");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                c15439a.bnd.add((String) jSONArrayOptJSONArray3.opt(i3));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67317b(C15439a c15439a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15439a.bmZ;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "aggregationType", i);
        }
        C15548ac.putValue(jSONObject, "sdkCheckList", c15439a.bna);
        C15548ac.m70816a(jSONObject, "anchorNode", c15439a.bnb);
        C15548ac.putValue(jSONObject, "stackCheckList", c15439a.bnc);
        C15548ac.putValue(jSONObject, "callStackList", c15439a.bnd);
        return jSONObject;
    }
}
