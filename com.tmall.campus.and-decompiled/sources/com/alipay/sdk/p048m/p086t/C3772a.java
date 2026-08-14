package com.alipay.sdk.p048m.p086t;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p075n.C3738e;
import com.alipay.sdk.p048m.p087u.C3777e;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.t.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3772a {

    /* JADX INFO: renamed from: g */
    public static final String f5542g = "alipay_tid_storage";

    /* JADX INFO: renamed from: h */
    public static final String f5543h = "tidinfo";

    /* JADX INFO: renamed from: i */
    public static final String f5544i = "tid";

    /* JADX INFO: renamed from: j */
    public static final String f5545j = "client_key";

    /* JADX INFO: renamed from: k */
    public static final String f5546k = "timestamp";

    /* JADX INFO: renamed from: l */
    public static final String f5547l = "vimei";

    /* JADX INFO: renamed from: m */
    public static final String f5548m = "vimsi";

    /* JADX INFO: renamed from: n */
    public static Context f5549n;

    /* JADX INFO: renamed from: o */
    public static C3772a f5550o;

    /* JADX INFO: renamed from: a */
    public String f5551a;

    /* JADX INFO: renamed from: b */
    public String f5552b;

    /* JADX INFO: renamed from: c */
    public long f5553c;

    /* JADX INFO: renamed from: d */
    public String f5554d;

    /* JADX INFO: renamed from: e */
    public String f5555e;

    /* JADX INFO: renamed from: f */
    public boolean f5556f = false;

    /* JADX INFO: renamed from: a */
    public static synchronized C3772a m2908a(Context context) {
        try {
            if (f5550o == null) {
                f5550o = new C3772a();
            }
            if (f5549n == null) {
                f5550o.m2911b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5550o;
    }

    /* JADX INFO: renamed from: b */
    private void m2911b(Context context) {
        if (context != null) {
            f5549n = context.getApplicationContext();
        }
        if (this.f5556f) {
            return;
        }
        this.f5556f = true;
        m2914l();
    }

    /* JADX INFO: renamed from: k */
    private String m2913k() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m2914l() {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String str;
        String strM2929a;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        String strOptString4 = null;
        try {
            strM2929a = a.m2929a(f5542g, f5543h, true);
        } catch (Exception e) {
            e = e;
            strOptString = null;
            strOptString2 = null;
        }
        if (!TextUtils.isEmpty(strM2929a)) {
            JSONObject jSONObject = new JSONObject(strM2929a);
            strOptString = jSONObject.optString("tid", "");
            try {
                strOptString2 = jSONObject.optString(f5545j, "");
                try {
                    lValueOf = Long.valueOf(jSONObject.optLong("timestamp", System.currentTimeMillis()));
                    strOptString3 = jSONObject.optString(f5547l, "");
                } catch (Exception e2) {
                    e = e2;
                    strOptString3 = null;
                }
            } catch (Exception e3) {
                e = e3;
                strOptString2 = null;
                strOptString3 = strOptString2;
            }
            try {
                strOptString4 = jSONObject.optString(f5548m, "");
            } catch (Exception e4) {
                e = e4;
                C3777e.m2955a(e);
            }
            str = strOptString4;
            strOptString4 = strOptString;
            C3777e.m2957b(C3721a.f5176A, "tid_str: load");
            if (m2910a(strOptString4, strOptString2, strOptString3, str)) {
                m2915m();
                return;
            }
            this.f5551a = strOptString4;
            this.f5552b = strOptString2;
            this.f5553c = lValueOf.longValue();
            this.f5554d = strOptString3;
            this.f5555e = str;
            return;
        }
        str = null;
        strOptString2 = null;
        strOptString3 = null;
        C3777e.m2957b(C3721a.f5176A, "tid_str: load");
        if (m2910a(strOptString4, strOptString2, strOptString3, str)) {
        }
        strOptString3 = strOptString2;
        C3777e.m2955a(e);
        str = strOptString4;
        strOptString4 = strOptString;
        C3777e.m2957b(C3721a.f5176A, "tid_str: load");
        if (m2910a(strOptString4, strOptString2, strOptString3, str)) {
        }
    }

    /* JADX INFO: renamed from: m */
    private void m2915m() {
        this.f5551a = "";
        this.f5552b = m2920b();
        this.f5553c = System.currentTimeMillis();
        this.f5554d = m2913k();
        this.f5555e = m2913k();
        a.m2933b(f5542g, f5543h);
    }

    /* JADX INFO: renamed from: n */
    private void m2916n() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f5551a);
            jSONObject.put(f5545j, this.f5552b);
            jSONObject.put("timestamp", this.f5553c);
            jSONObject.put(f5547l, this.f5554d);
            jSONObject.put(f5548m, this.f5555e);
            a.m2931a(f5542g, f5543h, jSONObject.toString(), true);
        } catch (Exception e) {
            C3777e.m2955a(e);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m2917o() {
    }

    /* JADX INFO: renamed from: c */
    public String m2921c() {
        return this.f5552b;
    }

    /* JADX INFO: renamed from: d */
    public String m2922d() {
        return this.f5551a;
    }

    /* JADX INFO: renamed from: e */
    public Long m2923e() {
        return Long.valueOf(this.f5553c);
    }

    /* JADX INFO: renamed from: f */
    public String m2924f() {
        return this.f5554d;
    }

    /* JADX INFO: renamed from: g */
    public String m2925g() {
        return this.f5555e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m2926h() {
        return m2927i();
    }

    /* JADX INFO: renamed from: i */
    public boolean m2927i() {
        return TextUtils.isEmpty(this.f5551a) || TextUtils.isEmpty(this.f5552b) || TextUtils.isEmpty(this.f5554d) || TextUtils.isEmpty(this.f5555e);
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.t.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m2932a(String str, String str2) {
            if (C3772a.f5549n == null) {
                return false;
            }
            return C3772a.f5549n.getSharedPreferences(str, 0).contains(str2);
        }

        /* JADX INFO: renamed from: b */
        public static void m2933b(String str, String str2) {
            if (C3772a.f5549n == null) {
                return;
            }
            C3772a.f5549n.getSharedPreferences(str, 0).edit().remove(str2).apply();
        }

        /* JADX INFO: renamed from: c */
        public static boolean m2934c(String str, String str2) {
            if (C3772a.f5549n == null) {
                return false;
            }
            return C3772a.f5549n.getSharedPreferences(str, 0).contains(str2);
        }

        /* JADX INFO: renamed from: d */
        public static String m2935d(String str, String str2) {
            return m2929a(str, str2, true);
        }

        /* JADX INFO: renamed from: a */
        public static String m2929a(String str, String str2, boolean z) {
            if (C3772a.f5549n == null) {
                return null;
            }
            String string = C3772a.f5549n.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = C3738e.m2744a(m2928a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    C3777e.m2957b(C3721a.f5176A, "tid_str: pref failed");
                }
            }
            C3777e.m2957b(C3721a.f5176A, "tid_str: from local");
            return string;
        }

        /* JADX INFO: renamed from: a */
        public static void m2930a(String str, String str2, String str3) {
            m2931a(str, str2, str3, true);
        }

        /* JADX INFO: renamed from: a */
        public static void m2931a(String str, String str2, String str3, boolean z) {
            if (C3772a.f5549n == null) {
                return;
            }
            SharedPreferences sharedPreferences = C3772a.f5549n.getSharedPreferences(str, 0);
            if (z) {
                String strM2928a = m2928a();
                String strM2746b = C3738e.m2746b(strM2928a, str3, str3);
                if (TextUtils.isEmpty(strM2746b)) {
                    String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, strM2928a);
                }
                str3 = strM2746b;
            }
            sharedPreferences.edit().putString(str2, str3).apply();
        }

        /* JADX INFO: renamed from: a */
        public static String m2928a() {
            String packageName;
            try {
                packageName = C3772a.f5549n.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C3777e.m2955a(th);
                packageName = "";
            }
            return (packageName + "0000000000000000000000000000").substring(0, 24);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m2910a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    /* JADX INFO: renamed from: a */
    public void m2918a() {
        C3777e.m2957b(C3721a.f5176A, "tid_str: del");
        m2915m();
    }

    /* JADX INFO: renamed from: b */
    public String m2920b() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* JADX INFO: renamed from: a */
    public void m2919a(String str, String str2) {
        C3777e.m2957b(C3721a.f5176A, "tid_str: save");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f5551a = str;
        this.f5552b = str2;
        this.f5553c = System.currentTimeMillis();
        m2916n();
        m2917o();
    }

    /* JADX INFO: renamed from: a */
    private void m2909a(String str, String str2, String str3, String str4, Long l) {
        if (m2910a(str, str2, str3, str4)) {
            return;
        }
        this.f5551a = str;
        this.f5552b = str2;
        this.f5554d = str3;
        this.f5555e = str4;
        if (l == null) {
            this.f5553c = System.currentTimeMillis();
        } else {
            this.f5553c = l.longValue();
        }
        m2916n();
    }
}
