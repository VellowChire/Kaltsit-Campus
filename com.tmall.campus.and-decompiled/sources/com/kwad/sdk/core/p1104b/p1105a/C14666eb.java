package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.pfmonitor.model.C13901a;
import com.kwad.components.core.pfmonitor.model.C13902b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.eb */
/* JADX INFO: loaded from: classes5.dex */
public final class C14666eb implements InterfaceC14990d<C13902b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67459a((C13902b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67460b((C13902b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67459a(C13902b c13902b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13902b.aio = jSONObject.optInt("fileThreshold");
        c13902b.aip = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("targetDiskPathList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C13901a c13901a = new C13901a();
                c13901a.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                c13902b.aip.add(c13901a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67460b(C13902b c13902b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13902b.aio;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "fileThreshold", i);
        }
        C15548ac.putValue(jSONObject, "targetDiskPathList", c13902b.aip);
        return jSONObject;
    }
}
