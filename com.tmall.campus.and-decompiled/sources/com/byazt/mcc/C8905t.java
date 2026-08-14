package com.byazt.mcc;

import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mcc.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 944, 15})
public class C8905t {
    /* JADX INFO: renamed from: vf */
    public static void m41570vf(C7088k c7088k, boolean z, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("second_page_type", i);
        } catch (JSONException unused) {
        }
        C8567dt.m39458a(c7088k, "second_page_jsb_invoke", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m41571vf(C7088k c7088k, boolean z, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("second_page_type", i);
            jSONObject.put("origin_req_id", C11136po.m54512ju(c7088k));
            jSONObject.put("error_code", i2);
        } catch (JSONException unused) {
        }
        C8567dt.m39458a(c7088k, "second_page_request", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m41569a(C7088k c7088k, boolean z, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("second_page_type", i);
            jSONObject.put("origin_req_id", C11136po.m54512ju(c7088k));
            jSONObject.put("error_code", i2);
        } catch (JSONException unused) {
        }
        C8567dt.m39458a(c7088k, "second_page_show", jSONObject);
    }
}
