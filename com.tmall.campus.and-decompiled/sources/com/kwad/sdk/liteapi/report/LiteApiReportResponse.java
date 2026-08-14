package com.kwad.sdk.liteapi.report;

import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class LiteApiReportResponse {
    String errorMsg;
    long result;

    public void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.result = jSONObject.optLong("result");
        this.errorMsg = jSONObject.optString(MediationConstant.KEY_ERROR_MSG);
    }

    public String toString() {
        return "LiteApiReportResponse{result=" + this.result + ", errorMsg='" + this.errorMsg + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    public boolean isLegal() {
        return this.result == 1;
    }
}
