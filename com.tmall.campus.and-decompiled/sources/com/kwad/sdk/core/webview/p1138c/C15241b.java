package com.kwad.sdk.core.webview.p1138c;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15241b implements InterfaceC14555b {
    public String bcX;
    public String bcY;
    public String data;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.bcX = jSONObject.optString("action");
        this.data = jSONObject.optString("data");
        this.bcY = jSONObject.optString("callback");
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "action", this.bcX);
        C15548ac.putValue(jSONObject, "data", this.data);
        C15548ac.putValue(jSONObject, "callback", this.bcY);
        return jSONObject;
    }
}
