package com.byazt.p752ws;

import com.byazt.lgj.C8791a;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 417})
public class C10518h extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public JSONObject f48001vf;

    public C10518h(JSONObject jSONObject) {
        this.f48001vf = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51448vf(C8213cz c8213cz, JSONObject jSONObject) {
        c8213cz.m37276vf("getData", (AbstractC8219i<?, ?>) new C10518h(jSONObject));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        return C8791a.m40899vf(this.f48001vf, jSONObject);
    }
}
