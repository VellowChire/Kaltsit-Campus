package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.C15260a;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.do */
/* JADX INFO: loaded from: classes5.dex */
public final class C14652do implements InterfaceC14990d<C15260a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67431a((C15260a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67432b((C15260a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67431a(C15260a c15260a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15260a.bds = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("appIdList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                c15260a.bds.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        c15260a.bdt = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdkVersionList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                c15260a.bdt.add((String) jSONArrayOptJSONArray2.opt(i2));
            }
        }
        c15260a.bdu = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("stacktraceList");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                c15260a.bdu.add((String) jSONArrayOptJSONArray3.opt(i3));
            }
        }
        c15260a.bdv = jSONObject.optDouble("crashUploadRate", new Double("1.0").doubleValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67432b(C15260a c15260a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "appIdList", c15260a.bds);
        C15548ac.putValue(jSONObject, "sdkVersionList", c15260a.bdt);
        C15548ac.putValue(jSONObject, "stacktraceList", c15260a.bdu);
        C15548ac.putValue(jSONObject, "crashUploadRate", c15260a.bdv);
        return jSONObject;
    }
}
