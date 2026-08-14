package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.sp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6587sp {

    /* JADX INFO: renamed from: a */
    public static String f26388a = ".AD_CLK_PT_DOWN_X.";

    /* JADX INFO: renamed from: b */
    public static String f26389b = ".AD_CLK_PT_DOWN_Y.";

    /* JADX INFO: renamed from: c */
    public static String f26390c = ".AD_CLK_PT_UP_X.";

    /* JADX INFO: renamed from: d */
    public static String f26391d = ".AD_CLK_PT_UP_Y.";

    /* JADX INFO: renamed from: e */
    public static String f26392e = ".SCRN_CLK_PT_DOWN_X.";

    /* JADX INFO: renamed from: f */
    public static String f26393f = ".SCRN_CLK_PT_DOWN_Y.";

    /* JADX INFO: renamed from: g */
    public static String f26394g = ".SCRN_CLK_PT_UP_X.";

    /* JADX INFO: renamed from: h */
    public static String f26395h = ".SCRN_CLK_PT_UP_Y.";

    /* JADX INFO: renamed from: i */
    public static String f26396i = ".UTC_TS.";

    /* JADX INFO: renamed from: j */
    public static String f26397j = ".AD_CLK_PT_DOWN_X_DP.";

    /* JADX INFO: renamed from: k */
    public static String f26398k = ".AD_CLK_PT_DOWN_Y_DP.";

    /* JADX INFO: renamed from: l */
    public static String f26399l = ".AD_CLK_PT_UP_X_DP.";

    /* JADX INFO: renamed from: m */
    public static String f26400m = ".AD_CLK_PT_UP_Y_DP.";

    /* JADX INFO: renamed from: n */
    public static String f26401n = ".SCRN_CLK_PT_DOWN_X_DP.";

    /* JADX INFO: renamed from: o */
    public static String f26402o = ".SCRN_CLK_PT_DOWN_Y_DP.";

    /* JADX INFO: renamed from: p */
    public static String f26403p = ".SCRN_CLK_PT_UP_X_DP.";

    /* JADX INFO: renamed from: q */
    public static String f26404q = ".SCRN_CLK_PT_UP_Y_DP.";

    /* JADX INFO: renamed from: r */
    public static String f26405r = ".EVENT_TS_START.";

    /* JADX INFO: renamed from: s */
    public static String f26406s = ".EVENT_TS_END.";

    /* JADX INFO: renamed from: t */
    public static String f26407t = ".VIDEO_DURATION.";

    /* JADX INFO: renamed from: u */
    public static String f26408u = "__CLT__";

    /* JADX INFO: renamed from: v */
    public static String f26409v = "__CLT-999__";

    /* JADX INFO: renamed from: w */
    public static String f26410w = "__CALL_BACK_TYPE__";

    /* JADX INFO: renamed from: a */
    public static String m24538a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("url must no null");
        }
        if (str.contains(f26388a)) {
            str = str.replace(f26388a, str2);
        }
        if (str.contains(f26389b)) {
            str = str.replace(f26389b, str3);
        }
        if (str.contains(f26390c)) {
            str = str.replace(f26390c, str2);
        }
        if (str.contains(f26391d)) {
            str = str.replace(f26391d, str3);
        }
        if (str.contains(f26392e)) {
            str = str.replace(f26392e, str4);
        }
        if (str.contains(f26393f)) {
            str = str.replace(f26393f, str5);
        }
        if (str.contains(f26394g)) {
            str = str.replace(f26394g, str4);
        }
        if (str.contains(f26395h)) {
            str = str.replace(f26395h, str5);
        }
        if (str.contains(f26396i)) {
            str = str.replace(f26396i, String.valueOf(System.currentTimeMillis()));
        }
        if (str.contains(f26405r)) {
            str = str.replace(f26405r, str6);
        }
        if (str.contains(f26406s)) {
            str = str.replace(f26406s, str7);
        }
        return str.contains(f26407t) ? str.replace(f26407t, str8) : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m24539a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2) {
        if (!TextUtils.isEmpty(str)) {
            if (i == 2) {
                if (str.contains(f26408u)) {
                    str2 = "0";
                    str3 = "0";
                    str4 = str3;
                    str5 = str4;
                }
                if (str.contains(f26409v)) {
                    str2 = "-999";
                    str3 = "-999";
                    str4 = str3;
                    str5 = str4;
                }
            }
            if (str.contains(f26388a)) {
                str = str.replace(f26388a, str2);
            }
            if (str.contains(f26389b)) {
                str = str.replace(f26389b, str3);
            }
            if (str.contains(f26390c)) {
                str = str.replace(f26390c, str2);
            }
            if (str.contains(f26391d)) {
                str = str.replace(f26391d, str3);
            }
            if (str.contains(f26392e)) {
                str = str.replace(f26392e, str4);
            }
            if (str.contains(f26393f)) {
                str = str.replace(f26393f, str5);
            }
            if (str.contains(f26394g)) {
                str = str.replace(f26394g, str4);
            }
            if (str.contains(f26395h)) {
                str = str.replace(f26395h, str5);
            }
            if (str.contains(f26397j)) {
                str = str.replace(f26397j, m24535a(C6076b4.m20076j().f23185u, str2));
            }
            if (str.contains(f26398k)) {
                str = str.replace(f26398k, m24535a(C6076b4.m20076j().f23185u, str3));
            }
            if (str.contains(f26399l)) {
                str = str.replace(f26399l, m24535a(C6076b4.m20076j().f23185u, str2));
            }
            if (str.contains(f26400m)) {
                str = str.replace(f26400m, m24535a(C6076b4.m20076j().f23185u, str3));
            }
            if (str.contains(f26401n)) {
                str = str.replace(f26401n, m24535a(C6076b4.m20076j().f23185u, str4));
            }
            if (str.contains(f26402o)) {
                str = str.replace(f26402o, m24535a(C6076b4.m20076j().f23185u, str5));
            }
            if (str.contains(f26403p)) {
                str = str.replace(f26403p, m24535a(C6076b4.m20076j().f23185u, str4));
            }
            if (str.contains(f26404q)) {
                str = str.replace(f26404q, m24535a(C6076b4.m20076j().f23185u, str5));
            }
            if (str.contains(f26408u)) {
                str = str.replace(f26408u, String.valueOf(i));
            }
            if (str.contains(f26409v)) {
                str = str.replace(f26409v, String.valueOf(i));
            }
            if (str.contains(f26396i)) {
                str = str.replace(f26396i, String.valueOf(System.currentTimeMillis()));
            }
            if (str.contains(f26405r)) {
                str = str.replace(f26405r, str6);
            }
            if (str.contains(f26406s)) {
                str = str.replace(f26406s, str7);
            }
            if (str.contains(f26407t)) {
                str = str.replace(f26407t, str8);
            }
            return str.contains(f26410w) ? str.replace(f26410w, String.valueOf(i2)) : str;
        }
        throw new IllegalArgumentException("url must no null");
    }

    /* JADX INFO: renamed from: a */
    public static String m24536a(String str, C6245h5 c6245h5, String str2, String str3, String str4) {
        if (str.contains(f26388a) && !TextUtils.isEmpty(c6245h5.m21777h())) {
            str = str.replace(f26388a, c6245h5.m21777h());
        }
        if (str.contains(f26389b) && !TextUtils.isEmpty(c6245h5.m21779i())) {
            str = str.replace(f26389b, c6245h5.m21779i());
        }
        if (str.contains(f26390c) && !TextUtils.isEmpty(c6245h5.m21769d())) {
            str = str.replace(f26390c, c6245h5.m21769d());
        }
        if (str.contains(f26391d) && !TextUtils.isEmpty(c6245h5.m21771e())) {
            str = str.replace(f26391d, c6245h5.m21771e());
        }
        if (str.contains(f26392e) && !TextUtils.isEmpty(c6245h5.m21773f())) {
            str = str.replace(f26392e, c6245h5.m21773f());
        }
        if (str.contains(f26393f) && !TextUtils.isEmpty(c6245h5.m21775g())) {
            str = str.replace(f26393f, c6245h5.m21775g());
        }
        if (str.contains(f26394g) && !TextUtils.isEmpty(c6245h5.m21765b())) {
            str = str.replace(f26394g, c6245h5.m21765b());
        }
        if (str.contains(f26395h) && !TextUtils.isEmpty(c6245h5.m21767c())) {
            str = str.replace(f26395h, c6245h5.m21767c());
        }
        if (str.contains(f26397j) && !TextUtils.isEmpty(c6245h5.m21777h())) {
            str = str.replace(f26397j, m24535a(C6076b4.m20076j().f23185u, c6245h5.m21777h()));
        }
        if (str.contains(f26398k) && !TextUtils.isEmpty(c6245h5.m21779i())) {
            str = str.replace(f26398k, m24535a(C6076b4.m20076j().f23185u, c6245h5.m21779i()));
        }
        if (str.contains(f26399l) && !TextUtils.isEmpty(c6245h5.m21769d())) {
            str = str.replace(f26399l, m24535a(C6076b4.m20076j().f23185u, c6245h5.m21769d()));
        }
        if (str.contains(f26400m) && !TextUtils.isEmpty(c6245h5.m21771e())) {
            str = str.replace(f26400m, m24535a(C6076b4.m20076j().f23185u, c6245h5.m21771e()));
        }
        if (str.contains(f26401n) && !TextUtils.isEmpty(c6245h5.m21773f())) {
            str = str.replace(f26401n, m24535a(C6076b4.m20076j().f23185u, c6245h5.m21773f()));
        }
        if (str.contains(f26402o) && !TextUtils.isEmpty(c6245h5.m21775g())) {
            str = str.replace(f26402o, m24535a(C6076b4.m20076j().f23185u, c6245h5.m21775g()));
        }
        if (str.contains(f26403p) && !TextUtils.isEmpty(c6245h5.m21765b())) {
            str = str.replace(f26403p, m24535a(C6076b4.m20076j().f23185u, c6245h5.m21765b()));
        }
        return (!str.contains(f26404q) || TextUtils.isEmpty(c6245h5.m21767c())) ? str : str.replace(f26404q, m24535a(C6076b4.m20076j().f23185u, c6245h5.m21767c()));
    }

    /* JADX INFO: renamed from: a */
    public static String m24537a(String str, C6245h5 c6245h5, String str2, String str3, String str4, int i) {
        if (!TextUtils.isEmpty(str)) {
            if (i != 2 && i != 5) {
                str = m24536a(str, c6245h5, str2, str3, str4);
            } else {
                C6245h5 c6245h52 = new C6245h5();
                if (str.contains(f26408u)) {
                    c6245h52.m21776g("0");
                    c6245h52.m21778h("0");
                    c6245h52.m21772e("0");
                    c6245h52.m21774f("0");
                    c6245h52.m21768c("0");
                    c6245h52.m21770d("0");
                    c6245h52.m21764a("0");
                    c6245h52.m21766b("0");
                    str = m24536a(str, c6245h52, str2, str3, str4);
                }
                if (str.contains(f26409v)) {
                    c6245h52.m21776g("-999");
                    c6245h52.m21778h("-999");
                    c6245h52.m21772e("-999");
                    c6245h52.m21774f("-999");
                    c6245h52.m21768c("-999");
                    c6245h52.m21770d("-999");
                    c6245h52.m21764a("-999");
                    c6245h52.m21766b("-999");
                    str = m24536a(str, c6245h52, str2, str3, str4);
                }
            }
            if (str.contains(f26408u)) {
                str = str.replace(f26408u, String.valueOf(i));
            }
            if (str.contains(f26409v)) {
                str = str.replace(f26409v, String.valueOf(i));
            }
            if (str.contains(f26396i)) {
                str = str.replace(f26396i, String.valueOf(System.currentTimeMillis()));
            }
            if (str.contains(f26405r)) {
                str = str.replace(f26405r, str2);
            }
            if (str.contains(f26406s)) {
                str = str.replace(f26406s, str3);
            }
            if (str.contains(f26407t)) {
                str = str.replace(f26407t, str4);
            }
            if (!str.contains(f26410w) || c6245h5 == null) {
                return str;
            }
            return str.replace(f26410w, String.valueOf(c6245h5.m21762a()));
        }
        throw new IllegalArgumentException("url must no null");
    }

    /* JADX INFO: renamed from: a */
    public static String m24535a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && !str.equals("-999") && !str.equals("0")) {
                return String.valueOf((int) ((((long) Double.parseDouble(str)) / context.getResources().getDisplayMetrics().density) + 0.5f));
            }
            return str;
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }
}
