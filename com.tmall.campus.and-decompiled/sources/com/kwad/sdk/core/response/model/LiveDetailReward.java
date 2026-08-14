package com.kwad.sdk.core.response.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class LiveDetailReward extends C15131a implements Serializable {
    private static final long serialVersionUID = 2222514744395688920L;
    public long countDownSecond;
    public double hasRewardTime;
    public String pageDataKey;
    public boolean success;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        return super.toJson();
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "success", this.success);
        C15548ac.putValue(jSONObject, "countDownSecond", this.countDownSecond);
        C15548ac.putValue(jSONObject, "hasRewardTime", this.hasRewardTime);
        C15548ac.putValue(jSONObject, "pageDataKey", this.pageDataKey);
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public String toString() {
        return "LiveDetailReward{success=" + this.success + ", countDownSecond=" + this.countDownSecond + ", hasRewardTime=" + this.hasRewardTime + ", pageDataKey='" + this.pageDataKey + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
