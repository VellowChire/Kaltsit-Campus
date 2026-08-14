package com.byazt.p752ws;

import androidx.annotation.Nullable;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 71})
public class C10511dt extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: t */
    public C9397gn f47985t;

    /* JADX INFO: renamed from: vf */
    public AtomicBoolean f47986vf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public AtomicBoolean f47984a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static void m51434vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("businessStatusNotify", (AbstractC8219i<?, ?>) new C10511dt(c9397gn));
    }

    public C10511dt(C9397gn c9397gn) {
        this.f47985t = c9397gn;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null || this.f47985t == null) {
            return jSONObject2;
        }
        int iOptInt = jSONObject.optInt("status", 0);
        if (iOptInt == 0) {
            this.f47985t.m44621w(0);
        } else if (iOptInt == 1) {
            int iOptInt2 = jSONObject.optInt("completed", 0);
            int iOptInt3 = jSONObject.optInt("finished", 0);
            if (iOptInt2 == 1 && this.f47986vf.compareAndSet(false, true)) {
                this.f47985t.m44621w(1);
            }
            if (iOptInt3 == 1 && this.f47984a.compareAndSet(false, true)) {
                this.f47985t.m44621w(2);
            }
        }
        return jSONObject2;
    }
}
