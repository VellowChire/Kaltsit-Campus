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
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.po */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 1459})
public class C10533po extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public final String f48023vf;

    public C10533po(String str) {
        this.f48023vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51468vf(C8213cz c8213cz, C7088k c7088k) {
        c8213cz.m37276vf("sendAction", (AbstractC8219i<?, ?>) new C10533po(c7088k.m28347pw()));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        Object objM26585dt = C6965a.m26585dt(this.f48023vf, 1);
        if (objM26585dt instanceof JSONArray) {
            ((JSONArray) objM26585dt).put(jSONObject);
        } else {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            C6965a.m26594vf(this.f48023vf, 1, jSONArray);
        }
        jSONObject2.put("code", 0);
        return jSONObject2;
    }
}
