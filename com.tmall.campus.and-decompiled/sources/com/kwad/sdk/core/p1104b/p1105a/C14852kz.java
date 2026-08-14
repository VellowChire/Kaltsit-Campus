package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kz */
/* JADX INFO: loaded from: classes5.dex */
public final class C14852kz implements InterfaceC14990d<AdInfo.RewardRetryTaskInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67825a((AdInfo.RewardRetryTaskInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67826b((AdInfo.RewardRetryTaskInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67825a(AdInfo.RewardRetryTaskInfo rewardRetryTaskInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        rewardRetryTaskInfo.retryMaxTime = jSONObject.optInt("retryMaxTime");
        rewardRetryTaskInfo.rewardRetryTaskType = jSONObject.optInt("rewardRetryTaskType");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67826b(AdInfo.RewardRetryTaskInfo rewardRetryTaskInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = rewardRetryTaskInfo.retryMaxTime;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "retryMaxTime", i);
        }
        int i2 = rewardRetryTaskInfo.rewardRetryTaskType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "rewardRetryTaskType", i2);
        }
        return jSONObject;
    }
}
