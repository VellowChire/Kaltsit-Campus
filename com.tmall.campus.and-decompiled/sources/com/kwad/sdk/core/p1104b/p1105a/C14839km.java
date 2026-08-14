package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.C15449d;
import com.kwad.sdk.p1162m.p1163a.C15439a;
import com.kwad.sdk.p1162m.p1163a.C15440b;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.km */
/* JADX INFO: loaded from: classes5.dex */
public final class C14839km implements InterfaceC14990d<C15449d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67799a((C15449d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67800b((C15449d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67799a(C15449d c15449d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15449d.funcSwitch = jSONObject.optLong("funcSwitch");
        c15449d.bmQ = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urlList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                c15449d.bmQ.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        c15449d.bmR = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("actConfigList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                C15449d.a aVar = new C15449d.a();
                aVar.parseJson(jSONArrayOptJSONArray2.optJSONObject(i2));
                c15449d.bmR.add(aVar);
            }
        }
        c15449d.byteCount = jSONObject.optLong("byteCount");
        c15449d.sampleRate = jSONObject.optDouble("sampleRate");
        c15449d.bmS = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("anchorNodeList");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                C15440b c15440b = new C15440b();
                c15440b.parseJson(jSONArrayOptJSONArray3.optJSONObject(i3));
                c15449d.bmS.add(c15440b);
            }
        }
        c15449d.bmI = new ArrayList();
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("aggregationCheckConfigList");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                C15439a c15439a = new C15439a();
                c15439a.parseJson(jSONArrayOptJSONArray4.optJSONObject(i4));
                c15449d.bmI.add(c15439a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67800b(C15449d c15449d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c15449d.funcSwitch;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "funcSwitch", j);
        }
        C15548ac.putValue(jSONObject, "urlList", c15449d.bmQ);
        C15548ac.putValue(jSONObject, "actConfigList", c15449d.bmR);
        long j2 = c15449d.byteCount;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "byteCount", j2);
        }
        double d = c15449d.sampleRate;
        if (d != 0.0d) {
            C15548ac.putValue(jSONObject, "sampleRate", d);
        }
        C15548ac.putValue(jSONObject, "anchorNodeList", c15449d.bmS);
        C15548ac.putValue(jSONObject, "aggregationCheckConfigList", c15449d.bmI);
        return jSONObject;
    }
}
