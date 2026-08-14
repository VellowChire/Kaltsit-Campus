package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.oi */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 1576})
public class C10530oi extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public C9397gn f48020vf;

    /* JADX INFO: renamed from: vf */
    public static void m51463vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("ShowUgenDownloadDialog", (AbstractC8219i<?, ?>) new C10530oi(c9397gn));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        return m51464t();
    }

    public C10530oi(C9397gn c9397gn) {
        this.f48020vf = c9397gn;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m51464t() {
        JSONObject jSONObject = new JSONObject();
        C9397gn c9397gn = this.f48020vf;
        if (c9397gn == null) {
            try {
                jSONObject.put("code", -1);
                jSONObject.put("codeMsg", "JsObject is null");
                return jSONObject;
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        return c9397gn.m44552l();
    }
}
