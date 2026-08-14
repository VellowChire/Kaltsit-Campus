package com.kwad.components.core.webview.tachikoma.p1044c;

import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.c.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C14142l extends C15131a {
    public int aup;
    public int auq = -1;
    public int aur;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "insertScreenAdShowStrategy", this.aup);
        C15548ac.putValue(jSONObject, "isAutoShow", this.aur);
        int i = this.auq;
        if (i != -1) {
            C15548ac.putValue(jSONObject, "triggerType", i);
        }
        return jSONObject;
    }
}
