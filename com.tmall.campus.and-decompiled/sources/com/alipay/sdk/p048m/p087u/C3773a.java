package com.alipay.sdk.p048m.p087u;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p061g.C3693a;
import com.alipay.sdk.p048m.p063h.C3698a;
import com.alipay.sdk.p048m.p063h.C3700c;
import com.alipay.sdk.p048m.p063h.C3703f;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p089w.C3789b;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3773a {

    /* JADX INFO: renamed from: a */
    public static final String f5557a = "ap_req";

    /* JADX INFO: renamed from: b */
    public static final String f5558b = "ap_args";

    /* JADX INFO: renamed from: c */
    public static final String f5559c = "ap_resp";

    /* JADX INFO: renamed from: a */
    public static C3693a m2936a() {
        try {
            try {
                return C3698a.m2535a("NP", System.currentTimeMillis(), new C3700c(C3771b.m2902d().m2907c()), (short) C3718a.c.m2618a(C3771b.m2902d().m2906b()), new C3703f());
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return C3698a.m2536c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m2937a(C3770a c3770a) {
        HashMap<String, String> map = new HashMap<>();
        try {
            C3693a c3693aM2936a = m2936a();
            JSONObject jSONObject = new JSONObject();
            Context contextM2887a = c3770a != null ? c3770a.m2887a() : null;
            if (contextM2887a == null) {
                contextM2887a = C3771b.m2902d().m2906b().getApplicationContext();
            }
            String strM3007a = C3786n.m3007a(c3770a, contextM2887a);
            String strM3064b = C3789b.m3064b(c3770a, contextM2887a);
            jSONObject.put("ap_q", c3693aM2936a != null ? c3693aM2936a.m2519a() : "");
            jSONObject.put(C3770a.f5524z, c3770a != null ? c3770a.f5528d : "");
            jSONObject.put("u_pd", String.valueOf(C3786n.m3047g()));
            jSONObject.put("u_lk", String.valueOf(C3786n.m3040e(C3786n.m3025b())));
            jSONObject.put("u_pi", String.valueOf(c3770a != null ? c3770a.f5531g : "_"));
            jSONObject.put("u_fu", strM3007a);
            jSONObject.put("u_oi", strM3064b);
            map.put(f5557a, jSONObject.toString());
            StringBuilder sb = new StringBuilder();
            sb.append(c3693aM2936a != null ? c3693aM2936a.m2519a() : "");
            sb.append("|");
            sb.append(strM3007a);
            C3718a.m2601a(c3770a, C3719b.f5131l, "ap_q", sb.toString());
        } catch (Exception e) {
            C3718a.m2602a(c3770a, C3719b.f5131l, "APMEx1", e);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m2938a(C3770a c3770a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString(f5559c);
        try {
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            return new JSONObject(strOptString);
        } catch (JSONException e) {
            C3718a.m2602a(c3770a, C3719b.f5131l, "APMEx2", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2940a(C3770a c3770a, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        try {
            jSONObject.putOpt(f5558b, jSONObject2);
        } catch (JSONException e) {
            C3718a.m2602a(c3770a, C3719b.f5131l, "APMEx2", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2939a(C3770a c3770a, HashMap<String, String> map) {
        JSONObject jSONObjectM2684a = C3731a.m2683z().m2684a();
        if (map == null || jSONObjectM2684a == null) {
            return;
        }
        C3718a.m2601a(c3770a, C3719b.f5131l, "ap_r", jSONObjectM2684a.optString("ap_r"));
        map.putAll(C3786n.m3014a(jSONObjectM2684a));
    }
}
