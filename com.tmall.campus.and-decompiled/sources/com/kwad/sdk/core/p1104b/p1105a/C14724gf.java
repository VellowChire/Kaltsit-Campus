package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.webview.p1134b.p1135a.C15231a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gf */
/* JADX INFO: loaded from: classes5.dex */
public final class C14724gf implements InterfaceC14990d<C15231a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67569a((C15231a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67570b((C15231a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67569a(C15231a c15231a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15231a.bcL = jSONObject.optString("Access-Control-Allow-Origin");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15231a.bcL)) {
            c15231a.bcL = "";
        }
        c15231a.bcM = jSONObject.optString("Timing-Allow-Origin");
        if (obj.toString().equals(c15231a.bcM)) {
            c15231a.bcM = "";
        }
        c15231a.bcN = jSONObject.optString("content-type");
        if (obj.toString().equals(c15231a.bcN)) {
            c15231a.bcN = "";
        }
        c15231a.bcO = jSONObject.optString("Date");
        if (obj.toString().equals(c15231a.bcO)) {
            c15231a.bcO = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67570b(C15231a c15231a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15231a.bcL;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "Access-Control-Allow-Origin", c15231a.bcL);
        }
        String str2 = c15231a.bcM;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "Timing-Allow-Origin", c15231a.bcM);
        }
        String str3 = c15231a.bcN;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "content-type", c15231a.bcN);
        }
        String str4 = c15231a.bcO;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "Date", c15231a.bcO);
        }
        return jSONObject;
    }
}
