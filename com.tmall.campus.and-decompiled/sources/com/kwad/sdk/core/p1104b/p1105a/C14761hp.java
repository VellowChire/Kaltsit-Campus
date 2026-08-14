package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.config.net.C13689b;
import com.kwad.components.core.innerEc.live.config.net.C13691d;
import com.kwad.components.core.innerEc.live.config.net.C13692e;
import com.kwad.components.core.innerEc.live.config.net.C13696i;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14761hp implements InterfaceC14990d<C13689b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67643a((C13689b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67644b((C13689b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67643a(C13689b c13689b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C13696i c13696i = new C13696i();
        c13689b.f59117Ug = c13696i;
        c13696i.parseJson(jSONObject.optJSONObject("webSocketLiveServer"));
        C13691d c13691d = new C13691d();
        c13689b.f59118Uh = c13691d;
        c13691d.parseJson(jSONObject.optJSONObject("commonData"));
        C13692e c13692e = new C13692e();
        c13689b.f59119Ui = c13692e;
        c13692e.parseJson(jSONObject.optJSONObject("livePlayData"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67644b(C13689b c13689b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.m70816a(jSONObject, "webSocketLiveServer", c13689b.f59117Ug);
        C15548ac.m70816a(jSONObject, "commonData", c13689b.f59118Uh);
        C15548ac.m70816a(jSONObject, "livePlayData", c13689b.f59119Ui);
        return jSONObject;
    }
}
