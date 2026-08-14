package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1152h.p1153a.C15350a;
import com.kwad.sdk.p1152h.p1153a.C15351b;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.js */
/* JADX INFO: loaded from: classes5.dex */
public final class C14818js implements InterfaceC14990d<C15350a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67757a((C15350a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67758b((C15350a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67757a(C15350a c15350a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15350a.sceneId = jSONObject.optString("sceneId");
        if (JSONObject.NULL.toString().equals(c15350a.sceneId)) {
            c15350a.sceneId = "";
        }
        c15350a.bgF = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.KEY_PACKAGES);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C15351b c15351b = new C15351b();
                c15351b.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                c15350a.bgF.add(c15351b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67758b(C15350a c15350a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15350a.sceneId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "sceneId", c15350a.sceneId);
        }
        C15548ac.putValue(jSONObject, Constants.KEY_PACKAGES, c15350a.bgF);
        return jSONObject;
    }
}
