package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14079j;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.fv */
/* JADX INFO: loaded from: classes5.dex */
public final class C14713fv implements InterfaceC14990d<C14079j.b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67547a((C14079j.b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67548b((C14079j.b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67547a(C14079j.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.apD = jSONObject.optInt("playableSrc");
        bVar.apE = jSONObject.optInt("isMiddleEnd");
        bVar.aaV = jSONObject.optInt("adType");
        bVar.apF = jSONObject.optString("showTime");
        if (JSONObject.NULL.toString().equals(bVar.apF)) {
            bVar.apF = "";
        }
        bVar.convertCount = jSONObject.optInt("convertCount");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67548b(C14079j.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = bVar.apD;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "playableSrc", i);
        }
        int i2 = bVar.apE;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "isMiddleEnd", i2);
        }
        int i3 = bVar.aaV;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "adType", i3);
        }
        String str = bVar.apF;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "showTime", bVar.apF);
        }
        int i4 = bVar.convertCount;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "convertCount", i4);
        }
        return jSONObject;
    }
}
