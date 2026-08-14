package com.kwad.components.core.emotion;

import androidx.annotation.Nullable;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15592br;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class EmotionPackageResponse extends BaseResultData {
    private static final String TAG = "EmotionPackageResponse";
    private static final long serialVersionUID = 2114619600151182932L;
    private JSONArray data;

    public String getFullJson() {
        return toJson().toString();
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        String strOptString = jSONObject.optString("data");
        if (!C15592br.isNullString(strOptString)) {
            strOptString = ((InterfaceC14539e) C14513d.m67002f(InterfaceC14539e.class)).getResponseData(strOptString);
        }
        try {
            this.data = new JSONArray(strOptString);
        } catch (JSONException e) {
            C14994c.m68256w(TAG, "parseJson error" + e.getMessage());
        }
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        C15548ac.putValue(json, "data", this.data);
        return json;
    }
}
