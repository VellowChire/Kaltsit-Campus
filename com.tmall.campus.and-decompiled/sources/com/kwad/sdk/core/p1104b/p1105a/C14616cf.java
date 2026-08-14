package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import com.kwad.sdk.crash.online.monitor.p1144a.C15291b;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cf */
/* JADX INFO: loaded from: classes5.dex */
public final class C14616cf implements InterfaceC14990d<C15290a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67370a((C15290a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67371b((C15290a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67370a(C15290a c15290a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15290a.bfn = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("systemFilterList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                c15290a.bfn.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        c15290a.bfo = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdkFilterList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                c15290a.bfo.add((String) jSONArrayOptJSONArray2.opt(i2));
            }
        }
        c15290a.bfp = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("matrixPrinterNameList");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                c15290a.bfp.add((String) jSONArrayOptJSONArray3.opt(i3));
            }
        }
        c15290a.bfq = new ArrayList();
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("commonPrinterNameList");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                c15290a.bfq.add((String) jSONArrayOptJSONArray4.opt(i4));
            }
        }
        c15290a.bfr = new ArrayList();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("featureConfigList");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                C15291b c15291b = new C15291b();
                c15291b.parseJson(jSONArrayOptJSONArray5.optJSONObject(i5));
                c15290a.bfr.add(c15291b);
            }
        }
        c15290a.bft = jSONObject.optInt("afterFilterSystemCheckNum", new Integer("5").intValue());
        c15290a.bfu = jSONObject.optInt("batchNum", new Integer("10").intValue());
        c15290a.aJV = jSONObject.optDouble("ratio", new Double("0.01").doubleValue());
        c15290a.bfv = jSONObject.optInt("monitorSwitch");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67371b(C15290a c15290a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "systemFilterList", c15290a.bfn);
        C15548ac.putValue(jSONObject, "sdkFilterList", c15290a.bfo);
        C15548ac.putValue(jSONObject, "matrixPrinterNameList", c15290a.bfp);
        C15548ac.putValue(jSONObject, "commonPrinterNameList", c15290a.bfq);
        C15548ac.putValue(jSONObject, "featureConfigList", c15290a.bfr);
        C15548ac.putValue(jSONObject, "afterFilterSystemCheckNum", c15290a.bft);
        C15548ac.putValue(jSONObject, "batchNum", c15290a.bfu);
        C15548ac.putValue(jSONObject, "ratio", c15290a.aJV);
        int i = c15290a.bfv;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "monitorSwitch", i);
        }
        return jSONObject;
    }
}
