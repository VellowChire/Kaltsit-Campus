package com.byazt.p271az;

import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.byazt.cti.C7427vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.InterfaceC10749i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.p */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 751})
public class C7105p {

    /* JADX INFO: renamed from: a */
    public static int f29489a;

    /* JADX INFO: renamed from: vf */
    public static int f29490vf;

    /* JADX INFO: renamed from: vf */
    public static void m28734vf(InterfaceC10749i interfaceC10749i) {
        try {
            JSONObject jSONObject = new JSONObject(interfaceC10749i.get("dpl_status_counter", ""));
            f29490vf = jSONObject.optInt("minute", 0);
            f29489a = jSONObject.optInt(BuildConfig.FLAVOR, 0);
            C7427vf.m31324a();
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28732a(InterfaceC10749i interfaceC10749i) {
        interfaceC10749i.put("dpl_status_counter", new JSONObject().toString());
    }

    /* JADX INFO: renamed from: vf */
    public static int m28733vf() {
        return f29490vf;
    }

    /* JADX INFO: renamed from: a */
    public static int m28731a() {
        return f29489a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m28735vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("dpl_status_counter");
                if (jSONObjectOptJSONObject2 != null) {
                    f29490vf = jSONObjectOptJSONObject2.optInt("minute", 0);
                    f29489a = jSONObjectOptJSONObject2.optInt(BuildConfig.FLAVOR, 0);
                }
            } catch (Exception unused) {
            }
        }
    }
}
