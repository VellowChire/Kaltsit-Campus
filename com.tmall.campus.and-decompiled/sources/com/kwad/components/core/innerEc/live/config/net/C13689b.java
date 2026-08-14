package com.kwad.components.core.innerEc.live.config.net;

import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.config.net.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13689b extends C15131a {

    /* JADX INFO: renamed from: Ug */
    public C13696i f59117Ug;

    /* JADX INFO: renamed from: Uh */
    public C13691d f59118Uh;

    /* JADX INFO: renamed from: Ui */
    public C13692e f59119Ui;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C13696i c13696i = new C13696i();
        this.f59117Ug = c13696i;
        C15548ac.m70815a(c13696i, jSONObject.optString("webSocketLiveServer"));
        C13691d c13691d = new C13691d();
        this.f59118Uh = c13691d;
        C15548ac.m70815a(c13691d, jSONObject.optString("commonData"));
        C13692e c13692e = new C13692e();
        this.f59119Ui = c13692e;
        C15548ac.m70815a(c13692e, jSONObject.optString("livePlayData"));
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.m70816a(jSONObject, "webSocketLiveServer", this.f59117Ug);
        C15548ac.m70816a(jSONObject, "commonData", this.f59118Uh);
        C15548ac.m70816a(jSONObject, "livePlayData", this.f59119Ui);
        return jSONObject;
    }
}
