package com.byazt.p752ws;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.ab */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 1722})
public class C10506ab extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public final String f47975vf;

    public C10506ab(String str) {
        this.f47975vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51429vf(C8213cz c8213cz, C7088k c7088k) {
        c8213cz.m37276vf("sendElement", (AbstractC8219i<?, ?>) new C10506ab(c7088k.m28347pw()));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        C6965a.m26594vf(this.f47975vf, 0, jSONObject);
        jSONObject2.put("code", 0);
        return jSONObject2;
    }
}
