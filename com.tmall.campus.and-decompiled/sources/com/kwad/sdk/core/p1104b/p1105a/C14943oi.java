package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.megadesign.imagepreview.DarkPageHelper;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.oi */
/* JADX INFO: loaded from: classes5.dex */
public final class C14943oi implements InterfaceC14990d<WebCloseStatus> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68007a((WebCloseStatus) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68008b((WebCloseStatus) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68007a(WebCloseStatus webCloseStatus, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        webCloseStatus.interactSuccess = jSONObject.optBoolean("interactSuccess");
        webCloseStatus.closeType = jSONObject.optInt(DarkPageHelper.ACTION_CLOSE_TYPE_PARAM);
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68008b(WebCloseStatus webCloseStatus, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = webCloseStatus.interactSuccess;
        if (z) {
            C15548ac.putValue(jSONObject, "interactSuccess", z);
        }
        int i = webCloseStatus.closeType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, DarkPageHelper.ACTION_CLOSE_TYPE_PARAM, i);
        }
        return jSONObject;
    }
}
