package com.kwad.sdk.crash.report.upload;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class GetUploadTokenResult extends BaseResultData implements InterfaceC14555b {
    private static final long serialVersionUID = -6532478349134611769L;
    public String uploadToken;

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            this.uploadToken = jSONObject.optString("uploadToken");
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        return super.toJson();
    }

    public long getResult() {
        return this.result;
    }
}
