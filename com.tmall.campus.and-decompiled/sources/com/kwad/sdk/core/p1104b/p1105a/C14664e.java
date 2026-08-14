package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15255d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14664e implements InterfaceC14990d<C15252a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67455a((C15252a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67456b((C15252a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67455a(C15252a c15252a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15252a.aqY = jSONObject.optBoolean("clickActionButton");
        c15252a.ara = jSONObject.optInt("area");
        c15252a.f59666nm = jSONObject.optInt("itemClickType");
        c15252a.bdg = jSONObject.optInt("convertPageType", new Integer(BiddingConst.ADN_ID.OTHER).intValue());
        C15255d c15255d = new C15255d();
        c15252a.arb = c15255d;
        c15255d.parseJson(jSONObject.optJSONObject("logParam"));
        c15252a.needReport = jSONObject.optBoolean("needReport", new Boolean("true").booleanValue());
        c15252a.creativeId = jSONObject.optLong("creativeId", new Long(BiddingConst.ADN_ID.OTHER).longValue());
        c15252a.f59665Rk = jSONObject.optString("liveItemId");
        if (JSONObject.NULL.toString().equals(c15252a.f59665Rk)) {
            c15252a.f59665Rk = "";
        }
        c15252a.bdh = jSONObject.optInt("sceneType");
        c15252a.adStyle = jSONObject.optInt("adStyle", new Integer(BiddingConst.ADN_ID.OTHER).intValue());
        c15252a.bdi = jSONObject.optBoolean("isCallbackOnly");
        c15252a.bdj = jSONObject.optBoolean("disableCallback");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67456b(C15252a c15252a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = c15252a.aqY;
        if (z) {
            C15548ac.putValue(jSONObject, "clickActionButton", z);
        }
        int i = c15252a.ara;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "area", i);
        }
        int i2 = c15252a.f59666nm;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "itemClickType", i2);
        }
        C15548ac.putValue(jSONObject, "convertPageType", c15252a.bdg);
        C15548ac.m70816a(jSONObject, "logParam", c15252a.arb);
        C15548ac.putValue(jSONObject, "needReport", c15252a.needReport);
        C15548ac.putValue(jSONObject, "creativeId", c15252a.creativeId);
        String str = c15252a.f59665Rk;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "liveItemId", c15252a.f59665Rk);
        }
        int i3 = c15252a.bdh;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "sceneType", i3);
        }
        C15548ac.putValue(jSONObject, "adStyle", c15252a.adStyle);
        boolean z2 = c15252a.bdi;
        if (z2) {
            C15548ac.putValue(jSONObject, "isCallbackOnly", z2);
        }
        boolean z3 = c15252a.bdj;
        if (z3) {
            C15548ac.putValue(jSONObject, "disableCallback", z3);
        }
        return jSONObject;
    }
}
