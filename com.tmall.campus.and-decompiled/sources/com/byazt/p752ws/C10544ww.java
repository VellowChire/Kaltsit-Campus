package com.byazt.p752ws;

import com.byazt.mcc.C8905t;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.ww */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 30})
public class C10544ww extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C9397gn f48038a;

    /* JADX INFO: renamed from: t */
    public C7088k f48039t;

    /* JADX INFO: renamed from: vf */
    public String f48040vf;

    /* JADX INFO: renamed from: vf */
    public static void m51487vf(C8213cz c8213cz, C9397gn c9397gn, C7088k c7088k) {
        c8213cz.m37276vf("openNewAdPage", (AbstractC8219i<?, ?>) new C10544ww("openNewAdPage", c9397gn, c7088k));
    }

    public C10544ww(String str, C9397gn c9397gn, C7088k c7088k) {
        this.f48040vf = str;
        this.f48038a = c9397gn;
        this.f48039t = c7088k;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        String str = this.f48040vf;
        str.hashCode();
        if (str.equals("openNewAdPage")) {
            if (this.f48038a != null) {
                int iOptInt = jSONObject.optInt("second_page_type", 0);
                this.f48038a.m44547i(iOptInt);
                jSONObject2.put("code", 0);
                C8905t.m41570vf(this.f48039t, true, iOptInt);
            } else {
                jSONObject2.put("code", 1);
                jSONObject2.put("msg", "jsObject is null");
                C8905t.m41570vf(this.f48039t, false, 0);
            }
        }
        return jSONObject2;
    }
}
