package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 3})
public class C10521ju extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f48004vf;

    /* JADX INFO: renamed from: vf */
    public static void m51451vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("getAppManage", (AbstractC8219i<?, ?>) new C10521ju(c9397gn));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        return m51452t();
    }

    public C10521ju(C9397gn c9397gn) {
        this.f48004vf = new WeakReference<>(c9397gn);
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m51452t() {
        C9397gn c9397gn;
        JSONObject jSONObject = new JSONObject();
        try {
            WeakReference<C9397gn> weakReference = this.f48004vf;
            return (weakReference == null || (c9397gn = weakReference.get()) == null) ? jSONObject : c9397gn.m44577td();
        } catch (Throwable unused) {
            return jSONObject;
        }
    }
}
