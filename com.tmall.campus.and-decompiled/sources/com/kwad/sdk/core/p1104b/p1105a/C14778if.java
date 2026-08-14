package com.kwad.sdk.core.p1104b.p1105a;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.LiveRewardInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.if */
/* JADX INFO: loaded from: classes5.dex */
public final class C14778if implements InterfaceC14990d<LiveRewardInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67677a((LiveRewardInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67678b((LiveRewardInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67677a(LiveRewardInfo liveRewardInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        liveRewardInfo.rewardTimeSecond = jSONObject.optLong("rewardTimeSecond");
        liveRewardInfo.rewardAmount = jSONObject.optLong("rewardAmount");
        liveRewardInfo.rewardType = jSONObject.optInt(MediationConstant.KEY_REWARD_TYPE);
        liveRewardInfo.rewardVerified = jSONObject.optBoolean("rewardVerified");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67678b(LiveRewardInfo liveRewardInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = liveRewardInfo.rewardTimeSecond;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "rewardTimeSecond", j);
        }
        long j2 = liveRewardInfo.rewardAmount;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "rewardAmount", j2);
        }
        int i = liveRewardInfo.rewardType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, MediationConstant.KEY_REWARD_TYPE, i);
        }
        boolean z = liveRewardInfo.rewardVerified;
        if (z) {
            C15548ac.putValue(jSONObject, "rewardVerified", z);
        }
        return jSONObject;
    }
}
