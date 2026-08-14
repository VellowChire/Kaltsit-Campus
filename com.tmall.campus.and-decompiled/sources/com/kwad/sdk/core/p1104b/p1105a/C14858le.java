package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.le */
/* JADX INFO: loaded from: classes5.dex */
public final class C14858le implements InterfaceC14990d<AdMatrixInfo.RotateDegreeInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67837a((AdMatrixInfo.RotateDegreeInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67838b((AdMatrixInfo.RotateDegreeInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67837a(AdMatrixInfo.RotateDegreeInfo rotateDegreeInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        rotateDegreeInfo.rotateDegree = jSONObject.optInt("rotateDegree");
        rotateDegreeInfo.direction = jSONObject.optInt("direction");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67838b(AdMatrixInfo.RotateDegreeInfo rotateDegreeInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = rotateDegreeInfo.rotateDegree;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "rotateDegree", i);
        }
        int i2 = rotateDegreeInfo.direction;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "direction", i2);
        }
        return jSONObject;
    }
}
