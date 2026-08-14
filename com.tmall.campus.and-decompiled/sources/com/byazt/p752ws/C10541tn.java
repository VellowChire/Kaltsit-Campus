package com.byazt.p752ws;

import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.tn */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 86})
public class C10541tn extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public C7088k f48034vf;

    public C10541tn(C7088k c7088k) {
        this.f48034vf = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51484vf(C8213cz c8213cz, C7088k c7088k) {
        c8213cz.m37276vf("getRestMetas", (AbstractC8219i<?, ?>) new C10541tn(c7088k));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            C7088k c7088k = this.f48034vf;
            if (c7088k != null) {
                jSONArray = new JSONArray(c7088k.m28501xc());
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("creatives", jSONArray);
            jSONObject2.put("data", jSONObject3);
            jSONObject2.put("code", 0);
            jSONObject2.put("msg", "success");
        } catch (Exception e) {
            C8826qa.m41125dt("GetRestMetasMethod", "getRestMetas error: " + e.getMessage());
            jSONObject2.put("code", -1);
            jSONObject2.put("msg", e.getMessage());
        }
        return jSONObject2;
    }
}
