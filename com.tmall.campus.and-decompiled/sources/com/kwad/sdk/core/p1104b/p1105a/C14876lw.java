package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lw */
/* JADX INFO: loaded from: classes5.dex */
public final class C14876lw implements InterfaceC14990d<AdInfo.SlideConvertInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67873a((AdInfo.SlideConvertInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67874b((AdInfo.SlideConvertInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67873a(AdInfo.SlideConvertInfo slideConvertInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        slideConvertInfo.convertDistance = jSONObject.optInt("convertDistance");
        slideConvertInfo.convertSlideDirection = jSONObject.optString("convertSlideDirection");
        if (JSONObject.NULL.toString().equals(slideConvertInfo.convertSlideDirection)) {
            slideConvertInfo.convertSlideDirection = "";
        }
        slideConvertInfo.convertAngle = jSONObject.optInt("convertAngle");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67874b(AdInfo.SlideConvertInfo slideConvertInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = slideConvertInfo.convertDistance;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "convertDistance", i);
        }
        String str = slideConvertInfo.convertSlideDirection;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "convertSlideDirection", slideConvertInfo.convertSlideDirection);
        }
        int i2 = slideConvertInfo.convertAngle;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "convertAngle", i2);
        }
        return jSONObject;
    }
}
