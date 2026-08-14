package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hy */
/* JADX INFO: loaded from: classes5.dex */
public final class C14770hy implements InterfaceC14990d<LiveDetailReward> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67661a((LiveDetailReward) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67662b((LiveDetailReward) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67661a(LiveDetailReward liveDetailReward, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        liveDetailReward.success = jSONObject.optBoolean("success");
        liveDetailReward.countDownSecond = jSONObject.optLong("countDownSecond");
        liveDetailReward.hasRewardTime = jSONObject.optDouble("hasRewardTime");
        liveDetailReward.pageDataKey = jSONObject.optString("pageDataKey");
        if (JSONObject.NULL.toString().equals(liveDetailReward.pageDataKey)) {
            liveDetailReward.pageDataKey = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67662b(LiveDetailReward liveDetailReward, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = liveDetailReward.success;
        if (z) {
            C15548ac.putValue(jSONObject, "success", z);
        }
        long j = liveDetailReward.countDownSecond;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "countDownSecond", j);
        }
        double d = liveDetailReward.hasRewardTime;
        if (d != 0.0d) {
            C15548ac.putValue(jSONObject, "hasRewardTime", d);
        }
        String str = liveDetailReward.pageDataKey;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "pageDataKey", liveDetailReward.pageDataKey);
        }
        return jSONObject;
    }
}
