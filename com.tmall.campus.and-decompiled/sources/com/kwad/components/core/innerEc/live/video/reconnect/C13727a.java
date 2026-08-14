package com.kwad.components.core.innerEc.live.video.reconnect;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.video.reconnect.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13727a implements InterfaceC14555b {

    /* JADX INFO: renamed from: Uu */
    public String f59183Uu;

    /* JADX INFO: renamed from: Uv */
    public JSONObject f59184Uv;

    /* JADX INFO: renamed from: XR */
    public String f59185XR;

    /* JADX INFO: renamed from: a */
    public final void m63785a(String str, JSONObject jSONObject) {
        this.f59183Uu = str;
        this.f59184Uv = jSONObject;
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f59185XR = jSONObject.optString("livePlayData");
        }
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        return this.f59184Uv;
    }
}
