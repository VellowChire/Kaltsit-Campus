package com.alipay.apmobilesecuritysdk.p043e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p041c.C3570a;
import com.alipay.apmobilesecuritysdk.p044f.C3587a;
import com.alipay.sdk.p048m.p092z.C3799a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C3582e {
    /* JADX INFO: renamed from: a */
    public static C3583f m2264a(Context context) {
        if (context == null) {
            return null;
        }
        String strM2314a = C3587a.m2314a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C3799a.m3146a(strM2314a)) {
            strM2314a = C3587a.m2315a("device_feature_file_name", "device_feature_file_key");
        }
        if (C3799a.m3146a(strM2314a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM2314a);
            C3583f c3583f = new C3583f();
            c3583f.m2266a(jSONObject.getString("imei"));
            c3583f.m2268b(jSONObject.getString("imsi"));
            c3583f.m2270c(jSONObject.getString("mac"));
            c3583f.m2272d(jSONObject.getString("bluetoothmac"));
            c3583f.m2274e(jSONObject.getString("gsi"));
            return c3583f;
        } catch (Exception e) {
            C3570a.m2236a(e);
            return null;
        }
    }
}
