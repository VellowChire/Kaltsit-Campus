package com.alipay.apmobilesecuritysdk.p044f;

import android.content.Context;
import android.os.Environment;
import com.alipay.sdk.p048m.p052b0.C3652b;
import com.alipay.sdk.p048m.p052b0.C3653c;
import com.alipay.sdk.p048m.p052b0.C3655e;
import com.alipay.sdk.p048m.p091y.C3798c;
import com.alipay.sdk.p048m.p092z.C3799a;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3587a {
    /* JADX INFO: renamed from: a */
    public static String m2314a(Context context, String str, String str2) {
        if (context == null || C3799a.m3146a(str) || C3799a.m3146a(str2)) {
            return null;
        }
        try {
            String strM2470a = C3655e.m2470a(context, str, str2, "");
            if (C3799a.m3146a(strM2470a)) {
                return null;
            }
            return C3798c.m3142b(C3798c.m3138a(), strM2470a);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2315a(String str, String str2) {
        synchronized (C3587a.class) {
            if (C3799a.m3146a(str) || C3799a.m3146a(str2)) {
                return null;
            }
            try {
                String strM2466a = C3652b.m2466a(str);
                if (C3799a.m3146a(strM2466a)) {
                    return null;
                }
                String string = new JSONObject(strM2466a).getString(str2);
                if (C3799a.m3146a(string)) {
                    return null;
                }
                return C3798c.m3142b(C3798c.m3138a(), string);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2316a(Context context, String str, String str2, String str3) {
        if (C3799a.m3146a(str) || C3799a.m3146a(str2) || context == null) {
            return;
        }
        try {
            String strM3139a = C3798c.m3139a(C3798c.m3138a(), str3);
            HashMap map = new HashMap();
            map.put(str2, strM3139a);
            C3655e.m2471a(context, str, map);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2317a(String str, String str2, String str3) {
        synchronized (C3587a.class) {
            try {
                if (C3799a.m3146a(str) || C3799a.m3146a(str2)) {
                    return;
                }
                try {
                    String strM2466a = C3652b.m2466a(str);
                    JSONObject jSONObject = new JSONObject();
                    if (C3799a.m3149b(strM2466a)) {
                        try {
                            jSONObject = new JSONObject(strM2466a);
                        } catch (Exception unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                    jSONObject.put(str2, C3798c.m3139a(C3798c.m3138a(), str3));
                    jSONObject.toString();
                    try {
                        System.clearProperty(str);
                    } catch (Throwable unused2) {
                    }
                    if (C3653c.m2468a()) {
                        String str4 = ".SystemConfig" + File.separator + str;
                        if (C3653c.m2468a()) {
                            File file = new File(Environment.getExternalStorageDirectory(), str4);
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
