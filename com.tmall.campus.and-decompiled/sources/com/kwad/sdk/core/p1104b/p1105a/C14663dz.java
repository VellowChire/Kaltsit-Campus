package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.pfmonitor.model.C13901a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.dz */
/* JADX INFO: loaded from: classes5.dex */
public final class C14663dz implements InterfaceC14990d<C13901a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67453a((C13901a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67454b((C13901a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67453a(C13901a c13901a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13901a.aim = jSONObject.optString("pathName");
        if (JSONObject.NULL.toString().equals(c13901a.aim)) {
            c13901a.aim = "";
        }
        c13901a.ain = jSONObject.optInt("pathType");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67454b(C13901a c13901a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13901a.aim;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "pathName", c13901a.aim);
        }
        int i = c13901a.ain;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "pathType", i);
        }
        return jSONObject;
    }
}
