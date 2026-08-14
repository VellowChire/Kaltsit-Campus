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

/* JADX INFO: renamed from: com.byazt.ws.mg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 1719})
public class C10526mg extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public WeakReference<InterfaceC10000a> f48013a;

    /* JADX INFO: renamed from: vf */
    public C9397gn f48014vf;

    /* JADX INFO: renamed from: vf */
    public static void m51458vf(C8213cz c8213cz, C9397gn c9397gn, WeakReference<InterfaceC10000a> weakReference) {
        c8213cz.m37276vf("pauseRewardCountDown", (AbstractC8219i<?, ?>) new C10526mg(c9397gn, weakReference));
    }

    public C10526mg(C9397gn c9397gn, WeakReference<InterfaceC10000a> weakReference) {
        this.f48014vf = c9397gn;
        this.f48013a = weakReference;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<InterfaceC10000a> weakReference = this.f48013a;
        if (weakReference != null && weakReference.get() != null) {
            this.f48013a.get().mo40240vf();
            jSONObject2.put("success", true);
        } else {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
