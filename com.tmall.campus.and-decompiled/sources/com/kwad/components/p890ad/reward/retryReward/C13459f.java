package com.kwad.components.p890ad.reward.retryReward;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13459f extends C15131a {

    /* JADX INFO: renamed from: BO */
    public long f57675BO;

    /* JADX INFO: renamed from: BP */
    public long f57676BP;
    public String key;
    public AdTemplate mAdTemplate;

    public C13459f() {
    }

    public C13459f(String str, AdTemplate adTemplate, long j) {
        this.key = str;
        this.mAdTemplate = adTemplate;
        this.f57675BO = j;
        this.f57676BP = System.currentTimeMillis();
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.key = jSONObject.optString("key");
            String strOptString = jSONObject.optString("adTemplate");
            AdTemplate adTemplate = new AdTemplate();
            this.mAdTemplate = adTemplate;
            adTemplate.parseJson(new JSONObject(strOptString));
            this.f57675BO = jSONObject.optLong("storeTime");
            this.f57676BP = jSONObject.optLong("stageTime");
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.key);
            C15548ac.m70816a(jSONObject, "adTemplate", this.mAdTemplate);
            C15548ac.putValue(jSONObject, "storeTime", this.f57675BO);
            C15548ac.putValue(jSONObject, "stageTime", this.f57676BP);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return jSONObject;
    }
}
