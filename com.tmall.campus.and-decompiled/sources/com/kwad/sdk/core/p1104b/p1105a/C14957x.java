package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14094y;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C14957x implements InterfaceC14990d<C14094y.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68035a((C14094y.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68036b((C14094y.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68035a(C14094y.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.creativeId = jSONObject.optLong("creativeId", new Long(BiddingConst.ADN_ID.OTHER).longValue());
        aVar.adStyle = jSONObject.optInt("adStyle", new Integer(BiddingConst.ADN_ID.OTHER).intValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68036b(C14094y.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "creativeId", aVar.creativeId);
        C15548ac.putValue(jSONObject, "adStyle", aVar.adStyle);
        return jSONObject;
    }
}
