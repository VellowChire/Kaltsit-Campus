package com.byazt.p619qz;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qz.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1365, 80})
public class C9687w extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f43417vf;

    /* JADX INFO: renamed from: vf */
    public static void m46236vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("startVideoTransform", (AbstractC8219i<?, ?>) new C9687w(c9397gn));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn c9397gn;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<C9397gn> weakReference = this.f43417vf;
        if (weakReference == null || weakReference.get() == null || jSONObject == null || (c9397gn = this.f43417vf.get()) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo")) == null) {
            return jSONObject2;
        }
        c9397gn.m44604vf((float) jSONObjectOptJSONObject.optDouble("toX"), (float) jSONObjectOptJSONObject.optDouble("toY"), (float) jSONObjectOptJSONObject.optDouble("pivotX"), (float) jSONObjectOptJSONObject.optDouble("pivotY"), jSONObject.optInt("duration"));
        return jSONObject2;
    }

    public C9687w(C9397gn c9397gn) {
        this.f43417vf = new WeakReference<>(c9397gn);
    }
}
