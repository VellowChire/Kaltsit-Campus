package com.alipay.apmobilesecuritysdk.p043e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p041c.C3570a;
import com.alipay.apmobilesecuritysdk.p044f.C3587a;
import com.alipay.sdk.p048m.p092z.C3799a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3581d {
    /* JADX INFO: renamed from: a */
    public static C3580c m2257a(String str) {
        try {
            if (!C3799a.m3146a(str)) {
                JSONObject jSONObject = new JSONObject(str);
                return new C3580c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString("utdid"));
            }
        } catch (Exception e) {
            C3570a.m2236a(e);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2258a() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2259a(Context context) {
        C3587a.m2316a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
        C3587a.m2317a("wxcasxx_v4", "key_wxcasxx_v4", "");
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2260a(Context context, C3580c c3580c) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apdid", c3580c.f4793a);
            jSONObject.put("deviceInfoHash", c3580c.f4794b);
            jSONObject.put("timestamp", c3580c.f4795c);
            jSONObject.put("tid", c3580c.f4796d);
            jSONObject.put("utdid", c3580c.f4797e);
            String string = jSONObject.toString();
            C3587a.m2316a(context, "vkeyid_profiles_v4", "key_deviceid_v4", string);
            C3587a.m2317a("wxcasxx_v4", "key_wxcasxx_v4", string);
        } catch (Exception e) {
            C3570a.m2236a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C3580c m2261b() {
        String strM2315a = C3587a.m2315a("wxcasxx_v4", "key_wxcasxx_v4");
        if (C3799a.m3146a(strM2315a)) {
            return null;
        }
        return m2257a(strM2315a);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C3580c m2262b(Context context) {
        String strM2314a;
        try {
            strM2314a = C3587a.m2314a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C3799a.m3146a(strM2314a)) {
                strM2314a = C3587a.m2315a("wxcasxx_v4", "key_wxcasxx_v4");
            }
        } catch (Throwable th) {
            throw th;
        }
        return m2257a(strM2314a);
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C3580c m2263c(Context context) {
        String strM2314a = C3587a.m2314a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
        if (C3799a.m3146a(strM2314a)) {
            return null;
        }
        return m2257a(strM2314a);
    }
}
