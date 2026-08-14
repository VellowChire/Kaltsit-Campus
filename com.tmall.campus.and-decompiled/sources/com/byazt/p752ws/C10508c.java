package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.c */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 527})
public class C10508c extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f47978vf;

    /* JADX INFO: renamed from: vf */
    public static void m51431vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("getSendRewardStatus", (AbstractC8219i<?, ?>) new C10508c(c9397gn));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn c9397gn;
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<C9397gn> weakReference = this.f47978vf;
        if (weakReference != null && weakReference.get() != null && (c9397gn = this.f47978vf.get()) != null) {
            jSONObject2.put("isReward", c9397gn.m44560mj());
        }
        return jSONObject2;
    }

    public C10508c(C9397gn c9397gn) {
        this.f47978vf = new WeakReference<>(c9397gn);
    }
}
