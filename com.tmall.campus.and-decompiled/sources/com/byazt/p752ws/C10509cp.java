package com.byazt.p752ws;

import android.content.Context;
import com.byazt.bmr.C7251t;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.cp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 193})
public class C10509cp extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C9397gn f47979a;

    /* JADX INFO: renamed from: dt */
    public C7088k f47980dt;

    /* JADX INFO: renamed from: t */
    public Context f47981t;

    /* JADX INFO: renamed from: vf */
    public String f47982vf;

    /* JADX INFO: renamed from: vf */
    public static void m51432vf(C8213cz c8213cz, C9397gn c9397gn, Context context, C7088k c7088k) {
        c8213cz.m37276vf("supportHaptic", (AbstractC8219i<?, ?>) new C10509cp("supportHaptic", c9397gn, context, c7088k));
        c8213cz.m37276vf("playHaptic", (AbstractC8219i<?, ?>) new C10509cp("playHaptic", c9397gn, context, c7088k));
        c8213cz.m37276vf("stopHaptic", (AbstractC8219i<?, ?>) new C10509cp("stopHaptic", c9397gn, context, c7088k));
    }

    public C10509cp(String str, C9397gn c9397gn, Context context, C7088k c7088k) {
        this.f47982vf = str;
        this.f47979a = c9397gn;
        this.f47981t = context;
        this.f47980dt = c7088k;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        JSONObject jSONObject2;
        jSONObject2 = new JSONObject();
        String str = this.f47982vf;
        str.hashCode();
        switch (str) {
            case "stopHaptic":
                Context context = this.f47981t;
                if (context != null) {
                    C7251t.m29978a(context);
                }
                return jSONObject2;
            case "supportHaptic":
                Context context2 = this.f47981t;
                jSONObject2.put("supportHaptic", context2 != null ? C7251t.m29985vf(context2) : false);
                return jSONObject2;
            case "playHaptic":
                C7251t.m29984vf(jSONObject, this.f47981t, this.f47980dt);
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }
}
