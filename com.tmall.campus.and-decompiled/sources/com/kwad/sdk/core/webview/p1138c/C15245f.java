package com.kwad.sdk.core.webview.p1138c;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.c.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15245f implements InterfaceC14555b {
    public final InterfaceC14555b bcZ;
    public final int result = 1;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    public C15245f(InterfaceC14555b interfaceC14555b) {
        this.bcZ = interfaceC14555b;
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "result", this.result);
        C15548ac.m70816a(jSONObject, "data", this.bcZ);
        return jSONObject;
    }
}
