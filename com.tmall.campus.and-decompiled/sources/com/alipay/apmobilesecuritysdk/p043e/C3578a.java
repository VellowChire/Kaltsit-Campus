package com.alipay.apmobilesecuritysdk.p043e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p041c.C3570a;
import com.alipay.apmobilesecuritysdk.p044f.C3587a;
import com.alipay.sdk.p048m.p092z.C3799a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3578a {
    /* JADX INFO: renamed from: a */
    public static C3579b m2250a(String str) {
        try {
            if (!C3799a.m3146a(str)) {
                JSONObject jSONObject = new JSONObject(str);
                return new C3579b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"));
            }
        } catch (Exception e) {
            C3570a.m2236a(e);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2251a() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2252a(Context context) {
        C3587a.m2316a(context, "vkeyid_profiles_v3", "deviceid", "");
        C3587a.m2317a("wxcasxx_v3", "wxcasxx", "");
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2253a(Context context, C3579b c3579b) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apdid", c3579b.f4790a);
            jSONObject.put("deviceInfoHash", c3579b.f4791b);
            jSONObject.put("timestamp", c3579b.f4792c);
            String string = jSONObject.toString();
            C3587a.m2316a(context, "vkeyid_profiles_v3", "deviceid", string);
            C3587a.m2317a("wxcasxx_v3", "wxcasxx", string);
        } catch (Exception e) {
            C3570a.m2236a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C3579b m2254b() {
        String strM2315a = C3587a.m2315a("wxcasxx_v3", "wxcasxx");
        if (C3799a.m3146a(strM2315a)) {
            return null;
        }
        return m2250a(strM2315a);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C3579b m2255b(Context context) {
        String strM2314a;
        try {
            strM2314a = C3587a.m2314a(context, "vkeyid_profiles_v3", "deviceid");
            if (C3799a.m3146a(strM2314a)) {
                strM2314a = C3587a.m2315a("wxcasxx_v3", "wxcasxx");
            }
        } catch (Throwable th) {
            throw th;
        }
        return m2250a(strM2314a);
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C3579b m2256c(Context context) {
        String strM2314a = C3587a.m2314a(context, "vkeyid_profiles_v3", "deviceid");
        if (C3799a.m3146a(strM2314a)) {
            return null;
        }
        return m2250a(strM2314a);
    }
}
