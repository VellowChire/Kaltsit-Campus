package com.byazt.p752ws;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 16})
public class C10542vf extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public Context f48035a;

    /* JADX INFO: renamed from: vf */
    public String f48036vf;

    /* JADX INFO: renamed from: vf */
    public static void m51485vf(C8213cz c8213cz, Context context) {
        c8213cz.m37276vf("closeView", (AbstractC8219i<?, ?>) new C10542vf("closeView", context));
    }

    public C10542vf(String str, Context context) {
        this.f48036vf = str;
        this.f48035a = context;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        String str = this.f48036vf;
        str.hashCode();
        if (str.equals("closeView")) {
            Context context = this.f48035a;
            if (context != null) {
                ((Activity) context).finish();
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        }
        return jSONObject2;
    }
}
