package com.byazt.p752ws;

import androidx.annotation.Nullable;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.yz */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 434})
public class C10548yz extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public final C9397gn f48061vf;

    /* JADX INFO: renamed from: vf */
    public static void m51498vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("pageFinished", (AbstractC8219i<?, ?>) new C10548yz(c9397gn));
    }

    public C10548yz(C9397gn c9397gn) {
        this.f48061vf = c9397gn;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        C9397gn c9397gn = this.f48061vf;
        if (c9397gn != null) {
            c9397gn.m44542h();
        }
        return jSONObject2;
    }
}
