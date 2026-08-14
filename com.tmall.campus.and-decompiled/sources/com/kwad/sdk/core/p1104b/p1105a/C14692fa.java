package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.tachikoma.p1044c.C14139i;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.fa */
/* JADX INFO: loaded from: classes5.dex */
public final class C14692fa implements InterfaceC14990d<C14139i> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67511a((C14139i) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67512b((C14139i) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67511a(C14139i c14139i, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14139i.aun = jSONObject.optInt("motionType");
        c14139i.convertType = jSONObject.optInt("convertType");
        c14139i.auo = jSONObject.optString("convertSensitivity");
        if (JSONObject.NULL.toString().equals(c14139i.auo)) {
            c14139i.auo = "";
        }
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = new AdMatrixInfo.AdInteractionInfo();
        c14139i.interactionInfo = adInteractionInfo;
        adInteractionInfo.parseJson(jSONObject.optJSONObject("interactionInfo"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67512b(C14139i c14139i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14139i.aun;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "motionType", i);
        }
        int i2 = c14139i.convertType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "convertType", i2);
        }
        String str = c14139i.auo;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "convertSensitivity", c14139i.auo);
        }
        C15548ac.m70816a(jSONObject, "interactionInfo", c14139i.interactionInfo);
        return jSONObject;
    }
}
