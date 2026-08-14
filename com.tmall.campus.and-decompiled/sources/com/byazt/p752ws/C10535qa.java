package com.byazt.p752ws;

import android.text.TextUtils;
import com.byazt.lra.C8853a;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.qa */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 50})
public class C10535qa extends AbstractC8219i<JSONObject, JSONObject> {
    /* JADX INFO: renamed from: vf */
    public static void m51471vf(C8213cz c8213cz) {
        c8213cz.m37276vf("getDownloadStatus", (AbstractC8219i<?, ?>) new C10535qa());
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        return m51470vf(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m51470vf(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            m51472vf(jSONObject2, 1, "params is null", 1, 1);
            return jSONObject2;
        }
        try {
            String strOptString = jSONObject.optString("ad_down_load_id");
            if (TextUtils.isEmpty(strOptString)) {
                m51472vf(jSONObject2, 1, "ad_down_load_id is null", 1, 1);
                return jSONObject2;
            }
            return C8853a.vf.m41238vf(strOptString);
        } catch (Throwable unused) {
            return jSONObject2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m51472vf(JSONObject jSONObject, int i, String str, int i2, int i3) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("code", i);
            jSONObject.put("codeMsg", str);
            jSONObject.put(UpdateKey.MARKET_DLD_STATUS, i2);
            jSONObject.put("downloadProcessRate", i3);
        } catch (Exception unused) {
        }
    }
}
