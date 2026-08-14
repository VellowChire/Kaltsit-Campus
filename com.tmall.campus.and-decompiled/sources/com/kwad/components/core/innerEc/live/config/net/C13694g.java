package com.kwad.components.core.innerEc.live.config.net;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.config.net.g */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13694g extends C15131a {

    /* JADX INFO: renamed from: Ur */
    public C13689b f59128Ur = new C13689b();

    /* JADX INFO: renamed from: Us */
    public C13688a f59129Us = new C13688a();

    /* JADX INFO: renamed from: Ut */
    public int f59130Ut;

    /* JADX INFO: renamed from: Uu */
    public String f59131Uu;

    /* JADX INFO: renamed from: Uv */
    public JSONObject f59132Uv;

    /* JADX INFO: renamed from: a */
    public final void m63730a(String str, JSONObject jSONObject) {
        this.f59131Uu = str;
        this.f59132Uv = jSONObject;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        return this.f59132Uv;
    }

    public final boolean isValid() {
        return this.f59130Ut == 1 && !TextUtils.isEmpty(this.f59128Ur.f59118Uh.liveStreamId);
    }

    /* JADX INFO: renamed from: rG */
    public final boolean m63731rG() {
        return this.f59130Ut != 1;
    }

    /* JADX INFO: renamed from: rH */
    public final boolean m63732rH() {
        return this.f59130Ut == 601;
    }
}
