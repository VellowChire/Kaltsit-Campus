package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.online.monitor.block.BlockEvent;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nk */
/* JADX INFO: loaded from: classes5.dex */
public final class C14918nk implements InterfaceC14990d<BlockEvent.C15293a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67957a((BlockEvent.C15293a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67958b((BlockEvent.C15293a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67957a(BlockEvent.C15293a c15293a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15293a.beX = jSONObject.optLong("endTimestamp");
        c15293a.repeatCount = jSONObject.optInt("repeatCount", new Integer("1").intValue());
        c15293a.beY = jSONObject.optBoolean("runIdle");
        c15293a.beZ = jSONObject.optString("stackTraceDetail");
        if (JSONObject.NULL.toString().equals(c15293a.beZ)) {
            c15293a.beZ = "";
        }
        c15293a.bfa = jSONObject.optLong("startTimestamp");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67958b(BlockEvent.C15293a c15293a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c15293a.beX;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "endTimestamp", j);
        }
        C15548ac.putValue(jSONObject, "repeatCount", c15293a.repeatCount);
        boolean z = c15293a.beY;
        if (z) {
            C15548ac.putValue(jSONObject, "runIdle", z);
        }
        String str = c15293a.beZ;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "stackTraceDetail", c15293a.beZ);
        }
        long j2 = c15293a.bfa;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "startTimestamp", j2);
        }
        return jSONObject;
    }
}
