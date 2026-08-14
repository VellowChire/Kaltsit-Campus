package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15446d;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15447e;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ms */
/* JADX INFO: loaded from: classes5.dex */
public final class C14899ms implements InterfaceC14990d<C15447e> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67919a((C15447e) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67920b((C15447e) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67919a(C15447e c15447e, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15447e.bnD = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ranger");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C15446d c15446d = new C15446d();
                c15446d.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                c15447e.bnD.add(c15446d);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67920b(C15447e c15447e, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "ranger", c15447e.bnD);
        return jSONObject;
    }
}
