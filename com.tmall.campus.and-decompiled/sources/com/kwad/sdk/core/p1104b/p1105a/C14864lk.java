package com.kwad.sdk.core.p1104b.p1105a;

import com.alipay.sdk.p048m.p085s.C3770a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.monitor.C15463b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lk */
/* JADX INFO: loaded from: classes5.dex */
public final class C14864lk implements InterfaceC14990d<C15463b.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67849a((C15463b.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67850b((C15463b.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67849a(C15463b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bjg = jSONObject.optInt("ds");
        aVar.sdkVersion = jSONObject.optString(C3770a.f5518t);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.sdkVersion)) {
            aVar.sdkVersion = "";
        }
        aVar.bdL = jSONObject.optString("spv");
        if (obj.toString().equals(aVar.bdL)) {
            aVar.bdL = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67850b(C15463b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.bjg;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "ds", i);
        }
        String str = aVar.sdkVersion;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, C3770a.f5518t, aVar.sdkVersion);
        }
        String str2 = aVar.bdL;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "spv", aVar.bdL);
        }
        return jSONObject;
    }
}
