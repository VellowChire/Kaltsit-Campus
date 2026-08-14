package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.model.SDKInitMsg;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14863lj implements InterfaceC14990d<SDKInitMsg> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67847a((SDKInitMsg) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67848b((SDKInitMsg) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67847a(SDKInitMsg sDKInitMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        sDKInitMsg.launchIntervalTime = jSONObject.optLong("init_launch_interval_time");
        sDKInitMsg.totalDurationTime = jSONObject.optLong("init_total_duration_time");
        sDKInitMsg.initStatus = jSONObject.optInt("init_status", new Integer("0").intValue());
        sDKInitMsg.errorReason = jSONObject.optString("error_reason");
        if (JSONObject.NULL.toString().equals(sDKInitMsg.errorReason)) {
            sDKInitMsg.errorReason = "";
        }
        sDKInitMsg.initCount = jSONObject.optInt("init_count");
        sDKInitMsg.initProcess = jSONObject.optInt("init_process");
        sDKInitMsg.initThread = jSONObject.optInt("init_thread");
        sDKInitMsg.intDynamicSDK = jSONObject.optInt("init_dynamic_sdk");
        sDKInitMsg.intBuildNumber = jSONObject.optInt("init_build_number");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67848b(SDKInitMsg sDKInitMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = sDKInitMsg.launchIntervalTime;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "init_launch_interval_time", j);
        }
        long j2 = sDKInitMsg.totalDurationTime;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "init_total_duration_time", j2);
        }
        C15548ac.putValue(jSONObject, "init_status", sDKInitMsg.initStatus);
        String str = sDKInitMsg.errorReason;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "error_reason", sDKInitMsg.errorReason);
        }
        int i = sDKInitMsg.initCount;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "init_count", i);
        }
        int i2 = sDKInitMsg.initProcess;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "init_process", i2);
        }
        int i3 = sDKInitMsg.initThread;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "init_thread", i3);
        }
        int i4 = sDKInitMsg.intDynamicSDK;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "init_dynamic_sdk", i4);
        }
        int i5 = sDKInitMsg.intBuildNumber;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "init_build_number", i5);
        }
        return jSONObject;
    }
}
