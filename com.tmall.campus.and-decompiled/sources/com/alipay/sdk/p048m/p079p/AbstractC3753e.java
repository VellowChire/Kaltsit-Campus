package com.alipay.sdk.p048m.p079p;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.safe.AES;
import com.alipay.sdk.p048m.p067j.C3712a;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.alipay.sdk.p048m.p073m.C3732b;
import com.alipay.sdk.p048m.p077o.C3745a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p086t.C3772a;
import com.alipay.sdk.p048m.p087u.C3776d;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3785m;
import com.alipay.sdk.p048m.p087u.C3786n;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.p.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3753e {

    /* JADX INFO: renamed from: c */
    public static final String f5405c = "msp-gzip";

    /* JADX INFO: renamed from: d */
    public static final String f5406d = "Msp-Param";

    /* JADX INFO: renamed from: e */
    public static final String f5407e = "Operation-Type";

    /* JADX INFO: renamed from: f */
    public static final String f5408f = "content-type";

    /* JADX INFO: renamed from: g */
    public static final String f5409g = "Version";

    /* JADX INFO: renamed from: h */
    public static final String f5410h = "AppId";

    /* JADX INFO: renamed from: i */
    public static final String f5411i = "des-mode";

    /* JADX INFO: renamed from: j */
    public static final String f5412j = "namespace";

    /* JADX INFO: renamed from: k */
    public static final String f5413k = "api_name";

    /* JADX INFO: renamed from: l */
    public static final String f5414l = "api_version";

    /* JADX INFO: renamed from: m */
    public static final String f5415m = "data";

    /* JADX INFO: renamed from: n */
    public static final String f5416n = "params";

    /* JADX INFO: renamed from: o */
    public static final String f5417o = "public_key";

    /* JADX INFO: renamed from: p */
    public static final String f5418p = "device";

    /* JADX INFO: renamed from: q */
    public static final String f5419q = "action";

    /* JADX INFO: renamed from: r */
    public static final String f5420r = "type";

    /* JADX INFO: renamed from: s */
    public static final String f5421s = "method";

    /* JADX INFO: renamed from: a */
    public boolean f5422a = true;

    /* JADX INFO: renamed from: b */
    public boolean f5423b = true;

    /* JADX INFO: renamed from: a */
    public Map<String, String> mo2820a(boolean z, String str) {
        HashMap map = new HashMap();
        map.put(f5405c, String.valueOf(z));
        map.put(f5407e, "alipay.msp.cashier.dispatch.bytes");
        map.put("content-type", "application/octet-stream");
        map.put(f5409g, "2.0");
        map.put(f5410h, "TAOBAO");
        map.put(f5406d, C3749a.m2790a(str));
        map.put(f5411i, AES.BLOCK_MODE);
        return map;
    }

    /* JADX INFO: renamed from: a */
    public abstract JSONObject mo2821a() throws JSONException;

    /* JADX INFO: renamed from: b */
    public String mo2822b() {
        return "4.9.0";
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo2823c();

    /* JADX INFO: renamed from: a */
    public String mo2817a(C3770a c3770a) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        map.put("device", Build.MODEL);
        map.put("namespace", "com.alipay.mobilecashier");
        map.put("api_name", "com.alipay.mcpay");
        map.put(f5414l, mo2822b());
        return mo2819a(c3770a, map, new HashMap<>());
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m2810a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public String mo2818a(C3770a c3770a, String str, JSONObject jSONObject) {
        C3771b c3771bM2902d = C3771b.m2902d();
        C3772a c3772aM2908a = C3772a.m2908a(c3771bM2902d.m2906b());
        JSONObject jSONObjectM2950a = C3776d.m2950a(new JSONObject(), jSONObject);
        try {
            jSONObjectM2950a.put(C3722b.f5208d, str);
            jSONObjectM2950a.put("tid", c3772aM2908a.m2922d());
            jSONObjectM2950a.put(C3722b.f5206b, c3771bM2902d.m2904a().m2727a(c3770a, c3772aM2908a, mo2823c()));
            jSONObjectM2950a.put(C3722b.f5209e, C3786n.m3019a(c3770a, c3771bM2902d.m2906b(), C3712a.f5053d, false));
            jSONObjectM2950a.put(C3722b.f5210f, C3786n.m3052h(c3771bM2902d.m2906b()));
            jSONObjectM2950a.put("app_key", C3721a.f5185g);
            jSONObjectM2950a.put("utdid", c3771bM2902d.m2907c());
            jSONObjectM2950a.put(C3722b.f5214j, c3772aM2908a.m2921c());
            jSONObjectM2950a.put(C3722b.f5215k, C3732b.m2718b(c3771bM2902d.m2906b()));
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, "BodyErr", th);
            C3777e.m2955a(th);
        }
        return jSONObjectM2950a.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2811a(C3745a.b bVar) {
        return Boolean.valueOf(m2809a(bVar, f5405c)).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static String m2809a(C3745a.b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.f5392a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, list);
    }

    /* JADX INFO: renamed from: a */
    public String mo2819a(C3770a c3770a, HashMap<String, String> map, HashMap<String, String> map2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
        if (map2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put("params", jSONObject3);
        }
        jSONObject.put("data", jSONObject2);
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2812a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String strOptString = jSONObject.getJSONObject("params").optString(f5417o, null);
            if (TextUtils.isEmpty(strOptString)) {
                return false;
            }
            C3732b.m2716a(strOptString);
            return true;
        } catch (JSONException e) {
            C3777e.m2955a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public C3750b m2813a(C3770a c3770a, Context context) throws Throwable {
        return mo2814a(c3770a, context, "");
    }

    /* JADX INFO: renamed from: a */
    public C3750b mo2814a(C3770a c3770a, Context context, String str) throws Throwable {
        return m2815a(c3770a, context, str, C3785m.m2995b(context));
    }

    /* JADX INFO: renamed from: a */
    public C3750b m2815a(C3770a c3770a, Context context, String str, String str2) throws Throwable {
        return m2816a(c3770a, context, str, str2, true);
    }

    /* JADX INFO: renamed from: a */
    public C3750b m2816a(C3770a c3770a, Context context, String str, String str2, boolean z) throws Throwable {
        C3777e.m2957b(C3721a.f5176A, "Packet: " + str2);
        C3751c c3751c = new C3751c(this.f5423b);
        C3750b c3750b = new C3750b(mo2817a(c3770a), mo2818a(c3770a, str, mo2821a()));
        Map<String, String> mapMo2820a = mo2820a(false, str);
        C3752d c3752dM2806a = c3751c.m2806a(c3750b, this.f5422a, mapMo2820a.get("iSr"));
        C3745a.b bVarM2781a = C3745a.m2781a(context, new C3745a.a(str2, mo2820a(c3752dM2806a.m2808b(), str), c3752dM2806a.m2807a()));
        if (bVarM2781a != null) {
            C3750b c3750bM2805a = c3751c.m2805a(new C3752d(m2811a(bVarM2781a), bVarM2781a.f5394c), mapMo2820a.get("iSr"));
            return (c3750bM2805a != null && m2812a(c3750bM2805a.m2797b()) && z) ? m2816a(c3770a, context, str, str2, false) : c3750bM2805a;
        }
        throw new RuntimeException("Response is null.");
    }
}
