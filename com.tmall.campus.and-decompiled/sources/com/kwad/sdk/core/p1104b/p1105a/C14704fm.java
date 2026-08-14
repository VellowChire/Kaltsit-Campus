package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.reward.model.RewardFraudVerifyRespInfo;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.fm */
/* JADX INFO: loaded from: classes5.dex */
public final class C14704fm implements InterfaceC14990d<RewardFraudVerifyRespInfo.FraudDataInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67529a((RewardFraudVerifyRespInfo.FraudDataInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67530b((RewardFraudVerifyRespInfo.FraudDataInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67529a(RewardFraudVerifyRespInfo.FraudDataInfo fraudDataInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        fraudDataInfo.fraud = jSONObject.optBoolean("fraud");
        fraudDataInfo.code = jSONObject.optInt("code");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67530b(RewardFraudVerifyRespInfo.FraudDataInfo fraudDataInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = fraudDataInfo.fraud;
        if (z) {
            C15548ac.putValue(jSONObject, "fraud", z);
        }
        int i = fraudDataInfo.code;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "code", i);
        }
        return jSONObject;
    }
}
