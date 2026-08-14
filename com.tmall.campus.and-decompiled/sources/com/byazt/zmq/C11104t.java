package com.byazt.zmq;

import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zmq.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1289, 15})
public final class C11104t {
    /* JADX INFO: renamed from: vf */
    public static void m54145vf(C7088k c7088k, JSONObject jSONObject) {
        if (c7088k == null || jSONObject == null) {
            return;
        }
        c7088k.m28515y(jSONObject.optLong("correct_action_code", -1L));
        c7088k.m28211g(jSONObject.optLong("correct_result_code", -1L));
        c7088k.m28202fo(jSONObject.optLong("cali_timestamp", -1L));
    }

    /* JADX INFO: renamed from: vf */
    public static void m54146vf(C7088k c7088k, JSONObject jSONObject, boolean z) {
        if (c7088k == null || jSONObject == null) {
            return;
        }
        long jM28367rc = c7088k.m28367rc();
        long jM28163de = c7088k.m28163de();
        long jM28543zv = c7088k.m28543zv();
        try {
            jSONObject.put("correct_action_code", jM28367rc);
            jSONObject.put("correct_result_code", jM28163de);
            if (z) {
                jSONObject.put("cali_timestamp", jM28543zv);
            }
        } catch (JSONException e) {
            C8826qa.m41128t("CaliTrackUtils", "putCaliExtra error", e);
        }
    }
}
