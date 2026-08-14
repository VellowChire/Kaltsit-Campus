package com.kwad.components.core.innerEc.live.config.net;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class LiveStartPlayResult extends BaseResultData {
    private static final long serialVersionUID = -978212481692450618L;
    public C13694g mStartPlayConfig = new C13694g();

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            String responseData = C14538d.getResponseData(jSONObject.optString("data"));
            if (TextUtils.isEmpty(responseData)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(responseData);
            this.mStartPlayConfig.m63730a(responseData, jSONObject2);
            this.mStartPlayConfig.parseJson(jSONObject2);
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }
}
