package com.kwad.components.p890ad.reward.model;

import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15592br;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class RewardFraudVerifyRespInfo extends BaseResultData {
    private static final long serialVersionUID = -8657363515914699792L;
    private FraudDataInfo data = new FraudDataInfo();

    public boolean isFraud() {
        return this.data.isFraud();
    }

    public int getCode() {
        return this.data.getCode();
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        try {
            String strOptString = jSONObject.optString("data");
            if (!C15592br.isNullString(strOptString)) {
                strOptString = ((InterfaceC14539e) C14513d.m67002f(InterfaceC14539e.class)).getResponseData(strOptString);
            }
            this.data.parseJson(new JSONObject(strOptString));
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData
    public JSONObject baseToJson() {
        JSONObject json = super.toJson();
        C15548ac.m70816a(json, "data", this.data);
        return json;
    }

    @KsJson
    public static class FraudDataInfo extends C15131a implements Serializable {
        private static final long serialVersionUID = -8657363515914699792L;
        public int code;
        public boolean fraud;

        public boolean isFraud() {
            return this.fraud;
        }

        public int getCode() {
            return this.code;
        }
    }
}
