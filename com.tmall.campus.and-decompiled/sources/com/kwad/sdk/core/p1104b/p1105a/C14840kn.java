package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15444b;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15445c;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kn */
/* JADX INFO: loaded from: classes5.dex */
public final class C14840kn implements InterfaceC14990d<C15445c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67801a((C15445c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67802b((C15445c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67801a(C15445c c15445c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15445c.aYH = jSONObject.optInt("func_ratio_count");
        c15445c.bnB = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("func_values");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C15444b c15444b = new C15444b();
                c15444b.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                c15445c.bnB.add(c15444b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67802b(C15445c c15445c, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15445c.aYH;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "func_ratio_count", i);
        }
        C15548ac.putValue(jSONObject, "func_values", c15445c.bnB);
        return jSONObject;
    }
}
