package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.threads.C15163b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nh */
/* JADX INFO: loaded from: classes5.dex */
public final class C14915nh implements InterfaceC14990d<C15163b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67951a((C15163b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67952b((C15163b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67951a(C15163b c15163b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15163b.aYy = jSONObject.optString("pool_name");
        if (JSONObject.NULL.toString().equals(c15163b.aYy)) {
            c15163b.aYy = "";
        }
        c15163b.aYz = jSONObject.optInt("core_pool_size");
        c15163b.aYA = jSONObject.optInt("max_pool_size");
        c15163b.aYB = jSONObject.optInt("current_pool_size");
        c15163b.aYC = jSONObject.optInt("active_count");
        c15163b.aYD = jSONObject.optLong("task_wait_avg_ms");
        c15163b.aYE = jSONObject.optLong("task_succ_count");
        c15163b.interval = jSONObject.optLong("interval_ms");
        c15163b.aYF = jSONObject.optInt("queue_size");
        c15163b.aYG = jSONObject.optLong("pass_timestamp");
        c15163b.aYH = jSONObject.optInt("func_ratio_count");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67952b(C15163b c15163b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15163b.aYy;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "pool_name", c15163b.aYy);
        }
        int i = c15163b.aYz;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "core_pool_size", i);
        }
        int i2 = c15163b.aYA;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "max_pool_size", i2);
        }
        int i3 = c15163b.aYB;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "current_pool_size", i3);
        }
        int i4 = c15163b.aYC;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "active_count", i4);
        }
        long j = c15163b.aYD;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "task_wait_avg_ms", j);
        }
        long j2 = c15163b.aYE;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "task_succ_count", j2);
        }
        long j3 = c15163b.interval;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "interval_ms", j3);
        }
        int i5 = c15163b.aYF;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "queue_size", i5);
        }
        long j4 = c15163b.aYG;
        if (j4 != 0) {
            C15548ac.putValue(jSONObject, "pass_timestamp", j4);
        }
        int i6 = c15163b.aYH;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "func_ratio_count", i6);
        }
        return jSONObject;
    }
}
