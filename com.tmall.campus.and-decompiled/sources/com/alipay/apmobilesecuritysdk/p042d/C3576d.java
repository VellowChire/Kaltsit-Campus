package com.alipay.apmobilesecuritysdk.p042d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p041c.C3571b;
import com.alipay.sdk.p048m.p050a0.C3643b;
import com.alipay.sdk.p048m.p050a0.C3646e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3576d {
    /* JADX INFO: renamed from: a */
    public static synchronized Map<String, String> m2243a() {
        HashMap map;
        map = new HashMap();
        try {
            new C3571b();
            map.put("AE16", "");
        } catch (Throwable unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized Map<String, String> m2244a(Context context) {
        HashMap map;
        try {
            C3646e.m2444a();
            C3643b.m2402a(APSecuritySdk.getInstance(context));
            map = new HashMap();
            map.put("AE1", C3646e.m2446b());
            StringBuilder sb = new StringBuilder();
            sb.append(C3646e.m2447c() ? "1" : "0");
            map.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C3646e.m2448d() ? "1" : "0");
            map.put("AE3", sb2.toString());
            map.put("AE4", C3646e.m2449e());
            map.put("AE5", C3646e.m2450f());
            map.put("AE6", C3646e.m2451g());
            map.put("AE7", C3646e.m2452h());
            map.put("AE8", C3646e.m2453i());
            map.put("AE9", C3646e.m2454j());
            map.put("AE10", C3646e.m2455k());
            map.put("AE11", C3646e.m2456l());
            map.put("AE12", C3646e.m2457m());
            map.put("AE13", C3646e.m2458n());
            map.put("AE14", C3646e.m2459o());
            map.put("AE15", C3646e.m2460p());
            map.put("AE21", C3643b.m2408f());
        } catch (Throwable th) {
            throw th;
        }
        return map;
    }
}
