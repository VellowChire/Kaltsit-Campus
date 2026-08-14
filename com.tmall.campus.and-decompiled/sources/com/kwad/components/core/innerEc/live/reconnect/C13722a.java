package com.kwad.components.core.innerEc.live.reconnect;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.reconnect.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13722a implements InterfaceC14555b {

    /* JADX INFO: renamed from: Ut */
    public int f59177Ut;

    /* JADX INFO: renamed from: Uu */
    public String f59178Uu;

    /* JADX INFO: renamed from: Uv */
    public JSONObject f59179Uv;

    /* JADX INFO: renamed from: XH */
    public String f59180XH = "";

    /* JADX INFO: renamed from: a */
    public final void m63780a(String str, JSONObject jSONObject) {
        this.f59178Uu = str;
        this.f59179Uv = jSONObject;
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.f59177Ut = jSONObject.optInt("liveErrorCode");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("liveData");
            if (jSONObjectOptJSONObject != null) {
                this.f59180XH = jSONObjectOptJSONObject.toString();
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        return this.f59179Uv;
    }
}
