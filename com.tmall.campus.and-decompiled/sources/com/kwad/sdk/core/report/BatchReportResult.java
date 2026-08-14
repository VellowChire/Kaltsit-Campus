package com.kwad.sdk.core.report;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BatchReportResult extends BaseResultData implements InterfaceC14555b {
    private long interval;

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.interval = jSONObject.optLong("interval");
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        C15548ac.putValue(json, "interval", this.interval);
        return json;
    }

    public long getResult() {
        return this.result;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public long getInterval() {
        return this.interval;
    }
}
