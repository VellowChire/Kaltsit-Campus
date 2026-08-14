package com.kwad.sdk.core.webview.request;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15592br;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class WebCardGetDataResponse extends BaseResultData implements InterfaceC14555b, Serializable {
    private static final String TAG = "WebCardGetDataResponse";
    private static final long serialVersionUID = 2407409365862659643L;
    public JSONObject data;
    public JSONArray impAdInfo;

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("impAdInfo");
            if (!C15592br.isNullString(strOptString)) {
                String responseData = C14538d.getResponseData(strOptString);
                if (C15592br.isNullString(responseData)) {
                    return;
                }
                this.impAdInfo = new JSONArray(responseData);
                return;
            }
            String strOptString2 = jSONObject.optString("data");
            if (C15592br.isNullString(strOptString2)) {
                return;
            }
            this.data = new JSONObject(C14538d.getResponseData(strOptString2));
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        JSONObject jSONObject = this.data;
        if (jSONObject != null) {
            C15548ac.putValue(json, "data", jSONObject);
        }
        JSONArray jSONArray = this.impAdInfo;
        if (jSONArray != null) {
            C15548ac.putValue(json, "impAdInfo", jSONArray);
        }
        return json;
    }
}
