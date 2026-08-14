package com.byazt.p619qz;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qz.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1365, 15})
public class C9685t extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f43414vf;

    /* JADX INFO: renamed from: vf */
    public static void m46234vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("rewardPlayAgain", (AbstractC8219i<?, ?>) new C9685t(c9397gn));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn c9397gn;
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<C9397gn> weakReference = this.f43414vf;
        if (weakReference == null || weakReference.get() == null || (c9397gn = this.f43414vf.get()) == null) {
            return jSONObject2;
        }
        c9397gn.m44525c();
        return jSONObject2;
    }

    public C9685t(C9397gn c9397gn) {
        this.f43414vf = new WeakReference<>(c9397gn);
    }
}
