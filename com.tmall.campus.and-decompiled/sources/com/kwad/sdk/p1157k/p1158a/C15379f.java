package com.kwad.sdk.p1157k.p1158a;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15584bj;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.k.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15379f extends C15131a implements InterfaceC14555b {
    public int bmE = -1;
    public int bmF = -1;

    /* JADX INFO: renamed from: TC */
    public static synchronized C15379f m70182TC() {
        if (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70127FF()) {
            return null;
        }
        return C15584bj.m71148TC();
    }

    /* JADX INFO: renamed from: a */
    private void m70183a(C15379f c15379f, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15379f.bmE = jSONObject.optInt("phoneCount", -1);
        c15379f.bmF = jSONObject.optInt("activePhoneCount", -1);
        super.afterToJson(jSONObject);
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m70184b(C15379f c15379f, JSONObject jSONObject) {
        C15548ac.putValue(jSONObject, "phoneCount", c15379f.bmE);
        C15548ac.putValue(jSONObject, "activePhoneCount", c15379f.bmF);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        m70183a(this, jSONObject);
        afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObjectM70184b = m70184b(this, new JSONObject());
        afterToJson(jSONObjectM70184b);
        return jSONObjectM70184b;
    }
}
