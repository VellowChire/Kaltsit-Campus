package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.dp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14653dp implements InterfaceC14990d<AdInfo.CutRuleInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67433a((AdInfo.CutRuleInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67434b((AdInfo.CutRuleInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67433a(AdInfo.CutRuleInfo cutRuleInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cutRuleInfo.picHeight = jSONObject.optInt("picHeight");
        cutRuleInfo.viewTopMargin = jSONObject.optInt("viewTopMargin");
        cutRuleInfo.safeAreaHeight = jSONObject.optInt("safeAreaHeight");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67434b(AdInfo.CutRuleInfo cutRuleInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = cutRuleInfo.picHeight;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "picHeight", i);
        }
        int i2 = cutRuleInfo.viewTopMargin;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "viewTopMargin", i2);
        }
        int i3 = cutRuleInfo.safeAreaHeight;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "safeAreaHeight", i3);
        }
        return jSONObject;
    }
}
