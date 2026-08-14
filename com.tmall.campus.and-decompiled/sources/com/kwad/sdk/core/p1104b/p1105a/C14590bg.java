package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15443a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bg */
/* JADX INFO: loaded from: classes5.dex */
public final class C14590bg implements InterfaceC14990d<C15443a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67318a((C15443a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67319b((C15443a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67318a(C15443a c15443a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15443a.bnv = jSONObject.optInt("aggregation_sdk_type");
        c15443a.bnw = jSONObject.optString("aggregation_version");
        if (JSONObject.NULL.toString().equals(c15443a.bnw)) {
            c15443a.bnw = "";
        }
        c15443a.bnx = jSONObject.optInt("crash_times");
        c15443a.bny = jSONObject.optInt("call_ks_union_times");
        c15443a.bnz = jSONObject.optLong("ks_launch_delay");
        c15443a.bnA = jSONObject.optLong("aggregation_launch_delay");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67319b(C15443a c15443a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15443a.bnv;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "aggregation_sdk_type", i);
        }
        String str = c15443a.bnw;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "aggregation_version", c15443a.bnw);
        }
        int i2 = c15443a.bnx;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "crash_times", i2);
        }
        int i3 = c15443a.bny;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "call_ks_union_times", i3);
        }
        long j = c15443a.bnz;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "ks_launch_delay", j);
        }
        long j2 = c15443a.bnA;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "aggregation_launch_delay", j2);
        }
        return jSONObject;
    }
}
