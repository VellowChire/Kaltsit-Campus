package com.alipay.apmobilesecuritysdk.p042d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p041c.C3570a;
import com.alipay.apmobilesecuritysdk.p043e.C3582e;
import com.alipay.apmobilesecuritysdk.p043e.C3583f;
import com.alipay.apmobilesecuritysdk.p044f.C3587a;
import com.alipay.sdk.p048m.p050a0.C3643b;
import com.alipay.sdk.p048m.p092z.C3799a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3575c {
    /* JADX INFO: renamed from: a */
    public static Map<String, String> m2242a(Context context) {
        C3643b c3643bM2402a = C3643b.m2402a(APSecuritySdk.getInstance(context));
        HashMap map = new HashMap();
        C3583f c3583fM2264a = C3582e.m2264a(context);
        String strM2437a = c3643bM2402a.m2437a(context);
        String strM2440d = c3643bM2402a.m2440d(context);
        if (c3583fM2264a != null) {
            if (C3799a.m3146a(strM2437a)) {
                strM2437a = c3583fM2264a.m2267b();
            }
            if (C3799a.m3146a(strM2440d)) {
                strM2440d = c3583fM2264a.m2273e();
            }
        }
        C3583f c3583f = new C3583f("", strM2437a, "", "", strM2440d);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", c3583f.m2265a());
                jSONObject.put("imsi", c3583f.m2267b());
                jSONObject.put("mac", c3583f.m2269c());
                jSONObject.put("bluetoothmac", c3583f.m2271d());
                jSONObject.put("gsi", c3583f.m2273e());
                String string = jSONObject.toString();
                C3587a.m2317a("device_feature_file_name", "device_feature_file_key", string);
                C3587a.m2316a(context, "device_feature_prefs_name", "device_feature_prefs_key", string);
            } catch (Exception e) {
                C3570a.m2236a(e);
            }
        }
        map.put("AD1", "");
        map.put("AD2", strM2437a);
        map.put("AD3", C3643b.m2413h(context));
        map.put("AD5", C3643b.m2417j(context));
        map.put("AD6", C3643b.m2419k(context));
        map.put("AD7", C3643b.m2421l(context));
        map.put("AD9", c3643bM2402a.m2439c(context));
        map.put("AD10", strM2440d);
        map.put("AD11", C3643b.m2406d());
        map.put("AD12", c3643bM2402a.m2436a());
        map.put("AD13", C3643b.m2407e());
        map.put("AD14", C3643b.m2410g());
        map.put("AD15", C3643b.m2412h());
        map.put("AD16", C3643b.m2414i());
        map.put("AD17", "");
        map.put("AD19", C3643b.m2423m(context));
        map.put("AD20", C3643b.m2416j());
        map.put("AD22", "");
        map.put("AD24", C3799a.m3154g(C3643b.m2415i(context)));
        map.put("AD26", c3643bM2402a.m2438b(context));
        map.put("AD27", C3643b.m2426o());
        map.put("AD28", C3643b.m2430q());
        map.put("AD29", C3643b.m2432s());
        map.put("AD30", C3643b.m2428p());
        map.put("AD31", C3643b.m2431r());
        map.put("AD32", C3643b.m2422m());
        map.put("AD33", C3643b.m2424n());
        map.put("AD34", C3643b.m2425n(context));
        map.put("AD35", C3643b.m2427o(context));
        map.put("AD36", c3643bM2402a.m2441e(context));
        map.put("AD37", C3643b.m2420l());
        map.put("AD38", C3643b.m2418k());
        map.put("AD39", C3643b.m2409f(context));
        map.put("AD40", C3643b.m2411g(context));
        map.put("AD41", C3643b.m2404b());
        map.put("AD42", C3643b.m2405c());
        return map;
    }
}
