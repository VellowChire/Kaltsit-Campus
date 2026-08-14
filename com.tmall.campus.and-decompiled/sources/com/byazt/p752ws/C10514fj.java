package com.byazt.p752ws;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p662ss.InterfaceC10000a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.fj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 937})
public class C10514fj extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public WeakReference<InterfaceC10000a> f47993a;

    /* JADX INFO: renamed from: vf */
    public C9397gn f47994vf;

    /* JADX INFO: renamed from: vf */
    public static void m51444vf(C8213cz c8213cz, C9397gn c9397gn, WeakReference<InterfaceC10000a> weakReference) {
        c8213cz.m37276vf("resumeRewardCountDown", (AbstractC8219i<?, ?>) new C10514fj(c9397gn, weakReference));
    }

    public C10514fj(C9397gn c9397gn, WeakReference<InterfaceC10000a> weakReference) {
        this.f47994vf = c9397gn;
        this.f47993a = weakReference;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<InterfaceC10000a> weakReference = this.f47993a;
        if (weakReference != null && weakReference.get() != null) {
            this.f47993a.get().mo40239a();
            jSONObject2.put("success", true);
        } else {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
