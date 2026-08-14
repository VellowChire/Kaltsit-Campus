package com.kwad.components.core.innerEc.live.reconnect;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class LiveGetNewWebsocketResult extends BaseResultData {
    private static final long serialVersionUID = -1989965251888471419L;
    public C13722a mWebsocketConfig = new C13722a();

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
            this.mWebsocketConfig.m63780a(responseData, jSONObject2);
            this.mWebsocketConfig.parseJson(jSONObject2);
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }
}
