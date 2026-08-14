package com.alipay.sdk.p048m.p085s;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p087u.C3773a;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.s.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3770a {

    /* JADX INFO: renamed from: A */
    public static final String f5508A = "act_info";

    /* JADX INFO: renamed from: B */
    public static final String f5509B = "UTF-8";

    /* JADX INFO: renamed from: C */
    public static final String f5510C = "new_external_info==";

    /* JADX INFO: renamed from: m */
    public static final String f5511m = "\"&";

    /* JADX INFO: renamed from: n */
    public static final String f5512n = "&";

    /* JADX INFO: renamed from: o */
    public static final String f5513o = "bizcontext=\"";

    /* JADX INFO: renamed from: p */
    public static final String f5514p = "bizcontext=";

    /* JADX INFO: renamed from: q */
    public static final String f5515q = "\"";

    /* JADX INFO: renamed from: r */
    public static final String f5516r = "appkey";

    /* JADX INFO: renamed from: s */
    public static final String f5517s = "ty";

    /* JADX INFO: renamed from: t */
    public static final String f5518t = "sv";

    /* JADX INFO: renamed from: u */
    public static final String f5519u = "an";

    /* JADX INFO: renamed from: v */
    public static final String f5520v = "setting";

    /* JADX INFO: renamed from: w */
    public static final String f5521w = "av";

    /* JADX INFO: renamed from: x */
    public static final String f5522x = "sdk_start_time";

    /* JADX INFO: renamed from: y */
    public static final String f5523y = "extInfo";

    /* JADX INFO: renamed from: z */
    public static final String f5524z = "ap_link_token";

    /* JADX INFO: renamed from: a */
    public String f5525a;

    /* JADX INFO: renamed from: b */
    public String f5526b;

    /* JADX INFO: renamed from: c */
    public Context f5527c;

    /* JADX INFO: renamed from: d */
    public final String f5528d;

    /* JADX INFO: renamed from: e */
    public final long f5529e;

    /* JADX INFO: renamed from: f */
    public final int f5530f;

    /* JADX INFO: renamed from: g */
    public final String f5531g;

    /* JADX INFO: renamed from: h */
    public boolean f5532h = false;

    /* JADX INFO: renamed from: i */
    public boolean f5533i = false;

    /* JADX INFO: renamed from: j */
    public boolean f5534j = false;

    /* JADX INFO: renamed from: k */
    public final ActivityInfo f5535k;

    /* JADX INFO: renamed from: l */
    public final C3719b f5536l;

    public C3770a(Context context, String str, String str2) {
        String str3;
        this.f5525a = "";
        this.f5526b = "";
        this.f5527c = null;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        this.f5536l = new C3719b(context, zIsEmpty);
        String strM2879b = m2879b(str, this.f5526b);
        this.f5528d = strM2879b;
        this.f5529e = SystemClock.elapsedRealtime();
        this.f5530f = C3786n.m3047g();
        ActivityInfo activityInfoM2999a = C3786n.m2999a(context);
        this.f5535k = activityInfoM2999a;
        this.f5531g = str2;
        if (!zIsEmpty) {
            C3718a.m2601a(this, C3719b.f5131l, "eptyp", str2 + "|" + strM2879b);
            if (activityInfoM2999a != null) {
                str3 = activityInfoM2999a.name + "|" + activityInfoM2999a.launchMode;
            } else {
                str3 = "null";
            }
            C3718a.m2601a(this, C3719b.f5131l, "actInfo", str3);
            C3718a.m2601a(this, C3719b.f5131l, NotificationCompat.CATEGORY_SYSTEM, C3786n.m3006a(this));
            C3718a.m2601a(this, C3719b.f5131l, "sdkv", "9eef93b-clean");
        }
        try {
            this.f5527c = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f5525a = packageInfo.versionName;
            this.f5526b = packageInfo.packageName;
        } catch (Exception e) {
            C3777e.m2955a(e);
        }
        if (!zIsEmpty) {
            C3718a.m2600a(this, C3719b.f5131l, C13009t.f54748i + C3786n.m3047g());
            C3718a.m2601a(this, C3719b.f5131l, C3719b.f5109Q, "" + SystemClock.elapsedRealtime());
            C3718a.m2599a(context, this, str, this.f5528d);
        }
        if (zIsEmpty || !C3731a.m2683z().m2702p()) {
            return;
        }
        C3731a.m2683z().m2685a(this, this.f5527c, true, 2);
    }

    /* JADX INFO: renamed from: d */
    private String m2882d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str.substring(19));
            jSONObject.put("bizcontext", m2878b(jSONObject.optString("bizcontext")));
            return f5510C + jSONObject.toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: e */
    private String m2883e(String str) {
        try {
            String strM2876a = m2876a(str, f5511m, f5513o);
            if (TextUtils.isEmpty(strM2876a)) {
                return str + "&" + m2875a(f5513o, "\"");
            }
            if (!strM2876a.endsWith("\"")) {
                strM2876a = strM2876a + "\"";
            }
            int iIndexOf = str.indexOf(strM2876a);
            return str.substring(0, iIndexOf) + m2880b(strM2876a, f5513o, "\"") + str.substring(iIndexOf + strM2876a.length());
        } catch (Throwable th) {
            C3718a.m2603a(this, C3719b.f5131l, "fmt2", th, str);
            return str;
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m2884f(String str) {
        return !str.contains(f5511m);
    }

    /* JADX INFO: renamed from: g */
    private JSONObject m2885g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f5524z, this.f5528d);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: h */
    public static C3770a m2886h() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Context m2887a() {
        return this.f5527c;
    }

    /* JADX INFO: renamed from: b */
    public String m2891b() {
        return this.f5526b;
    }

    /* JADX INFO: renamed from: c */
    public String m2893c() {
        return this.f5525a;
    }

    /* JADX INFO: renamed from: b */
    private String m2880b(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject;
        String strSubstring = str.substring(str2.length());
        boolean z = false;
        String strSubstring2 = strSubstring.substring(0, strSubstring.length() - str3.length());
        if (strSubstring2.length() >= 2 && strSubstring2.startsWith("\"") && strSubstring2.endsWith("\"")) {
            jSONObject = new JSONObject(strSubstring2.substring(1, strSubstring2.length() - 1));
            z = true;
        } else {
            jSONObject = new JSONObject(strSubstring2);
        }
        String strM2889a = m2889a(jSONObject);
        if (z) {
            strM2889a = "\"" + strM2889a + "\"";
        }
        return str2 + strM2889a + str3;
    }

    /* JADX INFO: renamed from: c */
    private String m2881c(String str) {
        try {
            String strM2876a = m2876a(str, "&", f5514p);
            if (TextUtils.isEmpty(strM2876a)) {
                str = str + "&" + m2875a(f5514p, "");
            } else {
                int iIndexOf = str.indexOf(strM2876a);
                str = str.substring(0, iIndexOf) + m2880b(strM2876a, f5514p, "") + str.substring(iIndexOf + strM2876a.length());
            }
        } catch (Throwable th) {
            C3718a.m2603a(this, C3719b.f5131l, "fmt1", th, str);
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public String m2888a(String str) {
        return TextUtils.isEmpty(str) ? str : str.startsWith(f5510C) ? m2882d(str) : m2884f(str) ? m2881c(str) : m2883e(str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m2897f() {
        return this.f5534j;
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.s.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final HashMap<UUID, C3770a> f5537a = new HashMap<>();

        /* JADX INFO: renamed from: b */
        public static final HashMap<String, C3770a> f5538b = new HashMap<>();

        /* JADX INFO: renamed from: c */
        public static final String f5539c = "i_uuid_b_c";

        /* JADX INFO: renamed from: a */
        public static void m2900a(C3770a c3770a, Intent intent) {
            if (c3770a == null || intent == null) {
                return;
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            f5537a.put(uuidRandomUUID, c3770a);
            intent.putExtra(f5539c, uuidRandomUUID);
        }

        /* JADX INFO: renamed from: a */
        public static C3770a m2898a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(f5539c);
            if (serializableExtra instanceof UUID) {
                return f5537a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public static void m2901a(C3770a c3770a, String str) {
            if (c3770a == null || TextUtils.isEmpty(str)) {
                return;
            }
            f5538b.put(str, c3770a);
        }

        /* JADX INFO: renamed from: a */
        public static C3770a m2899a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f5538b.remove(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m2895d() {
        return this.f5533i;
    }

    /* JADX INFO: renamed from: c */
    public void m2894c(boolean z) {
        this.f5534j = z;
    }

    /* JADX INFO: renamed from: a */
    private String m2876a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(str2);
        for (int i = 0; i < strArrSplit.length; i++) {
            if (!TextUtils.isEmpty(strArrSplit[i]) && strArrSplit[i].startsWith(str3)) {
                return strArrSplit[i];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m2896e() {
        return this.f5532h;
    }

    /* JADX INFO: renamed from: a */
    private String m2875a(String str, String str2) {
        return str + m2889a(new JSONObject()) + str2;
    }

    /* JADX INFO: renamed from: b */
    private String m2878b(String str) throws JSONException {
        return m2889a(new JSONObject(str));
    }

    /* JADX INFO: renamed from: a */
    public String m2889a(JSONObject jSONObject) {
        String str;
        try {
            if (!jSONObject.has("appkey")) {
                jSONObject.put("appkey", C3721a.f5185g);
            }
            if (!jSONObject.has(f5517s)) {
                jSONObject.put(f5517s, "and_lite");
            }
            if (!jSONObject.has(f5518t)) {
                jSONObject.put(f5518t, "h.a.3.8.17");
            }
            if (!jSONObject.has(f5519u)) {
                jSONObject.put(f5519u, this.f5526b);
            }
            if (!jSONObject.has(f5521w)) {
                jSONObject.put(f5521w, this.f5525a);
            }
            if (!jSONObject.has("sdk_start_time")) {
                jSONObject.put("sdk_start_time", System.currentTimeMillis());
            }
            if (!jSONObject.has(f5523y)) {
                jSONObject.put(f5523y, m2885g());
            }
            if (!jSONObject.has(f5508A)) {
                if (this.f5535k != null) {
                    str = this.f5535k.name + "|" + this.f5535k.launchMode;
                } else {
                    str = "null";
                }
                jSONObject.put(f5508A, str);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C3718a.m2603a(this, C3719b.f5131l, "fmt3", th, String.valueOf(jSONObject));
            C3777e.m2955a(th);
            return jSONObject != null ? jSONObject.toString() : "{}";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m2879b(String str, String str2) {
        try {
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[4];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            if (str2 == null) {
                str2 = "";
            }
            objArr[1] = str2;
            objArr[2] = Long.valueOf(System.currentTimeMillis());
            objArr[3] = UUID.randomUUID().toString();
            return String.format("EP%s%s_%s", "1", C3786n.m3049g(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return "-";
        }
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m2877a(C3770a c3770a) {
        HashMap<String, String> map = new HashMap<>();
        if (c3770a != null) {
            map.put("sdk_ver", "15.8.17");
            map.put("app_name", c3770a.f5526b);
            map.put("token", c3770a.f5528d);
            map.put("call_type", c3770a.f5531g);
            map.put("ts_api_invoke", String.valueOf(c3770a.f5529e));
            C3773a.m2939a(c3770a, map);
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public void m2892b(boolean z) {
        this.f5532h = z;
    }

    /* JADX INFO: renamed from: a */
    public void m2890a(boolean z) {
        this.f5533i = z;
    }
}
