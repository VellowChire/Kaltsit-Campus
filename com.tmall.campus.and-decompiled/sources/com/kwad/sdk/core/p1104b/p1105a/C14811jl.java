package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.request.model.C15127d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jl */
/* JADX INFO: loaded from: classes5.dex */
public final class C14811jl implements InterfaceC14990d<C15127d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67743a((C15127d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67744b((C15127d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67743a(C15127d c15127d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15127d.aXo = jSONObject.optString("mac");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15127d.aXo)) {
            c15127d.aXo = "";
        }
        c15127d.aXp = jSONObject.optString("kMac");
        if (obj.toString().equals(c15127d.aXp)) {
            c15127d.aXp = "";
        }
        c15127d.aXq = jSONObject.optInt("connectionType");
        c15127d.operatorType = jSONObject.optInt("operatorType");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67744b(C15127d c15127d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15127d.aXo;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "mac", c15127d.aXo);
        }
        String str2 = c15127d.aXp;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "kMac", c15127d.aXp);
        }
        int i = c15127d.aXq;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "connectionType", i);
        }
        int i2 = c15127d.operatorType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "operatorType", i2);
        }
        return jSONObject;
    }
}
