package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.jq */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 181})
public class C10520jq extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f48003vf;

    /* JADX INFO: renamed from: vf */
    public static void m51450vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("getPlayTimeCurrent", (AbstractC8219i<?, ?>) new C10520jq(c9397gn));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<C9397gn> weakReference = this.f48003vf;
        if (weakReference != null && weakReference.get() != null) {
            C9397gn c9397gn = this.f48003vf.get();
            jSONObject2.put("currentTime", c9397gn != null ? c9397gn.m44568s() : 0);
        }
        return jSONObject2;
    }

    public C10520jq(C9397gn c9397gn) {
        this.f48003vf = new WeakReference<>(c9397gn);
    }
}
