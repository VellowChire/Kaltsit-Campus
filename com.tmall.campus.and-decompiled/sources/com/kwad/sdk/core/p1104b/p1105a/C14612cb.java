package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.logger.BaseInnerEcMsg;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cb */
/* JADX INFO: loaded from: classes5.dex */
public final class C14612cb implements InterfaceC14990d<BaseInnerEcMsg> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67362a((BaseInnerEcMsg) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67363b((BaseInnerEcMsg) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67362a(BaseInnerEcMsg baseInnerEcMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        baseInnerEcMsg.adStyle = jSONObject.optInt("ad_style");
        baseInnerEcMsg.materialType = jSONObject.optInt("material_type");
        baseInnerEcMsg.userId = jSONObject.optString("user_id");
        if (JSONObject.NULL.toString().equals(baseInnerEcMsg.userId)) {
            baseInnerEcMsg.userId = "";
        }
        baseInnerEcMsg.status = jSONObject.optInt("status");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67363b(BaseInnerEcMsg baseInnerEcMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = baseInnerEcMsg.adStyle;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "ad_style", i);
        }
        int i2 = baseInnerEcMsg.materialType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "material_type", i2);
        }
        String str = baseInnerEcMsg.userId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "user_id", baseInnerEcMsg.userId);
        }
        int i3 = baseInnerEcMsg.status;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "status", i3);
        }
        return jSONObject;
    }
}
